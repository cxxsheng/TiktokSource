package X;

import androidx.core.view.ViewCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401520mSx {
    public final Aweme LIZ;
    public final C1401530mSy LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final ITipParams LJFF;

    public C1401520mSx() {
        this(null, null, 0, 0, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1401520mSx)) {
            return false;
        }
        C1401520mSx c1401520mSx = (C1401520mSx) obj;
        return Intrinsics.areEqual(this.LIZ, c1401520mSx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1401520mSx.LIZIZ) && this.LIZJ == c1401520mSx.LIZJ && this.LIZLLL == c1401520mSx.LIZLLL && this.LJ == c1401520mSx.LJ && Intrinsics.areEqual(this.LJFF, c1401520mSx.LJFF);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        C1401530mSy c1401530mSy = this.LIZIZ;
        int iHashCode2 = (((((((iHashCode + (c1401530mSy == null ? 0 : c1401530mSy.hashCode())) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ) * 31;
        ITipParams iTipParams = this.LJFF;
        return iHashCode2 + (iTipParams != null ? iTipParams.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareCloseFriendPanelParams(aweme=");
        sb.append(this.LIZ);
        sb.append(", shareParams=");
        sb.append(this.LIZIZ);
        sb.append(", bgColor=");
        sb.append(this.LIZJ);
        sb.append(", onlyShowInviteChannel=");
        sb.append(this.LIZLLL);
        sb.append(", snackBarBottomMargin=");
        sb.append(this.LJ);
        sb.append(", tipsParams=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1401520mSx(Aweme aweme, C1401530mSy c1401530mSy, int i, int i2, int i3) {
        aweme = (i3 & 1) != 0 ? null : aweme;
        c1401530mSy = (i3 & 2) != 0 ? null : c1401530mSy;
        i = (i3 & 4) != 0 ? ViewCompat.MEASURED_STATE_MASK : i;
        i2 = (i3 & 16) != 0 ? 0 : i2;
        C1838710xq6 c1838710xq6 = (i3 & 32) != 0 ? new C1838710xq6(0) : null;
        this.LIZ = aweme;
        this.LIZIZ = c1401530mSy;
        this.LIZJ = i;
        this.LIZLLL = false;
        this.LJ = i2;
        this.LJFF = c1838710xq6;
    }
}
