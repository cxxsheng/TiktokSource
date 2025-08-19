package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2363201HVz {
    public final ByteOrder LIZ;
    public final int LIZIZ;

    public C2363201HVz(C2363141HVt this$0, ByteOrder mpEndian, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(mpEndian, "mpEndian");
        this.LIZ = mpEndian;
        this.LIZIZ = i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MPFHeader(\n                mpEndian=");
        sb.append(this.LIZ);
        sb.append(", \n                offsetOfFirstIFD=");
        sb.append(this.LIZIZ);
        sb.append("\n                )");
        return StringBuilderCache.release(sb);
    }
}
