package X;

import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15fB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20617015fB {
    public final Boolean LIZ;
    public final List<InFeedProductV2> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20617015fB)) {
            return false;
        }
        C20617015fB c20617015fB = (C20617015fB) obj;
        return Intrinsics.areEqual(this.LIZ, c20617015fB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20617015fB.LIZIZ) && this.LIZJ == c20617015fB.LIZJ && this.LIZLLL == c20617015fB.LIZLLL;
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<InFeedProductV2> list = this.LIZIZ;
        return ((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeepFeedProductResponseState(success=");
        sb.append(this.LIZ);
        sb.append(", inFeedProductList=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", isLoading=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20617015fB(boolean z, boolean z2, List list, Boolean bool) {
        this.LIZ = bool;
        this.LIZIZ = list;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
