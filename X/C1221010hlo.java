package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0hlo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1221010hlo {
    public final SharedPreferences LIZ;
    public SharedPreferences.Editor LIZIZ;

    public final SharedPreferences.Editor LJ() {
        if (this.LIZIZ == null) {
            this.LIZIZ = this.LIZ.edit();
        }
        return this.LIZIZ;
    }

    public final int LIZ(String str, int i) {
        return this.LIZ.getInt(str, i);
    }

    public final long LIZIZ(String str, long j) {
        return this.LIZ.getLong(str, j);
    }

    public final String LIZJ(String str, String str2) {
        return this.LIZ.getString(str, str2);
    }

    public C1221010hlo(Context context, String str) {
        this.LIZ = KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), str, 0);
    }

    public final void LJI(String str, int i) {
        LJ().putInt(str, i).apply();
    }

    public final void LJII(String str, long j) {
        LJ().putLong(str, j).apply();
    }

    public final void LJIIIIZZ(String str, String str2) {
        LJ().putString(str, str2).apply();
    }

    public final void LJIIIZ(String str, boolean z) {
        LJ().putBoolean(str, z).apply();
    }

    public final void LJIIJ(Object obj, String str) {
        LJ().putString(str, JsonParseUtils.LIZLLL(obj)).apply();
    }

    public final List LIZLLL(Class cls, String str) {
        List listLIZIZ;
        String strLIZJ = LIZJ(str, "");
        if (!TextUtils.isEmpty(strLIZJ)) {
            try {
                listLIZIZ = JsonParseUtils.LIZIZ(strLIZJ, cls);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.sha24.SharedPreferencesWrapper", "gar", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            listLIZIZ = null;
        }
        if (listLIZIZ == null) {
            return new ArrayList();
        }
        return listLIZIZ;
    }

    public final Object LJFF(Class cls, String str) {
        String strLIZJ = LIZJ(str, "");
        if (!TextUtils.isEmpty(strLIZJ)) {
            try {
                return JsonParseUtils.LIZJ(strLIZJ, cls);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.sha24.SharedPreferencesWrapper", "getObj", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }
}
