package X;

import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.notification.supporter.impl.NotificationReminderServiceImpl;
import com.ss.android.message.util.ToolUtils;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451370HgC extends BaseJson implements InterfaceC450790HfG {
    public static volatile C451370HgC h;
    public volatile C451300Hg5 a;
    public volatile C451570HgW b;
    public volatile C451400HgF c;
    public volatile C451390HgE d;
    public volatile NotificationReminderServiceImpl e;
    public volatile C451380HgD f;
    public volatile C449720HdX g;

    public static InterfaceC450790HfG LJJ() {
        if (h == null) {
            synchronized (C451370HgC.class) {
                if (h == null) {
                    h = new C451370HgC();
                }
            }
        }
        return h;
    }

    public final InterfaceC450800HfH LJJI() {
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    this.a = new C451300Hg5();
                }
            }
        }
        return this.a;
    }

    public final InterfaceC451420HgH LJJII() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.b = new C451570HgW();
                }
            }
        }
        return this.b;
    }

    public final InterfaceC451430HgI LJJIII() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    this.c = new C451400HgF(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication);
                }
            }
        }
        return this.c;
    }

    public final void LJJIIJ(long j, String str, String str2, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "id", j);
        add(jSONObject, "result", z);
        add(jSONObject, MiPushCommandMessage.KEY_REASON, str);
        add(jSONObject, "type", str2);
        add(jSONObject, "process", ToolUtils.LJIIJ(PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication));
        PushServiceManager.get().getPushExternalService().getMultiProcessEventSenderService().onEventV3("bdpush_banner_show", jSONObject);
    }
}
