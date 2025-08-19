package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.HalfDismissAnimType;
import com.bytedance.locallife.aweme.groupon.struct.CloseAnimationConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c4D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001780c4D {
    public final InterfaceC1001910c4Q LIZ;
    public final HalfDismissAnimType LIZIZ;
    public final CloseAnimationConfig LIZJ;
    public int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1001780c4D)) {
            return false;
        }
        C1001780c4D c1001780c4D = (C1001780c4D) obj;
        return Intrinsics.areEqual(this.LIZ, c1001780c4D.LIZ) && this.LIZIZ == c1001780c4D.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1001780c4D.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        CloseAnimationConfig closeAnimationConfig = this.LIZJ;
        return iHashCode + (closeAnimationConfig == null ? 0 : closeAnimationConfig.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyHalfDismissConfig(dismissAnimHalf=");
        sb.append(this.LIZ);
        sb.append(", animType=");
        sb.append(this.LIZIZ);
        sb.append(", animConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1001780c4D(InterfaceC1001910c4Q dismissAnimHalf, HalfDismissAnimType animType, CloseAnimationConfig closeAnimationConfig) {
        Intrinsics.checkNotNullParameter(dismissAnimHalf, "dismissAnimHalf");
        Intrinsics.checkNotNullParameter(animType, "animType");
        this.LIZ = dismissAnimHalf;
        this.LIZIZ = animType;
        this.LIZJ = closeAnimationConfig;
        this.LIZLLL = R.anim.__res_0x7f01024b;
    }
}
