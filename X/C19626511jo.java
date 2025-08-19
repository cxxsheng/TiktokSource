package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19626511jo implements DetailPageViewItemProps {
    public final String LIZ;
    public final C19626811jr LIZIZ;
    public final C19626611jp LIZJ;
    public final int LIZLLL;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19626511jo)) {
            return false;
        }
        C19626511jo c19626511jo = (C19626511jo) obj;
        return Intrinsics.areEqual(this.LIZ, c19626511jo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19626511jo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19626511jo.LIZJ) && this.LIZLLL == c19626511jo.LIZLLL;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 12;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C19626811jr c19626811jr = this.LIZIZ;
        return ((((iHashCode + (c19626811jr == null ? 0 : c19626811jr.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailSecurityInfoProps(ID=");
        sb.append(this.LIZ);
        sb.append(", commonParams=");
        sb.append(this.LIZIZ);
        sb.append(", securityData=");
        sb.append(this.LIZJ);
        sb.append(", promoteScene=");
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

    public C19626511jo(String ID, C19626811jr c19626811jr, C19626611jp securityData) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(securityData, "securityData");
        this.LIZ = ID;
        this.LIZIZ = c19626811jr;
        this.LIZJ = securityData;
        this.LIZLLL = 0;
    }
}
