package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11nU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19649311nU implements DetailPageViewItemProps {
    public final String LIZ;
    public final C19642611mP LIZIZ;
    public final C19626811jr LIZJ;
    public final C0QPY LIZLLL;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19649311nU)) {
            return false;
        }
        C19649311nU c19649311nU = (C19649311nU) obj;
        return Intrinsics.areEqual(this.LIZ, c19649311nU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19649311nU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19649311nU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19649311nU.LIZLLL);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 26;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C19642611mP c19642611mP = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c19642611mP == null ? 0 : c19642611mP.hashCode())) * 31;
        C19626811jr c19626811jr = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c19626811jr == null ? 0 : c19626811jr.hashCode())) * 31;
        C0QPY c0qpy = this.LIZLLL;
        return iHashCode3 + (c0qpy != null ? c0qpy.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleReserveButtonProps(ID=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", commonData=");
        sb.append(this.LIZJ);
        sb.append(", reserveButtonParams=");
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

    public C19649311nU(String ID, C19642611mP c19642611mP, C19626811jr c19626811jr, C0QPY c0qpy) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = c19642611mP;
        this.LIZJ = c19626811jr;
        this.LIZLLL = c0qpy;
    }
}
