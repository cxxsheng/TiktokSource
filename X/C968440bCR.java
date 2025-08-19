package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968440bCR implements DetailPageViewItemProps {
    public final String LIZ;
    public final DetailPageViewItemProps LIZIZ;
    public final DetailPageViewItemProps LIZJ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968440bCR)) {
            return false;
        }
        C968440bCR c968440bCR = (C968440bCR) obj;
        return Intrinsics.areEqual(this.LIZ, c968440bCR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968440bCR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968440bCR.LIZJ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 19;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        DetailPageViewItemProps detailPageViewItemProps = this.LIZIZ;
        int iHashCode2 = (iHashCode + (detailPageViewItemProps == null ? 0 : detailPageViewItemProps.hashCode())) * 31;
        DetailPageViewItemProps detailPageViewItemProps2 = this.LIZJ;
        return iHashCode2 + (detailPageViewItemProps2 != null ? detailPageViewItemProps2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TwoActionButtonItemProps(ID=");
        sb.append(this.LIZ);
        sb.append(", leftProps=");
        sb.append(this.LIZIZ);
        sb.append(", rightProps=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }

    public C968440bCR(String ID, DetailPageViewItemProps detailPageViewItemProps, DetailPageViewItemProps detailPageViewItemProps2) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = detailPageViewItemProps;
        this.LIZJ = detailPageViewItemProps2;
    }
}
