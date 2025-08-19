package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JR7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JR7 extends AbstractC496070JQs {
    @Override // X.AbstractC496000JQl
    public final String LJ() {
        return "showPickerView";
    }

    @Override // X.AbstractC496000JQl
    public final String LIZ() {
        try {
            JSONObject jSONObject = new JSONObject(this.LIZIZ);
            int iOptInt = jSONObject.optInt("current");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("array");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i));
                }
            }
            if (arrayList.size() > 0) {
                BdpThreadUtil.runOnUIThread(new C0JR8(this, iOptInt, arrayList));
                return "";
            }
            return LJFF("empty array");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.web1.sy.sho47", "act1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "tmg_ShowPickerViewHandler", e.getStackTrace());
            return LJI(e);
        }
    }

    public final String LJIIIZ(int i, boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            if (z) {
                jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, LIZIZ("showPickerView", "cancel"));
            } else {
                jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, LIZIZ("showPickerView", "ok"));
                jSONObject.put("index", i);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.web1.sy.sho47", "makms", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "tmg_ShowPickerViewHandler", e.getStackTrace());
            return "";
        }
    }

    public C0JR7(InterfaceC495850JPw interfaceC495850JPw, String str, int i) {
        super(interfaceC495850JPw, str, i);
    }
}
