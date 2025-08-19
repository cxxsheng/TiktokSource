package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969550bEE implements DetailPageViewItemProps {
    public final String LIZ;
    public final DetailPageViewItemProps LIZIZ;
    public final Float LIZJ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969550bEE)) {
            return false;
        }
        C969550bEE c969550bEE = (C969550bEE) obj;
        return Intrinsics.areEqual(this.LIZ, c969550bEE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c969550bEE.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c969550bEE.LIZJ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 42;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        DetailPageViewItemProps detailPageViewItemProps = this.LIZIZ;
        int iHashCode2 = (iHashCode + (detailPageViewItemProps == null ? 0 : detailPageViewItemProps.hashCode())) * 31;
        Float f = this.LIZJ;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopHeadColProps(ID=");
        sb.append(this.LIZ);
        sb.append(", colProps=");
        sb.append(this.LIZIZ);
        sb.append(", dialogSlideOffset=");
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

    public C969550bEE(String ID, DetailPageViewItemProps detailPageViewItemProps, Float f) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = detailPageViewItemProps;
        this.LIZJ = f;
    }
}
