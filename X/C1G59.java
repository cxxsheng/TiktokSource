package X;

import android.util.Log;
import com.bytedance.ecg_engine.api.trace.StatusCode;
import com.bytedance.ecg_engine.buz.BuzTracerProvider;
import com.ss.android.ugc.aweme.ecg.EnableEcg;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.ToolsALogEnableLevel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G59, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G59 {
    public static final int LIZ = ToolsALogEnableLevel.LIZ();

    @JvmStatic
    public static final void LJ(ToolsLogBusiness tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @JvmStatic
    public static final String LJIIL(Throwable th) {
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof UnknownHostException) {
                return "UnknownHostException";
            }
        }
        String stackTraceString = Log.getStackTraceString(th);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        return stackTraceString;
    }

    @JvmStatic
    public static final void LIZJ(ToolsLogBusiness tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIILL(3, tag.getValue(), null, str);
    }

    @JvmStatic
    public static final void LJFF(ToolsLogBusiness tag, String subTag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
    }

    @JvmStatic
    public static final void LJI(ToolsLogBusiness tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIILL(6, tag.getValue(), null, str);
    }

    @JvmStatic
    public static final void LJIILIIL(ToolsLogBusiness tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIILL(4, tag.getValue(), null, str);
    }

    @JvmStatic
    public static final void LJIJ(ToolsLogBusiness tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIILL(5, tag.getValue(), null, str);
    }

    @JvmStatic
    public static final void LJIIIZ(ToolsLogBusiness tag, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIILL(6, tag.getValue(), null, LJIIL(th));
    }

    public static void LJIIJ(C1G5C c1g5c, Long l) {
        Intrinsics.checkNotNullParameter(c1g5c, "<this>");
        if (!EnableEcg.LIZ()) {
            return;
        }
        if (l != null) {
            c1g5c.LIZLLL(l.longValue(), TimeUnit.MILLISECONDS);
        } else {
            c1g5c.end();
        }
    }

    public static void LJIILLIIL(C1G5C c1g5c, Map attributes) {
        Intrinsics.checkNotNullParameter(c1g5c, "<this>");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        if (!EnableEcg.LIZ()) {
            return;
        }
        for (Map.Entry entry : ((HashMap) attributes).entrySet()) {
            c1g5c.setAttribute((String) entry.getKey(), (String) entry.getValue());
        }
    }

    @JvmStatic
    public static final void LIZLLL(ToolsLogBusiness tag, String subTag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        LJIILL(3, tag.getValue(), subTag, str);
    }

    @JvmStatic
    public static final void LJII(ToolsLogBusiness tag, String subTag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        LJIILL(6, tag.getValue(), subTag, str);
    }

    @JvmStatic
    public static final void LJIIIIZZ(ToolsLogBusiness tag, String subTag, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        LJIILL(6, tag.getValue(), subTag, LJIIL(th));
    }

    @JvmStatic
    public static final void LJIILJJIL(ToolsLogBusiness tag, String subTag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        LJIILL(4, tag.getValue(), subTag, str);
    }

    @JvmStatic
    public static final void LJIIZILJ(ToolsLogBusiness tag, String subTag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        LJIILL(2, tag.getValue(), subTag, str);
    }

    @JvmStatic
    public static final void LJIJI(ToolsLogBusiness tag, String subTag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        LJIILL(5, tag.getValue(), subTag, str);
    }

    public static C1G5C LIZ(Long l, String serviceName, String spanName) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(spanName, "spanName");
        if (!EnableEcg.LIZ()) {
            return null;
        }
        C1G5A c1g5aLIZ = new BuzTracerProvider(serviceName).LIZ().LIZ(spanName);
        c1g5aLIZ.LIZJ();
        if (l != null) {
            c1g5aLIZ.LIZ(l.longValue(), TimeUnit.MILLISECONDS);
        }
        return c1g5aLIZ.LIZIZ();
    }

    public static void LJIIJJI(C1G5C c1g5c, String error, Long l) {
        Intrinsics.checkNotNullParameter(c1g5c, "<this>");
        Intrinsics.checkNotNullParameter(error, "error");
        if (!EnableEcg.LIZ()) {
            return;
        }
        c1g5c.LIZJ(StatusCode.ERROR, error);
        if (l != null) {
            c1g5c.LIZLLL(l.longValue(), TimeUnit.MILLISECONDS);
        } else {
            c1g5c.end();
        }
    }

    public static C1G5C LIZIZ(String serviceName, String spanName, C1G5C parent, long j) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(spanName, "spanName");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (!EnableEcg.LIZ()) {
            return null;
        }
        C1G5A c1g5aLIZ = new BuzTracerProvider(serviceName).LIZ().LIZ(spanName);
        Intrinsics.checkNotNullExpressionValue(c1g5aLIZ, "spanBuilder(...)");
        C1G5B.LIZIZ(c1g5aLIZ, parent);
        c1g5aLIZ.LIZ(j, TimeUnit.MILLISECONDS);
        return c1g5aLIZ.LIZIZ();
    }

    public static void LJIILL(int i, String str, String str2, String str3) {
        boolean z;
        if (i < LIZ) {
            return;
        }
        if (str3 == null) {
            str3 = "";
        }
        StringBuilder sb = new StringBuilder(str3);
        if (sb.length() == 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Tools-Client");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb2.append('.');
            sb2.append(str);
        }
        if (str2 != null && str2.length() != 0) {
            sb2.append('.');
            sb2.append(str2);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        CreativeMonitorExperiment.LIZIZ(i, string, sb.toString());
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    if (i == 6) {
                        C1G6M c1g6m = C1G6M.LIZ;
                        String string2 = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        Intrinsics.checkNotNullParameter(C1G6M.LIZ, "<this>");
                        C1G6M.LIZ(string2, "LogError");
                        return;
                    }
                    return;
                }
                C1G6M c1g6m2 = C1G6M.LIZ;
                String string3 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                Intrinsics.checkNotNullParameter(C1G6M.LIZ, "<this>");
                C1G6M.LIZ(string3, "LogWarning");
                return;
            }
            C1G6M c1g6m3 = C1G6M.LIZ;
            String string4 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
            Intrinsics.checkNotNullParameter(C1G6M.LIZ, "<this>");
            C1G6M.LIZ(string4, "LogInfo");
            return;
        }
        C1G6M c1g6m4 = C1G6M.LIZ;
        String string5 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
        Intrinsics.checkNotNullParameter(C1G6M.LIZ, "<this>");
        C1G6M.LIZ(string5, "LogDebug");
    }
}
