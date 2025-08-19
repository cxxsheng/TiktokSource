package com.bytedance.alliance.services.impl;

import X.C0HAY;
import X.C0HTK;
import android.app.Application;
import android.text.TextUtils;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.alliance.IAllianceMonitor;
import com.bytedance.common.push.BaseJson;
import com.bytedance.push.settings.PushOnlineSettings;
import com.ss.android.message.util.ToolUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AllianceMonitor extends BaseJson implements IAllianceMonitor {
    public int ALLIANCE_USE_NEW_RED_BADGE_API = 256;
    public int ALLIANCE_USE_NEW_LOCAL_PUSH_API = 4096;

    @Override // com.bytedance.android.service.manager.alliance.IAllianceMonitor
    public void onContentRequest(String str, int i) throws JSONException {
        str.getClass();
        if (!str.equals("post_compose")) {
            if (str.equals("get_compose")) {
                int i2 = this.ALLIANCE_USE_NEW_RED_BADGE_API;
                if ((i & i2) != i2) {
                    onContentRequestInternal(str, "badge", i);
                }
                int i3 = this.ALLIANCE_USE_NEW_LOCAL_PUSH_API;
                if ((i & i3) != i3) {
                    onContentRequestInternal(str, "local_push", i);
                    return;
                }
                return;
            }
            return;
        }
        int i4 = this.ALLIANCE_USE_NEW_RED_BADGE_API;
        if ((i & i4) == i4) {
            onContentRequestInternal(str, "badge", i);
        }
        int i5 = this.ALLIANCE_USE_NEW_LOCAL_PUSH_API;
        if ((i & i5) != i5) {
            return;
        }
        onContentRequestInternal(str, "local_push", i);
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceMonitor
    public void onContentShow(String str, String str2) throws JSONException {
        int iLLIIII = ((PushOnlineSettings) C0HTK.LIZ(C0HAY.LIZ, PushOnlineSettings.class)).LLIIII();
        str.getClass();
        if (!str.equals("post_compose")) {
            if (str.equals("get_compose")) {
                if (TextUtils.equals(str2, "badge")) {
                    int i = this.ALLIANCE_USE_NEW_RED_BADGE_API;
                    if ((iLLIIII & i) != i) {
                        onContentShowInternal(str, "badge", iLLIIII);
                        return;
                    }
                    return;
                }
                if (!TextUtils.equals(str2, "local_push")) {
                    return;
                }
                int i2 = this.ALLIANCE_USE_NEW_LOCAL_PUSH_API;
                if ((iLLIIII & i2) == i2) {
                    return;
                }
                onContentShowInternal(str, "local_push", iLLIIII);
                return;
            }
            return;
        }
        if (TextUtils.equals(str2, "badge")) {
            int i3 = this.ALLIANCE_USE_NEW_RED_BADGE_API;
            if ((iLLIIII & i3) != i3) {
                return;
            }
            onContentShowInternal(str, "badge", iLLIIII);
            return;
        }
        if (!TextUtils.equals(str2, "local_push")) {
            return;
        }
        int i4 = this.ALLIANCE_USE_NEW_LOCAL_PUSH_API;
        if ((iLLIIII & i4) != i4) {
            return;
        }
        onContentShowInternal(str, "local_push", iLLIIII);
    }

    public void onContentRequestInternal(String str, String str2, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Application application = C0HAY.LIZ;
        add(jSONObject, "req_path", str);
        add(jSONObject, "content_type", str2);
        add(jSONObject, "api_strategy", i);
        add(jSONObject, "process", ToolUtils.LJIIJ(application));
        PushServiceManager.get().getPushExternalService().monitorEvent("alliance_content_request_event", jSONObject, null, null);
    }

    public void onContentShowInternal(String str, String str2, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Application application = C0HAY.LIZ;
        add(jSONObject, "req_path", str);
        add(jSONObject, "content_type", str2);
        add(jSONObject, "api_strategy", i);
        add(jSONObject, "process", ToolUtils.LJIIJ(application));
        PushServiceManager.get().getPushExternalService().monitorEvent("alliance_content_show_event", jSONObject, null, null);
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceMonitor
    public void onKeepAliveFrom(String str, String str2, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Application application = C0HAY.LIZ;
        add(jSONObject, "partner", str);
        add(jSONObject, "method", str2);
        add(jSONObject, "api_strategy", i);
        add(jSONObject, "process", ToolUtils.LJIIJ(application));
        PushServiceManager.get().getPushExternalService().monitorEvent("alliance_keep_alive_from_event", jSONObject, null, null);
    }
}
