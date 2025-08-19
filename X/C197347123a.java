package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.123a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197347123a {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZLLL("", msg);
    }

    public static void LIZ(String subTag, String msg) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(subTag);
        sb.append(" -> ");
        sb.append(msg);
        C1EWE.LIZIZ(6, "LiveCloudGame", StringBuilderCache.release(sb));
    }

    public static void LIZLLL(String subTag, String msg) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(subTag);
        sb.append(" -> ");
        sb.append(msg);
        C1EWE.LIZIZ(4, "LiveCloudGame", StringBuilderCache.release(sb));
    }

    public static void LJ(String subTag, String msg) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(subTag);
        sb.append(" -> ");
        sb.append(msg);
        C1EWE.LIZIZ(5, "LiveCloudGame", StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String subTag, String msg, Throwable e) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(subTag);
        sb.append(" -> ");
        sb.append(msg);
        C1EWE.LIZLLL("LiveCloudGame", StringBuilderCache.release(sb), e);
    }
}
