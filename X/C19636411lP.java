package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11lP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19636411lP implements DetailPageViewItemProps {
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final C19638011lf LIZJ;
    public final int LIZLLL;
    public final String LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C19636411lP() {
        this((Boolean) null, (C19638011lf) (0 == true ? 1 : 0), 0, (String) (0 == true ? 1 : 0), 31);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19636411lP)) {
            return false;
        }
        C19636411lP c19636411lP = (C19636411lP) obj;
        return Intrinsics.areEqual(this.LIZ, c19636411lP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19636411lP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19636411lP.LIZJ) && this.LIZLLL == c19636411lP.LIZLLL && Intrinsics.areEqual(this.LJ, c19636411lP.LJ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return "col_list_bottom_loading";
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 30;
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        C19638011lf c19638011lf = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (c19638011lf == null ? 0 : c19638011lf.hashCode())) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomLoadingProps(isLoading=");
        sb.append(this.LIZ);
        sb.append(", isLoadError=");
        sb.append(this.LIZIZ);
        sb.append(", pageInfo=");
        sb.append(this.LIZJ);
        sb.append(", dataSize=");
        sb.append(this.LIZLLL);
        sb.append(", _id=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }

    public C19636411lP(Boolean bool, Boolean bool2, C19638011lf c19638011lf, int i, String str) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = c19638011lf;
        this.LIZLLL = i;
        this.LJ = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C19636411lP(Boolean bool, C19638011lf c19638011lf, int i, String str, int i2) {
        Boolean bool2;
        int i3 = i;
        C19638011lf c19638011lf2 = c19638011lf;
        Boolean bool3 = (i2 & 1) != 0 ? Boolean.TRUE : bool;
        if ((i2 & 2) != 0) {
            bool2 = Boolean.FALSE;
        } else {
            bool2 = null;
        }
        this(bool3, bool2, (i2 & 4) != 0 ? null : c19638011lf2, (i2 & 8) != 0 ? 0 : i3, (i2 & 16) == 0 ? str : null);
    }
}
