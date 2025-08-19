package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HNc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2360891HNc {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: [");
        sb.append("rpc");
        sb.append("], ");
        sb.append(msg);
        System.out.println((Object) StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("info: [");
        sb.append("rpc");
        sb.append("], ");
        sb.append(msg);
        System.out.println((Object) StringBuilderCache.release(sb));
    }
}
