package X;

import android.animation.Animator;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03r9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1014403r9 {
    public final String LIZ;
    public final Boolean LIZIZ;
    public final C1014603rB LIZJ;
    public final C1014603rB LIZLLL;
    public final C1014803rD LJ;
    public final Animator.AnimatorListener LJFF;
    public final Animator.AnimatorListener LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1014403r9)) {
            return false;
        }
        C1014403r9 c1014403r9 = (C1014403r9) obj;
        return Intrinsics.areEqual(this.LIZ, c1014403r9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1014403r9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1014403r9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1014403r9.LIZLLL) && Intrinsics.areEqual(this.LJ, c1014403r9.LJ) && Intrinsics.areEqual(this.LJFF, c1014403r9.LJFF) && Intrinsics.areEqual(this.LJI, c1014403r9.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        C1014603rB c1014603rB = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1014603rB == null ? 0 : c1014603rB.hashCode())) * 31;
        C1014603rB c1014603rB2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1014603rB2 == null ? 0 : c1014603rB2.hashCode())) * 31;
        C1014803rD c1014803rD = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1014803rD == null ? 0 : c1014803rD.hashCode())) * 31;
        Animator.AnimatorListener animatorListener = this.LJFF;
        int iHashCode6 = (iHashCode5 + (animatorListener == null ? 0 : animatorListener.hashCode())) * 31;
        Animator.AnimatorListener animatorListener2 = this.LJI;
        return iHashCode6 + (animatorListener2 != null ? animatorListener2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HideTitleBarTask(tag=");
        sb.append(this.LIZ);
        sb.append(", supportResume=");
        sb.append(this.LIZIZ);
        sb.append(", topTabParams=");
        sb.append(this.LIZJ);
        sb.append(", bottomTabParams=");
        sb.append(this.LIZLLL);
        sb.append(", bottomSpaceParams=");
        sb.append(this.LJ);
        sb.append(", hideListener=");
        sb.append(this.LJFF);
        sb.append(", showListener=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1014403r9(String tag, Boolean bool, C1014603rB c1014603rB, C1014603rB c1014603rB2, C1014803rD c1014803rD, Animator.AnimatorListener animatorListener, Animator.AnimatorListener animatorListener2) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
        this.LIZIZ = bool;
        this.LIZJ = c1014603rB;
        this.LIZLLL = c1014603rB2;
        this.LJ = c1014803rD;
        this.LJFF = animatorListener;
        this.LJI = animatorListener2;
    }
}
