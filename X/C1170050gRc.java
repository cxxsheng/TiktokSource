package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gRc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170050gRc {
    @JvmStatic
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg: ");
        sb.append(msg);
        C1181120gjT.LIZ("voice_search", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg: ");
        sb.append(msg);
        C1181120gjT.LIZLLL("voice_search", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZIZ(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("msg: ");
        sb.append(msg);
        C1181120gjT.LIZJ("voice_search", StringBuilderCache.release(sb), th);
    }
}
