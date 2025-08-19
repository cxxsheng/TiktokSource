package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.ToolsALogEnableLevel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "VELog写入到Default日志中")
/* renamed from: X.0fnm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145350fnm {
    public static final int LIZ = ToolsALogEnableLevel.LIZ();

    @JvmStatic
    public static final void LIZ(ToolsLogBusiness tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LIZLLL(3, tag.getValue(), str);
    }

    @JvmStatic
    public static final void LIZIZ(ToolsLogBusiness tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LIZLLL(6, tag.getValue(), str);
    }

    @JvmStatic
    public static final void LIZJ(ToolsLogBusiness tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LIZLLL(4, tag.getValue(), str);
    }

    @JvmStatic
    public static final void LJ(ToolsLogBusiness tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LIZLLL(5, tag.getValue(), str);
    }

    public static void LIZLLL(int i, String str, String str2) {
        if (i < LIZ) {
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        StringBuilder sb = new StringBuilder(str2);
        if (sb.length() == 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Tools-Client");
        if (str != null && str.length() != 0) {
            sb2.append('.');
            sb2.append(str);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = sb.toString();
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        CrashlyticsWrapper.log(i, string, string2);
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    if (i == 6) {
                        C1G6M c1g6m = C1G6M.LIZ;
                        String string3 = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                        Intrinsics.checkNotNullParameter(C1G6M.LIZ, "<this>");
                        C1G6M.LIZ(string3, "LogError");
                        return;
                    }
                    return;
                }
                C1G6M c1g6m2 = C1G6M.LIZ;
                String string4 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                Intrinsics.checkNotNullParameter(C1G6M.LIZ, "<this>");
                C1G6M.LIZ(string4, "LogWarning");
                return;
            }
            C1G6M c1g6m3 = C1G6M.LIZ;
            String string5 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
            Intrinsics.checkNotNullParameter(C1G6M.LIZ, "<this>");
            C1G6M.LIZ(string5, "LogInfo");
            return;
        }
        C1G6M c1g6m4 = C1G6M.LIZ;
        String string6 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
        Intrinsics.checkNotNullParameter(C1G6M.LIZ, "<this>");
        C1G6M.LIZ(string6, "LogDebug");
    }
}
