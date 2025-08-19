package X;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdinstall.Api;
import com.bytedance.bdinstall.BaseWorker;
import com.bytedance.bdinstall.Level;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.TimeZone;

/* renamed from: X.0I9Z, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I9Z extends BaseWorker {
    public boolean LJII;
    public final C466050I9g LJIIIIZZ;
    public final C0IBU LJIIIZ;
    public final C466200I9v LJIIJ;

    @Override // com.bytedance.bdinstall.BaseWorker
    public final String LIZJ() {
        return "ac";
    }

    @Override // com.bytedance.bdinstall.BaseWorker
    public final void LJ() {
    }

    @Override // com.bytedance.bdinstall.BaseWorker
    public final void LJFF() {
    }

    @Override // com.bytedance.bdinstall.BaseWorker
    public final long LJI() {
        return 0L;
    }

    @Override // com.bytedance.bdinstall.BaseWorker
    public final long[] LIZLLL() {
        return C0I9Y.LJIILIIL;
    }

    @Override // com.bytedance.bdinstall.BaseWorker
    public final void LIZ() {
        C466140I9p c466140I9pLIZ = C466080I9j.LIZIZ().LIZ(this.LJIIIIZZ.LIZ);
        C466050I9g c466050I9g = this.LJIIIIZZ;
        SharedPreferences sharedPreferencesLIZ = C466460IAv.LIZ(c466050I9g.LIZJ, c466050I9g);
        SharedPreferences.Editor editorEdit = sharedPreferencesLIZ.edit();
        if (!sharedPreferencesLIZ.getBoolean("is_first_activate_for_app", false) && editorEdit != null) {
            editorEdit.putBoolean("is_first_activate_for_app", true);
            editorEdit.apply();
            c466140I9pLIZ.LIZLLL = true;
        }
        C466050I9g c466050I9g2 = this.LJIIIIZZ;
        C466080I9j.LIZIZ().LIZ(c466050I9g2.LIZ).onEvent(c466050I9g2, "dr_active_result");
    }

    @Override // com.bytedance.bdinstall.BaseWorker
    public final boolean LIZIZ() {
        String string;
        boolean z;
        String strLIZ = this.LJIIIZ.b.b;
        C466200I9v c466200I9v = this.LJIIJ;
        if (c466200I9v != null) {
            strLIZ = c466200I9v.LIZ(this.LIZ, new StringBuilder(strLIZ), true, Level.L0);
        }
        StringBuilder sb = new StringBuilder(strLIZ);
        try {
            float rawOffset = (TimeZone.getDefault().getRawOffset() * 1.0f) / 3600000.0f;
            if (rawOffset < -12.0f) {
                rawOffset = -12.0f;
            } else if (rawOffset > 12.0f) {
                rawOffset = 12.0f;
            }
            Api.LIZIZ(sb, "req_id", C0IB9.LIZ());
            this.LJIIIIZZ.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(rawOffset);
            sb2.append("");
            Api.LIZIZ(sb, "timezone", StringBuilderCache.release(sb2));
            String str = this.LJIIIIZZ.LJ;
            if (!TextUtils.isEmpty(str)) {
                Api.LIZIZ(sb, "package", str);
                Api.LIZIZ(sb, "real_package_name", this.LIZ.getPackageName());
            }
            try {
                Api.LIZIZ(sb, "carrier", C453410HjU.LIZJ(this.LJIIIIZZ));
                Api.LIZIZ(sb, "mcc_mnc", this.LJIIIIZZ.LJJIZ.LIZ.LJJJ.getNetworkOperator());
                Api.LIZIZ(sb, "sim_region", C453410HjU.LJ(this.LJIIIIZZ));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.Activator", "buuri", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            C453460HjZ.LIZ(this.LIZ, this.LJIIIIZZ, sb);
            Api.LIZIZ(sb, "app_version_minor", this.LJIIIIZZ.LJIILLIIL.LIZIZ);
            Api.LIZIZ(sb, "custom_bt", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
            this.LJIIIIZZ.getClass();
            string = sb.toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdinstall.Activator", "buuri", "java/lang/Throwable", ProfileManager.VERSION);
            C0I9Q.LJ(th);
            string = sb.toString();
        }
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        try {
            C466190I9u c466190I9u = this.LJ;
            if (c466190I9u != null) {
                c466190I9u.LIZLLL.LIZ(true);
            }
            C466140I9p c466140I9pLIZ = C466080I9j.LIZIZ().LIZ(this.LJIIIIZZ.LIZ);
            if (c466140I9pLIZ.LIZ <= 0) {
                c466140I9pLIZ.LIZ = System.currentTimeMillis();
            }
            C466050I9g c466050I9g = this.LJIIIIZZ;
            InterfaceC444260HNl interfaceC444260HNl = c466050I9g.LIZIZ;
            C0HNG c0hng = C0IAF.LIZIZ.LJI.LIZ;
            if (c466050I9g.LJIIZILJ) {
                z = c466050I9g.LJJII;
            } else {
                z = true;
            }
            boolean zLIZ = Api.LIZ(interfaceC444260HNl, c0hng, string, z, c466050I9g.LJIJ, this.LJII);
            if (c466140I9pLIZ.LIZIZ <= 0) {
                c466140I9pLIZ.LIZIZ = System.currentTimeMillis();
            }
            if (zLIZ) {
                this.LJII = true;
            }
            if (zLIZ) {
                this.LJFF = true;
            }
            return zLIZ;
        } finally {
            C466190I9u c466190I9u2 = this.LJ;
            if (c466190I9u2 != null) {
                c466190I9u2.LIZLLL.LIZ(false);
            }
        }
    }

    @Override // com.bytedance.bdinstall.BaseWorker
    public final void LJII(boolean z) {
        C466080I9j.LIZIZ().LIZ(this.LJIIIIZZ.LIZ).LJI = z;
    }

    @Override // com.bytedance.bdinstall.BaseWorker
    public final void LJIIIIZZ(int i) {
        C466080I9j.LIZIZ().LIZ(this.LIZIZ.LIZ).LIZJ = i;
    }

    public C0I9Z(C466050I9g c466050I9g, C0IBU c0ibu) {
        super(c466050I9g.LIZJ, c466050I9g);
        this.LJII = false;
        this.LJIIIIZZ = c466050I9g;
        this.LJIIIZ = c0ibu;
        C466190I9u c466190I9u = this.LJ;
        if (c466190I9u != null) {
            this.LJIIJ = c466190I9u.LJIIIIZZ;
        }
    }
}
