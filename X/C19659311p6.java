package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11p6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19659311p6 implements DetailPageViewItemProps {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final List<C19658811p1> LIZJ;
    public final int LIZLLL;
    public final Boolean LJ;
    public final String LJFF;
    public final Float LJI;
    public final Integer LJII;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19659311p6)) {
            return false;
        }
        C19659311p6 c19659311p6 = (C19659311p6) obj;
        return Intrinsics.areEqual(this.LIZ, c19659311p6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19659311p6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19659311p6.LIZJ) && this.LIZLLL == c19659311p6.LIZLLL && Intrinsics.areEqual(this.LJ, c19659311p6.LJ) && Intrinsics.areEqual(this.LJFF, c19659311p6.LJFF) && Intrinsics.areEqual((Object) this.LJI, (Object) c19659311p6.LJI) && Intrinsics.areEqual(this.LJII, c19659311p6.LJII);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 51;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        Boolean bool = this.LJ;
        int iHashCode2 = (((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        Float f = this.LJI;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.LJII;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NavTabProps(componentId=");
        sb.append(this.LIZ);
        sb.append(", componentClass=");
        sb.append(this.LIZIZ);
        sb.append(", tabList=");
        sb.append(this.LIZJ);
        sb.append(", tabStyle=");
        sb.append(this.LIZLLL);
        sb.append(", hideNav=");
        sb.append(this.LJ);
        sb.append(", currentTab=");
        sb.append(this.LJFF);
        sb.append(", dialogSlideOffset=");
        sb.append(this.LJI);
        sb.append(", dialogState=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }

    public C19659311p6(String componentId, String componentClass, List<C19658811p1> tabList, int i, Boolean bool, String currentTab, Float f, Integer num) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(componentClass, "componentClass");
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Intrinsics.checkNotNullParameter(currentTab, "currentTab");
        this.LIZ = componentId;
        this.LIZIZ = componentClass;
        this.LIZJ = tabList;
        this.LIZLLL = i;
        this.LJ = bool;
        this.LJFF = currentTab;
        this.LJI = f;
        this.LJII = num;
    }
}
