package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LL {
    public String[] LIZ;
    public List<Integer> LIZIZ;

    public C01LL() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01LL)) {
            return false;
        }
        C01LL c01ll = (C01LL) obj;
        return Intrinsics.areEqual(this.LIZ, c01ll.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01ll.LIZIZ);
    }

    public final int hashCode() {
        String[] strArr = this.LIZ;
        return ((strArr == null ? 0 : Arrays.hashCode(strArr)) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxAuthStrategyConfig(lynxSignVerifyWhiteList=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", forceDegradeCodeList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01LL(int i) {
        List<Integer> forceDegradeCodeList = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(forceDegradeCodeList, "forceDegradeCodeList");
        this.LIZ = null;
        this.LIZIZ = forceDegradeCodeList;
    }
}
