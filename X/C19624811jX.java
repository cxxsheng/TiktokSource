package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19624811jX implements DetailPageViewItemProps {
    public final String LIZ;
    public final C19619011ib LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final C19626811jr LJ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19624811jX)) {
            return false;
        }
        C19624811jX c19624811jX = (C19624811jX) obj;
        return Intrinsics.areEqual(this.LIZ, c19624811jX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19624811jX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19624811jX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19624811jX.LIZLLL) && Intrinsics.areEqual(this.LJ, c19624811jX.LJ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 17;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C19619011ib c19619011ib = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c19619011ib == null ? 0 : c19619011ib.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C19626811jr c19626811jr = this.LJ;
        return iHashCode4 + (c19626811jr != null ? c19626811jr.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelativeBigGameProps(ID=");
        sb.append(this.LIZ);
        sb.append(", downloadBtnData=");
        sb.append(this.LIZIZ);
        sb.append(", gameDescription=");
        sb.append(this.LIZJ);
        sb.append(", gameIcon=");
        sb.append(this.LIZLLL);
        sb.append(", commonData=");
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

    public C19624811jX(String ID, C19619011ib c19619011ib, String str, String str2, C19626811jr c19626811jr) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = c19619011ib;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = c19626811jr;
    }
}
