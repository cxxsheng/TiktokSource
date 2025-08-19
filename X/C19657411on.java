package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11on, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19657411on implements DetailPageViewItemProps {
    public static final /* synthetic */ int LJII = 0;
    public final String LIZ;
    public final List<C19658011ot> LIZIZ;
    public final Boolean LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public DetailPageViewItemProps LJFF;
    public final Float LJI;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19657411on)) {
            return false;
        }
        C19657411on c19657411on = (C19657411on) obj;
        return Intrinsics.areEqual(this.LIZ, c19657411on.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19657411on.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19657411on.LIZJ) && this.LIZLLL == c19657411on.LIZLLL && Intrinsics.areEqual(this.LJ, c19657411on.LJ) && Intrinsics.areEqual(this.LJFF, c19657411on.LJFF) && Intrinsics.areEqual((Object) this.LJI, (Object) c19657411on.LJI);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 32;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31;
        DetailPageViewItemProps detailPageViewItemProps = this.LJFF;
        int iHashCode3 = (iHashCode2 + (detailPageViewItemProps == null ? 0 : detailPageViewItemProps.hashCode())) * 31;
        Float f = this.LJI;
        return iHashCode3 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NavBarProps(ID=");
        sb.append(this.LIZ);
        sb.append(", navInfo=");
        sb.append(this.LIZIZ);
        sb.append(", hideNav=");
        sb.append(this.LIZJ);
        sb.append(", tabStyle=");
        sb.append(this.LIZLLL);
        sb.append(", currentNav=");
        sb.append(this.LJ);
        sb.append(", contentProp=");
        sb.append(this.LJFF);
        sb.append(", dialogSlideOffset=");
        sb.append(this.LJI);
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

    public C19657411on(String ID, List<C19658011ot> navInfo, Boolean bool, int i, String currentNav, DetailPageViewItemProps detailPageViewItemProps, Float f) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(navInfo, "navInfo");
        Intrinsics.checkNotNullParameter(currentNav, "currentNav");
        this.LIZ = ID;
        this.LIZIZ = navInfo;
        this.LIZJ = bool;
        this.LIZLLL = i;
        this.LJ = currentNav;
        this.LJFF = detailPageViewItemProps;
        this.LJI = f;
    }
}
