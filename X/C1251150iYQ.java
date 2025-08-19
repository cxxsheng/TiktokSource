package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.ss.android.ugc.route_monitor.utils.Logger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iYQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251150iYQ {
    public static boolean LIZJ;
    public static C1251120iYN LIZLLL;
    public static volatile C1251120iYN LJ;
    public static C1251100iYL LIZ = C1251100iYL.LJFF;
    public static String LIZIZ = "";
    public static volatile String LJFF = "";
    public static String LJI = "";
    public static final C1251250iYa<InterfaceC1251170iYS> LJII = new C1251250iYa<>();

    public static String LIZIZ(Context context) {
        if (context == null) {
            context = RouteMonitorManager.LJIIJJI.LIZLLL();
        }
        if (LJI.length() == 0) {
            String packageName = context.getPackageName();
            if (packageName == null) {
                packageName = "";
            }
            LJI = packageName;
        }
        return LJI;
    }

    public static String LIZ(Context context) {
        String str;
        ActivityInfo activityInfo;
        if (context == null) {
            context = RouteMonitorManager.LJIIJJI.LIZLLL();
        }
        if (StringsKt__StringsKt.isBlank(LJFF)) {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.HOME");
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
            if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
                str = activityInfo.packageName;
                Intrinsics.checkExpressionValueIsNotNull(str, "res.activityInfo.packageName");
            } else {
                str = "";
            }
            LJFF = str;
        }
        return LJFF;
    }

    public static void LIZJ(final C1251120iYN c1251120iYN) {
        boolean z = c1251120iYN.LIZJ;
        if (!z && c1251120iYN.LIZLLL()) {
            return;
        }
        LIZ = c1251120iYN.LIZ;
        LIZIZ = c1251120iYN.LIZIZ;
        LIZJ = z;
        final C1251120iYN c1251120iYN2 = LIZLLL;
        LJII.LIZIZ(new InterfaceC1251260iYb<InterfaceC1251170iYS>(c1251120iYN2, c1251120iYN) { // from class: X.0iYR
            @Override // X.InterfaceC1251260iYb
            public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                ((InterfaceC1251170iYS) interfaceC454280Hkt).LJFF();
            }
        });
        LIZLLL = c1251120iYN;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLaunchInfo() called with:");
        sb.append("launchMode = ");
        sb.append(LIZ);
        sb.append(", coldBoot = ");
        sb.append(LIZJ);
        sb.append(", ");
        sb.append("referrer = ");
        sb.append(LIZIZ);
        logger.i("LaunchInfoManager", StringBuilderCache.release(sb));
    }
}
