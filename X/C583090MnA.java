package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MnA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583090MnA {
    public final C588060MvB LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C583090MnA) && Intrinsics.areEqual(this.LIZ, ((C583090MnA) obj).LIZ);
    }

    public final int hashCode() {
        C588060MvB c588060MvB = this.LIZ;
        if (c588060MvB == null) {
            return 0;
        }
        return c588060MvB.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallNetApplierDynamicParams(pageCardManager=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C583090MnA(C588060MvB c588060MvB) {
        this.LIZ = c588060MvB;
    }
}
