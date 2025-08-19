package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lh1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371800lh1 extends AbstractC1371810lh2 {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1371800lh1) && Intrinsics.areEqual(this.LIZ, ((C1371800lh1) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdvanceEditSingleText(stickerUUID=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1371800lh1(String str) {
        this.LIZ = str;
    }
}
