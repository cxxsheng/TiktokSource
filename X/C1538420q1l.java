package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q1l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538420q1l {
    public final String LIZ;

    public C1538420q1l(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = sessionId;
    }

    public static void LIZJ(C1538420q1l c1538420q1l, Throwable th) {
        C1484260ocP.LIZJ("AnnieFragment", th, false);
    }

    public final void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1484260ocP.LIZIZ(tag, LIZLLL(null, msg), false);
    }

    public final void LJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1484260ocP.LIZLLL(tag, LIZLLL(null, msg), false);
    }

    public final String LIZLLL(String str, String str2) {
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{\"session_id\": \"");
            sb.append(this.LIZ);
            sb.append("\", \"name\": \"");
            sb.append(str);
            sb.append("\", \"msg\": \"");
            sb.append(str2);
            sb.append("\"}");
            String strRelease = StringBuilderCache.release(sb);
            if (strRelease != null) {
                return strRelease;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("{\"session_id\": \"");
        sb2.append(this.LIZ);
        sb2.append("\", \"msg\": \"");
        sb2.append(str2);
        sb2.append("\"}");
        return StringBuilderCache.release(sb2);
    }

    public final void LJFF(String tag, String stage, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1484260ocP.LIZLLL(tag, LIZLLL(stage, msg), false);
    }

    public static void LIZIZ(C1538420q1l c1538420q1l, String tag, String stage, String msg) {
        c1538420q1l.getClass();
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1484260ocP.LIZIZ(tag, c1538420q1l.LIZLLL(stage, msg), false);
    }
}
