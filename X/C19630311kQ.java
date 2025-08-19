package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11kQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19630311kQ extends C19624211jR {
    public final String LJII;
    public final C19619111ic LJIIIIZZ;
    public final C19630611kT LJIIIZ;
    public final C19626811jr LJIIJ;
    public final Float LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19630311kQ)) {
            return false;
        }
        C19630311kQ c19630311kQ = (C19630311kQ) obj;
        return Intrinsics.areEqual(this.LJII, c19630311kQ.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19630311kQ.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19630311kQ.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19630311kQ.LJIIJ) && Intrinsics.areEqual((Object) this.LJIIJJI, (Object) c19630311kQ.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = this.LJII.hashCode() * 31;
        C19619111ic c19619111ic = this.LJIIIIZZ;
        int iHashCode2 = (iHashCode + (c19619111ic == null ? 0 : c19619111ic.hashCode())) * 31;
        C19630611kT c19630611kT = this.LJIIIZ;
        int iHashCode3 = (iHashCode2 + (c19630611kT == null ? 0 : c19630611kT.hashCode())) * 31;
        C19626811jr c19626811jr = this.LJIIJ;
        int iHashCode4 = (iHashCode3 + (c19626811jr == null ? 0 : c19626811jr.hashCode())) * 31;
        Float f = this.LJIIJJI;
        return iHashCode4 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDownloadButtonItemProps(buttonID=");
        sb.append(this.LJII);
        sb.append(", buttonData=");
        sb.append(this.LJIIIIZZ);
        sb.append(", buttonStyle=");
        sb.append(this.LJIIIZ);
        sb.append(", buttonCommonData=");
        sb.append(this.LJIIJ);
        sb.append(", slideOffset=");
        sb.append(this.LJIIJJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19630311kQ(String buttonID, C19619111ic c19619111ic, C19630611kT c19630611kT, C19626811jr c19626811jr, Float f) {
        super(buttonID, 9, c19619111ic, c19630611kT, c19626811jr, f);
        Intrinsics.checkNotNullParameter(buttonID, "buttonID");
        this.LJII = buttonID;
        this.LJIIIIZZ = c19619111ic;
        this.LJIIIZ = c19630611kT;
        this.LJIIJ = c19626811jr;
        this.LJIIJJI = f;
    }
}
