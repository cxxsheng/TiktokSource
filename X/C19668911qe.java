package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11qe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19668911qe implements DetailPageViewItemProps {
    public final String LIZ;
    public final C19687111ta LIZIZ;
    public final boolean LIZJ;
    public final C19626811jr LIZLLL;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19668911qe)) {
            return false;
        }
        C19668911qe c19668911qe = (C19668911qe) obj;
        return Intrinsics.areEqual(this.LIZ, c19668911qe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19668911qe.LIZIZ) && this.LIZJ == c19668911qe.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19668911qe.LIZLLL);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 0;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C19687111ta c19687111ta = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (c19687111ta == null ? 0 : c19687111ta.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        C19626811jr c19626811jr = this.LIZLLL;
        return iHashCode2 + (c19626811jr != null ? c19626811jr.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameIntroItemProps(ID=");
        sb.append(this.LIZ);
        sb.append(", gameInfo=");
        sb.append(this.LIZIZ);
        sb.append(", introExpand=");
        sb.append(this.LIZJ);
        sb.append(", commonData=");
        sb.append(this.LIZLLL);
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

    public C19668911qe(String ID, C19687111ta c19687111ta, boolean z, C19626811jr c19626811jr) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = c19687111ta;
        this.LIZJ = z;
        this.LIZLLL = c19626811jr;
    }
}
