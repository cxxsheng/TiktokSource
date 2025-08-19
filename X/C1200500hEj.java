package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hEj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200500hEj {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZIZ("SearchAiLog", msg);
    }

    public static void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1181120gjT.LIZJ("SearchAiLog", msg, null);
    }

    public static void LJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJII("SearchAiLog", msg);
    }

    public static void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        CrashlyticsWrapper.log(3, tag, msg);
    }

    public static void LJFF(String str, Throwable th) {
        if (str == null) {
            str = "";
        }
        C1181120gjT.LIZJ("SearchAiLog", str, th);
    }

    public static void LJII(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        CrashlyticsWrapper.log(4, tag, msg);
    }

    public static void LJIIIIZZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LJIIIZ(tag, str, null);
    }

    public static void LJ(String tag, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (str == null && (th == null || (str = th.getMessage()) == null)) {
            str = "";
        }
        C1181120gjT.LIZJ(tag, str, th);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(java.lang.String r3, java.lang.String r4, java.lang.Throwable r5) {
        /*
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            if (r5 == 0) goto L32
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r1 = "\n"
            if (r4 == 0) goto L16
            r2.append(r4)
            r2.append(r1)
        L16:
            java.lang.String r0 = r5.getMessage()
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = com.ss.android.agilelogger.utils.StackTraceUtils.getStackTraceString(r5)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            if (r0 == 0) goto L32
            r4 = r0
        L2e:
            X.C1181120gjT.LJFF(r3, r4)
            return
        L32:
            if (r4 != 0) goto L2e
            java.lang.String r4 = ""
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1200500hEj.LJIIIZ(java.lang.String, java.lang.String, java.lang.Throwable):void");
    }
}
