package X;

import com.bytedance.android.livesdk.gift.biggift.viewModel.CurrentState;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0stv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648880stv {
    public final CurrentState LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final C1648910sty LIZLLL;
    public final IGiftBuffInfo LJ;
    public final DIYGiftCardInfo LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1648880stv)) {
            return false;
        }
        C1648880stv c1648880stv = (C1648880stv) obj;
        return this.LIZ == c1648880stv.LIZ && this.LIZIZ == c1648880stv.LIZIZ && this.LIZJ == c1648880stv.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1648880stv.LIZLLL) && Intrinsics.areEqual(this.LJ, c1648880stv.LJ) && Intrinsics.areEqual(this.LJFF, c1648880stv.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        C1648910sty c1648910sty = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c1648910sty == null ? 0 : c1648910sty.hashCode())) * 31;
        IGiftBuffInfo iGiftBuffInfo = this.LJ;
        int iHashCode3 = (iHashCode2 + (iGiftBuffInfo == null ? 0 : iGiftBuffInfo.hashCode())) * 31;
        DIYGiftCardInfo dIYGiftCardInfo = this.LJFF;
        return iHashCode3 + (dIYGiftCardInfo != null ? dIYGiftCardInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BigGiftSendInfo(state=");
        sb.append(this.LIZ);
        sb.append(", clickCount=");
        sb.append(this.LIZIZ);
        sb.append(", sendSuccessCount=");
        sb.append(this.LIZJ);
        sb.append(", subscribeGiftInfo=");
        sb.append(this.LIZLLL);
        sb.append(", buffInfo=");
        sb.append(this.LJ);
        sb.append(", diyInfo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1648880stv(CurrentState state, int i, int i2, C1648910sty c1648910sty, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = c1648910sty;
        this.LJ = iGiftBuffInfo;
        this.LJFF = dIYGiftCardInfo;
    }

    public static C1648880stv LIZ(C1648880stv c1648880stv, CurrentState currentState, int i, int i2, C1648910sty c1648910sty, int i3) {
        IGiftBuffInfo iGiftBuffInfo;
        C1648910sty c1648910sty2 = c1648910sty;
        int i4 = i2;
        int i5 = i;
        CurrentState state = currentState;
        if ((i3 & 1) != 0) {
            state = c1648880stv.LIZ;
        }
        if ((i3 & 2) != 0) {
            i5 = c1648880stv.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            i4 = c1648880stv.LIZJ;
        }
        if ((i3 & 8) != 0) {
            c1648910sty2 = c1648880stv.LIZLLL;
        }
        DIYGiftCardInfo dIYGiftCardInfo = null;
        if ((i3 & 16) != 0) {
            iGiftBuffInfo = c1648880stv.LJ;
        } else {
            iGiftBuffInfo = null;
        }
        if ((i3 & 32) != 0) {
            dIYGiftCardInfo = c1648880stv.LJFF;
        }
        Intrinsics.checkNotNullParameter(state, "state");
        return new C1648880stv(state, i5, i4, c1648910sty2, iGiftBuffInfo, dIYGiftCardInfo);
    }
}
