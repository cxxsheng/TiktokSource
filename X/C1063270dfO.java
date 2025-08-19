package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dfO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063270dfO implements InterfaceC374110Ees {
    public final AbstractC1049740dJZ LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1063270dfO) && Intrinsics.areEqual(this.LIZ, ((C1063270dfO) obj).LIZ);
    }

    public final int hashCode() {
        AbstractC1049740dJZ abstractC1049740dJZ = this.LIZ;
        if (abstractC1049740dJZ == null) {
            return 0;
        }
        return abstractC1049740dJZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioCommentRecordBtnState(pageEvent=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1063270dfO() {
        this(null);
    }

    public C1063270dfO(AbstractC1049740dJZ abstractC1049740dJZ) {
        this.LIZ = abstractC1049740dJZ;
    }
}
