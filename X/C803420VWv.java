package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.ui.AccountOtherLoginSectionItemStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803420VWv implements C0V3H {
    public final AccountOtherLoginSectionItemStyle LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final int LJFF;

    public C803420VWv() {
        this(null, false, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C803420VWv)) {
            return false;
        }
        C803420VWv c803420VWv = (C803420VWv) obj;
        return this.LIZ == c803420VWv.LIZ && this.LIZIZ == c803420VWv.LIZIZ && this.LIZJ == c803420VWv.LIZJ && Intrinsics.areEqual(this.LIZLLL, c803420VWv.LIZLLL) && Intrinsics.areEqual(this.LJ, c803420VWv.LJ) && this.LJFF == c803420VWv.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Integer num = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountOtherLoginSectionItemUIState(style=");
        sb.append(this.LIZ);
        sb.append(", iconVisible=");
        sb.append(this.LIZIZ);
        sb.append(", textVisible=");
        sb.append(this.LIZJ);
        sb.append(", iconSize=");
        sb.append(this.LIZLLL);
        sb.append(", iconContainerSize=");
        sb.append(this.LJ);
        sb.append(", borderBackground=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C803420VWv(AccountOtherLoginSectionItemStyle accountOtherLoginSectionItemStyle, boolean z, int i) {
        boolean z2;
        int i2;
        boolean z3 = z;
        AccountOtherLoginSectionItemStyle accountOtherLoginSectionItemStyle2 = (i & 1) != 0 ? AccountOtherLoginSectionItemStyle.VERTICAL_STYLE : accountOtherLoginSectionItemStyle;
        z3 = (i & 2) != 0 ? false : z3;
        if ((i & 4) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 32) != 0) {
            i2 = R.drawable.__res_0x7f080749;
        } else {
            i2 = 0;
        }
        this(accountOtherLoginSectionItemStyle2, z3, z2, null, null, i2);
    }

    public C803420VWv(AccountOtherLoginSectionItemStyle style, boolean z, boolean z2, Integer num, Integer num2, int i) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZ = style;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = i;
    }
}
