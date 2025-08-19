package X;

import android.content.Context;
import com.bytedance.apm.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0irI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262850irI {
    @JvmStatic
    public static final Map<String, String> LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sub_type", scene);
        return linkedHashMap;
    }

    @JvmStatic
    public static final String LIZLLL(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        File fileLJ = C1262920irP.LJ(dir);
        String text$default = "{}";
        if (fileLJ.exists()) {
            try {
                text$default = FilesKt__FileReadWriteKt.readText$default(fileLJ, null, 1, null);
                Result.m1866constructorimpl(Unit.INSTANCE);
                return text$default;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sw.t.ut.BaseInfoUtils", "fromDumpDir", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return text$default;
    }

    @Deprecated(message = "暂时使用，后面会废弃掉")
    @JvmStatic
    public static final void LIZJ(int i, Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        extra.put("hprof_type", String.valueOf(i));
    }

    @JvmStatic
    public static final C1262860irJ LIZ(Context context, Map<String, String> map) {
        boolean z;
        long j;
        long j2;
        InterfaceC1261860iph interfaceC1261860iph;
        String string;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        C1262860irJ c1262860irJ = new C1262860irJ();
        c1262860irJ.LJII(System.currentTimeMillis());
        C1262610iqu c1262610iqu = C1262610iqu.LIZIZ;
        C1261800ipb c1261800ipb = c1262610iqu.LIZ;
        if (c1261800ipb == null) {
            z = true;
        } else {
            z = c1261800ipb.LIZJ;
        }
        c1262860irJ.LJIIJ(z);
        c1262860irJ.LJIILIIL(ApmContext.getCurrentProcessName());
        C1261800ipb c1261800ipb2 = c1262610iqu.LIZ;
        long j3 = 0;
        if (c1261800ipb2 == null) {
            j = 0;
        } else {
            j = c1261800ipb2.LJ;
        }
        c1262860irJ.LJIILL(j);
        C1261800ipb c1261800ipb3 = c1262610iqu.LIZ;
        if (c1261800ipb3 == null) {
            j2 = 0;
        } else {
            j2 = c1261800ipb3.LIZIZ;
        }
        c1262860irJ.LJI(j2);
        C1261800ipb c1261800ipb4 = c1262610iqu.LIZ;
        if (c1261800ipb4 != null) {
            j3 = c1261800ipb4.LJFF;
        }
        c1262860irJ.LJIIIZ(j3);
        c1262860irJ.LJFF(ApmContext.getQueryParamsMap());
        String str2 = "";
        if (com.bytedance.apm6.foundation.context.ApmContext.getAppVersion() != null) {
            Map<String, String> mapLIZ = c1262860irJ.LIZ();
            if (mapLIZ != null) {
                String appVersion = com.bytedance.apm6.foundation.context.ApmContext.getAppVersion();
                Intrinsics.checkNotNullExpressionValue(appVersion, "getAppVersion()");
                mapLIZ.put(Constants.EXTRA_KEY_APP_VERSION, appVersion);
            }
            Map<String, String> mapLIZ2 = c1262860irJ.LIZ();
            if (mapLIZ2 != null) {
                String strLIZ = C467910IGk.LIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getReleaseBuild()");
                mapLIZ2.put("release_build", strLIZ);
            }
            String str3 = null;
            if (map == null) {
                str = null;
            } else {
                str = map.get("sub_type");
            }
            if (!Intrinsics.areEqual(str, "")) {
                if (map != null) {
                    str3 = map.get("sub_type");
                }
                c1262860irJ.LJIILJJIL(str3);
            }
        }
        if (map != null) {
            C1261800ipb c1261800ipb5 = c1262610iqu.LIZ;
            String str4 = "0";
            if (c1261800ipb5 != null && (string = Long.valueOf(c1261800ipb5.LJFF).toString()) != null) {
                str4 = string;
            }
            map.put("cold_boot_timestamp_ms", str4);
        }
        C1261800ipb c1261800ipb6 = c1262610iqu.LIZ;
        if (c1261800ipb6 != null && (interfaceC1261860iph = c1261800ipb6.LJIIJ) != null) {
            String activityName = interfaceC1261860iph.getActivityName();
            if (activityName == null) {
                activityName = "";
            }
            c1262860irJ.LJIIJJI(activityName);
            String strLIZ2 = interfaceC1261860iph.LIZ();
            if (strLIZ2 != null) {
                str2 = strLIZ2;
            }
            c1262860irJ.LJIIL(str2);
        }
        c1262860irJ.LJIIIIZZ(map);
        return c1262860irJ;
    }
}
