package X;

import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.CardStatus;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0szF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1652180szF {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final IGiftBuffInfo LJFF;
    public final DIYGiftCardInfo LJI;
    public final int LJII;

    public C1652180szF() {
        this(0, null, 0, null, false, null, null, 0, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1652180szF)) {
            return false;
        }
        C1652180szF c1652180szF = (C1652180szF) obj;
        return this.LIZ == c1652180szF.LIZ && Intrinsics.areEqual(this.LIZIZ, c1652180szF.LIZIZ) && this.LIZJ == c1652180szF.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1652180szF.LIZLLL) && this.LJ == c1652180szF.LJ && Intrinsics.areEqual(this.LJFF, c1652180szF.LJFF) && Intrinsics.areEqual(this.LJI, c1652180szF.LJI) && this.LJII == c1652180szF.LJII;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        IGiftBuffInfo iGiftBuffInfo = this.LJFF;
        int iHashCode2 = (iHashCode + (iGiftBuffInfo == null ? 0 : iGiftBuffInfo.hashCode())) * 31;
        DIYGiftCardInfo dIYGiftCardInfo = this.LJI;
        return ((iHashCode2 + (dIYGiftCardInfo != null ? dIYGiftCardInfo.hashCode() : 0)) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardInfo(locked=");
        sb.append(this.LIZ);
        sb.append(", cell_text=");
        sb.append(this.LIZIZ);
        sb.append(", diamondCount=");
        sb.append(this.LIZJ);
        sb.append(", sendButtonText=");
        sb.append(this.LIZLLL);
        sb.append(", useCustomSendButtonColor=");
        sb.append(this.LJ);
        sb.append(", buffInfo=");
        sb.append(this.LJFF);
        sb.append(", diyInfo=");
        sb.append(this.LJI);
        sb.append(", selectedStyle=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1652180szF(int i, String str, int i2, String sendButtonText, boolean z, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo, int i3, int i4) {
        i = (i4 & 1) != 0 ? CardStatus.INSTANCE.getUNLOCK() : i;
        str = (i4 & 2) != 0 ? "" : str;
        i2 = (i4 & 4) != 0 ? 0 : i2;
        sendButtonText = (i4 & 8) != 0 ? "" : sendButtonText;
        z = (i4 & 16) != 0 ? false : z;
        iGiftBuffInfo = (i4 & 32) != 0 ? null : iGiftBuffInfo;
        dIYGiftCardInfo = (i4 & 64) != 0 ? null : dIYGiftCardInfo;
        i3 = (i4 & 128) != 0 ? 0 : i3;
        Intrinsics.checkNotNullParameter(sendButtonText, "sendButtonText");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = i2;
        this.LIZLLL = sendButtonText;
        this.LJ = z;
        this.LJFF = iGiftBuffInfo;
        this.LJI = dIYGiftCardInfo;
        this.LJII = i3;
    }
}
