package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01YL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YL {
    public final String LIZ;
    public final List<C0DPO> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01YL)) {
            return false;
        }
        C01YL c01yl = (C01YL) obj;
        return Intrinsics.areEqual(this.LIZ, c01yl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01yl.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BuyButtonVO(productName=");
        sb.append(this.LIZ);
        sb.append(", singleButtonVOList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01YL() {
        this(null, CollectionsKt__CollectionsKt.emptyList());
    }

    public C01YL(String str, List<C0DPO> singleButtonVOList) {
        Intrinsics.checkNotNullParameter(singleButtonVOList, "singleButtonVOList");
        this.LIZ = str;
        this.LIZIZ = singleButtonVOList;
    }
}
