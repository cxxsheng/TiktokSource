package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11pI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19660511pI implements DetailPageViewItemProps {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final List<C19660711pK> LIZIZ;
    public final int LIZJ;
    public final Boolean LIZLLL;
    public final String LJ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19660511pI)) {
            return false;
        }
        C19660511pI c19660511pI = (C19660511pI) obj;
        return Intrinsics.areEqual(this.LIZ, c19660511pI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19660511pI.LIZIZ) && this.LIZJ == c19660511pI.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19660511pI.LIZLLL) && Intrinsics.areEqual(this.LJ, c19660511pI.LJ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 3;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        Boolean bool = this.LIZLLL;
        return ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameTabProps(ID=");
        sb.append(this.LIZ);
        sb.append(", tabInfo=");
        sb.append(this.LIZIZ);
        sb.append(", tabStyle=");
        sb.append(this.LIZJ);
        sb.append(", hideNav=");
        sb.append(this.LIZLLL);
        sb.append(", currentTab=");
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

    public C19660511pI(String ID, String currentTab, int i, List tabInfo, Boolean bool) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        Intrinsics.checkNotNullParameter(currentTab, "currentTab");
        this.LIZ = ID;
        this.LIZIZ = tabInfo;
        this.LIZJ = i;
        this.LIZLLL = bool;
        this.LJ = currentTab;
    }
}
