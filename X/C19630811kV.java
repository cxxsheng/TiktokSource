package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11kV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19630811kV implements DetailPageViewItemProps {
    public final String LIZ;
    public final C19630911kW LIZIZ;
    public final C19630711kU LIZJ;
    public final C19626811jr LIZLLL;
    public final Float LJ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19630811kV)) {
            return false;
        }
        C19630811kV c19630811kV = (C19630811kV) obj;
        return Intrinsics.areEqual(this.LIZ, c19630811kV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19630811kV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19630811kV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19630811kV.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c19630811kV.LJ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 20;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C19630911kW c19630911kW = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c19630911kW == null ? 0 : c19630911kW.hashCode())) * 31;
        C19630711kU c19630711kU = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c19630711kU == null ? 0 : c19630711kU.hashCode())) * 31;
        C19626811jr c19626811jr = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c19626811jr == null ? 0 : c19626811jr.hashCode())) * 31;
        Float f = this.LJ;
        return iHashCode4 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudPlayButtonProps(ID=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", style=");
        sb.append(this.LIZJ);
        sb.append(", commonData=");
        sb.append(this.LIZLLL);
        sb.append(", dialogSlideOffset=");
        sb.append(this.LJ);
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

    public C19630811kV(String ID, C19630911kW c19630911kW, C19630711kU c19630711kU, C19626811jr c19626811jr, Float f) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = c19630911kW;
        this.LIZJ = c19630711kU;
        this.LIZLLL = c19626811jr;
        this.LJ = f;
    }
}
