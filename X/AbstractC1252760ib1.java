package X;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ib1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1252760ib1 {
    public static String LIZ;

    public void LIZIZ(C1253680icV c1253680icV, Activity activity, JSONObject jSONObject) {
    }

    public long LIZJ(C1252820ib7 c1252820ib7) {
        return 0L;
    }

    public abstract int LIZLLL();

    public abstract List<String> LJFF();

    public abstract String LJI(Intent intent);

    public abstract String LJIIIIZZ();

    public InterfaceC1253430ic6 LJIIIZ() {
        return null;
    }

    public C1251100iYL LJIIJ(C1251100iYL c1251100iYL, Intent intent, C1251120iYN c1251120iYN) {
        return null;
    }

    public InterfaceC1253360ibz LJIIJJI() {
        return null;
    }

    public abstract AbstractC1254510idq LJIILIIL();

    public long LJIILJJIL(InterfaceC1254700ie9 interfaceC1254700ie9) {
        return 15000L;
    }

    public abstract long LJIILLIIL();

    public abstract boolean LJIIZILJ();

    public boolean LJIJI(String str) {
        return true;
    }

    public boolean LJIJJ(String str, C1251120iYN c1251120iYN, Activity activity) {
        return true;
    }

    public boolean LJIJJLI(AbstractC1253030ibS abstractC1253030ibS) {
        return false;
    }

    public boolean LJIL() {
        return false;
    }

    public boolean LJJ(C1252820ib7 c1252820ib7) {
        return false;
    }

    public void LJJI(AbstractC1253030ibS abstractC1253030ibS) {
    }

    public void LJJIFFI(C1251120iYN c1251120iYN, C1148920ftX c1148920ftX) {
    }

    public void LJJII(C1252820ib7 c1252820ib7) {
    }

    public abstract void LJJIII(String str, JSONObject jSONObject);

    public C1250990iYA LJ() {
        return new C1250990iYA() { // from class: X.0iYB
        };
    }

    public List<String> LJIIL() {
        return LJFF();
    }

    public C1253340ibx LJIILL() {
        return new C1253340ibx(false, false, false, false, false, false, 0L, false, false, false, false, false, 32767);
    }

    public boolean LJIJ(String str) {
        ComponentName componentNameResolveActivity;
        Application applicationLIZLLL = RouteMonitorManager.LJIIJJI.LIZLLL();
        String className = LIZ;
        if (className == null) {
            PackageManager packageManager = applicationLIZLLL.getPackageManager();
            Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(packageManager, applicationLIZLLL.getPackageName());
            if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage != null && (componentNameResolveActivity = intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.resolveActivity(packageManager)) != null) {
                className = componentNameResolveActivity.getClassName();
            } else {
                className = null;
            }
            LIZ = className;
        }
        return Intrinsics.areEqual(className, str);
    }

    public boolean LIZ(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    public AbstractC1253150ibe LJII(C1251120iYN c1251120iYN, C1148920ftX c1148920ftX) {
        if (c1251120iYN.LJFF() || (Intrinsics.areEqual(c1251120iYN.LIZ, C1251100iYL.LIZLLL) && RouteMonitorManager.LJIIJJI.LJIILJJIL(c1251120iYN.LJII))) {
            return C1253110iba.LIZIZ;
        }
        return C1253120ibb.LIZIZ;
    }
}
