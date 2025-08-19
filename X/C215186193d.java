package X;

import android.animation.Animator;
import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationStateContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.193d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C215186193d extends C193Z {
    public Animator LIZJ;

    @Override // X.C193Z
    public void LIZLLL(C215196193n trackTimeInfo) {
        Intrinsics.checkNotNullParameter(trackTimeInfo, "trackTimeInfo");
    }

    @Override // X.C193Z
    public void LJ() {
    }

    @Override // X.C193Z
    public void LJFF() {
        super.LJFF();
        Animator animator = this.LIZJ;
        if (animator != null) {
            animator.cancel();
        }
        this.LIZJ = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C215186193d(AdIndicationStateContext stateContext) {
        super(stateContext);
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
    }
}
