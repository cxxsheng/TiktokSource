package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0fvT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1150120fvT {
    public volatile boolean LIZIZ;
    public final List<InterfaceC1150130fvU> LIZJ = new ArrayList();
    public volatile String LIZ = C1150310fvm.LIZ().LIZJ("init_settings", "");

    public static boolean LIZLLL() {
        return C1150310fvm.LIZ().LIZLLL("key_had_try_show_big_red_packet", Boolean.FALSE);
    }

    public static String LIZIZ() {
        String invitationCodeFromApk = LuckyCatConfigManager.getInstance().getInvitationCodeFromApk();
        if (!TextUtils.isEmpty(invitationCodeFromApk)) {
            return invitationCodeFromApk;
        }
        return C1150310fvm.LIZ().LIZJ("key_invite_code_cache", "");
    }

    public final void LJ(boolean z) {
        List<InterfaceC1150130fvU> list = this.LIZJ;
        if (list == null) {
            return;
        }
        synchronized (list) {
            Iterator it = ((ArrayList) this.LIZJ).iterator();
            while (it.hasNext()) {
                InterfaceC1150130fvU interfaceC1150130fvU = (InterfaceC1150130fvU) it.next();
                if (interfaceC1150130fvU != null) {
                    if (!z) {
                        interfaceC1150130fvU.onFailed();
                    } else {
                        interfaceC1150130fvU.onSuccess();
                    }
                }
                it.remove();
            }
        }
    }

    public final int LIZ(String str, int i) {
        try {
            String strLIZJ = LIZJ(str, "");
            if (TextUtils.isEmpty(strLIZJ)) {
                return i;
            }
            return Integer.valueOf(strLIZJ).intValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.InitSettingManager", "gint3va", "java/lang/Throwable", ProfileManager.VERSION);
            return i;
        }
    }

    public final String LIZJ(String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        try {
            if (TextUtils.isEmpty(str)) {
                return str2;
            }
            JSONObject jSONObject = new JSONObject(this.LIZ);
            if (!jSONObject.has(str) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(str)) == null) {
                return str2;
            }
            return jSONObjectOptJSONObject.optString("value", str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.InitSettingManager", "gstrva", "java/lang/Throwable", ProfileManager.VERSION);
            return str2;
        }
    }
}
