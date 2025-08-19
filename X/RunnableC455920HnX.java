package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.common.settings.OnlineSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0HnX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC455920HnX implements Runnable {
    public CallbackRunnable _d_p;
    public final JSONObject a;
    public final String b;
    public final InterfaceC455930HnY c;
    public final String d;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            JSONObject jSONObjectOptJSONObject = this.a;
            if (jSONObjectOptJSONObject.has("sdk_key_UserEngagement") && (jSONObjectOptJSONObject = this.a.optJSONObject("sdk_key_UserEngagement")) == null) {
                C0HZA.LJ(this.d, "can't find settings");
                Intrinsics.checkNotNull(C463110Hz8.LIZIZ);
                if (!r0.LIZJ) {
                    InterfaceC455930HnY interfaceC455930HnY = this.c;
                    if (interfaceC455930HnY != null) {
                        interfaceC455930HnY.onFailed("settings missing sdk_key_UserEngagement");
                        return;
                    }
                    return;
                }
                "settings missing sdk_key_UserEngagement".toString();
                throw new IllegalArgumentException("settings missing sdk_key_UserEngagement");
            }
            if (!TextUtils.equals(this.b, "settings_source_sdk")) {
                String[] strArr = C452990Hio.LIZIZ;
                int length = strArr.length;
                int i = 0;
                while (i < length) {
                    String str = strArr[i];
                    i++;
                    String str2 = this.d;
                    new StringBuilder();
                    C0HZA.LIZIZ(str2, O.C("cur settings source is ", this.b, " ,remove ", str));
                    jSONObjectOptJSONObject.remove(str);
                }
            } else {
                SettingsServiceImpl.LIZ.LIZ().LLLLLJIL();
            }
            ((OnlineSettings) C0HTK.LIZ(C463110Hz8.LIZIZ(), OnlineSettings.class)).updateSettings(C463110Hz8.LIZIZ(), jSONObjectOptJSONObject);
            InterfaceC455930HnY interfaceC455930HnY2 = this.c;
            if (interfaceC455930HnY2 != null) {
                interfaceC455930HnY2.onSuccess();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.com.set1.UpdateSettingsTask", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF(this.d, "error in UpdateSettingsTask ", th);
        }
    }

    public RunnableC455920HnX(JSONObject mSettings, String updateSource, InterfaceC455930HnY interfaceC455930HnY) {
        Intrinsics.checkNotNullParameter(mSettings, "mSettings");
        Intrinsics.checkNotNullParameter(updateSource, "updateSource");
        this.a = mSettings;
        this.b = updateSource;
        this.c = interfaceC455930HnY;
        this.d = "UpdateSettingsTask";
    }
}
