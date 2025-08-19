package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EgT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C375100EgT {
    public final List<InterfaceC375120EgV> LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{mate_count: ");
        sb.append(this.LIZIZ);
        sb.append(", cf_count: ");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C375100EgT(List<? extends InterfaceC375120EgV> items, int i, int i2) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZ = items;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
