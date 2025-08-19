package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lw7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563160Lw7 {
    public final List<C563150Lw6> LIZ;
    public final List<C563140Lw5> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C563160Lw7)) {
            return false;
        }
        C563160Lw7 c563160Lw7 = (C563160Lw7) obj;
        return Intrinsics.areEqual(this.LIZ, c563160Lw7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c563160Lw7.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<C563140Lw5> list = this.LIZIZ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public C563160Lw7() {
        this(CollectionsKt__CollectionsKt.emptyList(), null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LabelConfigDsl(labelList=");
        sb.append(this.LIZ);
        sb.append(", condition=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C563160Lw7(List<C563150Lw6> labelList, List<C563140Lw5> list) {
        Intrinsics.checkNotNullParameter(labelList, "labelList");
        this.LIZ = labelList;
        this.LIZIZ = list;
    }
}
