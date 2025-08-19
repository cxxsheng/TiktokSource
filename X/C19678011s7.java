package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11s7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19678011s7 implements DetailPageViewItemProps {
    public final String LIZ;
    public final int LIZIZ;
    public final C19619511ig LIZJ;
    public final C19626811jr LIZLLL;
    public final C19664311pu LJ;
    public final C19678111s8 LJFF;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19678011s7)) {
            return false;
        }
        C19678011s7 c19678011s7 = (C19678011s7) obj;
        return Intrinsics.areEqual(this.LIZ, c19678011s7.LIZ) && this.LIZIZ == c19678011s7.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19678011s7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19678011s7.LIZLLL) && Intrinsics.areEqual(this.LJ, c19678011s7.LJ) && Intrinsics.areEqual(this.LJFF, c19678011s7.LJFF);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 24;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        C19619511ig c19619511ig = this.LIZJ;
        int iHashCode2 = (iHashCode + (c19619511ig == null ? 0 : c19619511ig.hashCode())) * 31;
        C19626811jr c19626811jr = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (c19626811jr == null ? 0 : c19626811jr.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        C19678111s8 c19678111s8 = this.LJFF;
        return iHashCode3 + (c19678111s8 != null ? c19678111s8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleBarInfoProps(ID=");
        sb.append(this.LIZ);
        sb.append(", style=");
        sb.append(this.LIZIZ);
        sb.append(", commonParams=");
        sb.append(this.LIZJ);
        sb.append(", gameCommonData=");
        sb.append(this.LIZLLL);
        sb.append(", outerRVScrollData=");
        sb.append(this.LJ);
        sb.append(", gameStatus=");
        sb.append(this.LJFF);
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

    public static C19678011s7 LIZJ(C19678011s7 c19678011s7, int i, C19664311pu c19664311pu, int i2) {
        String ID;
        C19619511ig c19619511ig;
        C19626811jr c19626811jr;
        C19664311pu outerRVScrollData = c19664311pu;
        int i3 = i;
        C19678111s8 c19678111s8 = null;
        if ((i2 & 1) != 0) {
            ID = c19678011s7.LIZ;
        } else {
            ID = null;
        }
        if ((i2 & 2) != 0) {
            i3 = c19678011s7.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            c19619511ig = c19678011s7.LIZJ;
        } else {
            c19619511ig = null;
        }
        if ((i2 & 8) != 0) {
            c19626811jr = c19678011s7.LIZLLL;
        } else {
            c19626811jr = null;
        }
        if ((i2 & 16) != 0) {
            outerRVScrollData = c19678011s7.LJ;
        }
        if ((i2 & 32) != 0) {
            c19678111s8 = c19678011s7.LJFF;
        }
        c19678011s7.getClass();
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(outerRVScrollData, "outerRVScrollData");
        return new C19678011s7(ID, i3, c19619511ig, c19626811jr, outerRVScrollData, c19678111s8);
    }

    public C19678011s7(String ID, int i, C19619511ig c19619511ig, C19626811jr c19626811jr, C19664311pu outerRVScrollData, C19678111s8 c19678111s8) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(outerRVScrollData, "outerRVScrollData");
        this.LIZ = ID;
        this.LIZIZ = i;
        this.LIZJ = c19619511ig;
        this.LIZLLL = c19626811jr;
        this.LJ = outerRVScrollData;
        this.LJFF = c19678111s8;
    }
}
