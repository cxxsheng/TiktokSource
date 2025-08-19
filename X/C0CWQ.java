package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.dto.elements.KolReviewElement;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWQ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWQ implements C0CWR {
    public final String LIZ;
    public final InterfaceC321340Cbx LIZIZ;
    public final List<KolReviewElement> LIZJ;

    @Override // X.C0CWR
    public final ECUrlModel LIZ() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWQ)) {
            return false;
        }
        C0CWQ c0cwq = (C0CWQ) obj;
        return Intrinsics.areEqual(this.LIZ, c0cwq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cwq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cwq.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        InterfaceC321340Cbx interfaceC321340Cbx = this.LIZIZ;
        int iHashCode2 = (iHashCode + (interfaceC321340Cbx == null ? 0 : interfaceC321340Cbx.hashCode())) * 31;
        List<KolReviewElement> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PioneerVO(contentDescription=");
        sb.append(this.LIZ);
        sb.append(", headViewAction=");
        sb.append(this.LIZIZ);
        sb.append(", kolReviewList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0CWR
    public final String getDescription() {
        return this.LIZ;
    }

    @Override // X.C0CWR
    public final List<ECUrlModel> LIZIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public C0CWQ(String str, InterfaceC321340Cbx interfaceC321340Cbx, List<KolReviewElement> list) {
        this.LIZ = str;
        this.LIZIZ = interfaceC321340Cbx;
        this.LIZJ = list;
    }
}
