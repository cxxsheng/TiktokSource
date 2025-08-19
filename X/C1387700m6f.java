package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m6f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387700m6f {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LIZLLL(C418110GKw.LIZIZ, "MemoLog", msg);
    }

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJFF(C418110GKw.LIZIZ, "MemoLog");
    }

    public static void LJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJII(C418110GKw.LIZIZ, "MemoLog", msg);
    }

    public static void LJFF(Throwable tr) {
        Intrinsics.checkNotNullParameter(tr, "tr");
        C1G59.LJIIIIZZ(C418110GKw.LIZIZ, "MemoLog", tr);
    }

    public static void LJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1G59.LJIILJJIL(C418110GKw.LIZIZ, "MemoLog", msg);
    }

    public static void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append("] ");
        sb.append(msg);
        C1G59.LIZLLL(c418110GKw, "MemoLog", StringBuilderCache.release(sb));
    }

    public static void LIZLLL(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append("] ");
        sb.append(msg);
        StringBuilderCache.release(sb);
        C1G59.LJFF(c418110GKw, "MemoLog");
    }

    public static void LJII(String subTag, String msg) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(subTag);
        sb.append("] ");
        sb.append(msg);
        C1G59.LJIILJJIL(c418110GKw, "MemoLog", StringBuilderCache.release(sb));
    }
}
