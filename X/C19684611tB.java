package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11tB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19684611tB implements DetailPageViewItemProps {
    public final String LIZ;
    public final int LIZIZ;
    public final Float LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final GameImageBundler LJFF;
    public final List<String> LJI;
    public final String LJII;
    public final List<C19684911tE> LJIIIIZZ;
    public final C19681011sb LJIIIZ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19684611tB)) {
            return false;
        }
        C19684611tB c19684611tB = (C19684611tB) obj;
        return Intrinsics.areEqual(this.LIZ, c19684611tB.LIZ) && this.LIZIZ == c19684611tB.LIZIZ && Intrinsics.areEqual((Object) this.LIZJ, (Object) c19684611tB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19684611tB.LIZLLL) && Intrinsics.areEqual(this.LJ, c19684611tB.LJ) && Intrinsics.areEqual(this.LJFF, c19684611tB.LJFF) && Intrinsics.areEqual(this.LJI, c19684611tB.LJI) && Intrinsics.areEqual(this.LJII, c19684611tB.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19684611tB.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19684611tB.LJIIIZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 36;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        Float f = this.LIZJ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        GameImageBundler gameImageBundler = this.LJFF;
        int iHashCode5 = (iHashCode4 + (gameImageBundler == null ? 0 : gameImageBundler.hashCode())) * 31;
        List<String> list = this.LJI;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<C19684911tE> list2 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        C19681011sb c19681011sb = this.LJIIIZ;
        return iHashCode8 + (c19681011sb != null ? c19681011sb.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderGameDetailInfoV3Props(ID=");
        sb.append(this.LIZ);
        sb.append(", style=");
        sb.append(this.LIZIZ);
        sb.append(", dialogSlideOffset=");
        sb.append(this.LIZJ);
        sb.append(", name=");
        sb.append(this.LIZLLL);
        sb.append(", icon=");
        sb.append(this.LJ);
        sb.append(", iconBundler=");
        sb.append(this.LJFF);
        sb.append(", tags=");
        sb.append(this.LJI);
        sb.append(", shortAdditionalDesc=");
        sb.append(this.LJII);
        sb.append(", noticeList=");
        sb.append(this.LJIIIIZZ);
        sb.append(", officialAccountInfo=");
        sb.append(this.LJIIIZ);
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

    public C19684611tB(String ID, int i, Float f, String str, String str2, GameImageBundler gameImageBundler, List<String> list, String str3, List<C19684911tE> list2, C19681011sb c19681011sb) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = gameImageBundler;
        this.LJI = list;
        this.LJII = str3;
        this.LJIIIIZZ = list2;
        this.LJIIIZ = c19681011sb;
    }
}
