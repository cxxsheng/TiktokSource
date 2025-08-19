package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.NewBottomDetailDownloadViewStyle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11jV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19624611jV implements DetailPageViewItemProps {
    public final String LIZ;
    public final C19619111ic LIZIZ;
    public final NewBottomDetailDownloadViewStyle LIZJ;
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
        if (!(obj instanceof C19624611jV)) {
            return false;
        }
        C19624611jV c19624611jV = (C19624611jV) obj;
        return Intrinsics.areEqual(this.LIZ, c19624611jV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19624611jV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19624611jV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19624611jV.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c19624611jV.LJ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 49;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C19619111ic c19619111ic = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c19619111ic == null ? 0 : c19619111ic.hashCode())) * 31;
        NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (newBottomDetailDownloadViewStyle == null ? 0 : newBottomDetailDownloadViewStyle.hashCode())) * 31;
        C19626811jr c19626811jr = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c19626811jr == null ? 0 : c19626811jr.hashCode())) * 31;
        Float f = this.LJ;
        return iHashCode4 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewDownloadProps(ID=");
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

    public C19624611jV(String ID, C19619111ic c19619111ic, NewBottomDetailDownloadViewStyle newBottomDetailDownloadViewStyle, C19626811jr c19626811jr) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = c19619111ic;
        this.LIZJ = newBottomDetailDownloadViewStyle;
        this.LIZLLL = c19626811jr;
        this.LJ = null;
    }
}
