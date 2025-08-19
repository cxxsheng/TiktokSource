package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19663611pn extends C19659011p3<DetailPageViewItemProps> implements DetailPageViewItemProps {
    public final C19619711ii LIZIZ;
    public final int LIZJ;
    public final C19663811pp LIZLLL;
    public final C19663911pq LJ;
    public final C19664011pr LJFF;
    public final C19664111ps LJI;
    public final List<DetailPageViewItemProps> LJII;
    public final C19664311pu LJIIIIZZ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19663611pn)) {
            return false;
        }
        C19663611pn c19663611pn = (C19663611pn) obj;
        return Intrinsics.areEqual(this.LIZIZ, c19663611pn.LIZIZ) && this.LIZJ == c19663611pn.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19663611pn.LIZLLL) && Intrinsics.areEqual(this.LJ, c19663611pn.LJ) && Intrinsics.areEqual(this.LJFF, c19663611pn.LJFF) && Intrinsics.areEqual(this.LJI, c19663611pn.LJI) && Intrinsics.areEqual(this.LJII, c19663611pn.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19663611pn.LJIIIIZZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return "scaffold";
    }

    public final int hashCode() {
        C19619711ii c19619711ii = this.LIZIZ;
        int iHashCode = (((c19619711ii == null ? 0 : c19619711ii.hashCode()) * 31) + this.LIZJ) * 31;
        C19663811pp c19663811pp = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c19663811pp == null ? 0 : c19663811pp.hashCode())) * 31;
        C19663911pq c19663911pq = this.LJ;
        int iHashCode3 = (iHashCode2 + (c19663911pq == null ? 0 : c19663911pq.hashCode())) * 31;
        C19664011pr c19664011pr = this.LJFF;
        return ((((((iHashCode3 + (c19664011pr != null ? c19664011pr.hashCode() : 0)) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScaffoldProps(data=");
        sb.append(this.LIZIZ);
        sb.append(", itemType=");
        sb.append(this.LIZJ);
        sb.append(", titleBar=");
        sb.append(this.LIZLLL);
        sb.append(", bottomConvertBar=");
        sb.append(this.LJ);
        sb.append(", bottomFloatingArea=");
        sb.append(this.LJFF);
        sb.append(", dragBar=");
        sb.append(this.LJI);
        sb.append(", itemList=");
        sb.append(this.LJII);
        sb.append(", outerRVScrollData=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C19663611pn(C19619711ii c19619711ii, int i, C19663811pp c19663811pp, C19663911pq c19663911pq, C19664011pr c19664011pr, C19664111ps dragBar, List<? extends DetailPageViewItemProps> itemList, C19664311pu outerRVScrollData) {
        super(itemList);
        Intrinsics.checkNotNullParameter(dragBar, "dragBar");
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(outerRVScrollData, "outerRVScrollData");
        this.LIZIZ = c19619711ii;
        this.LIZJ = i;
        this.LIZLLL = c19663811pp;
        this.LJ = c19663911pq;
        this.LJFF = c19664011pr;
        this.LJI = dragBar;
        this.LJII = itemList;
        this.LJIIIIZZ = outerRVScrollData;
    }
}
