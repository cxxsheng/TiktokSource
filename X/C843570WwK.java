package X;

import androidx.lifecycle.ViewModelLazy;
import com.bytedance.ies.ugc.aweme.classroom.course.video.resolution.ResolutionChangeViewModel;
import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.TipType;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0WwK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843570WwK extends AbstractC843550WwI {
    public final ViewModelLazy LJ;

    @Override // X.AbstractC843550WwI
    public final void LIZLLL(boolean z) {
        if (!z) {
            LIZIZ().kl1(TipType.CHANGE_RESOLUTION, TipType.GUIDE_USER_SWITCH_RESOLUTION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C843570WwK(QContext qContext) {
        super(qContext);
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        this.LJ = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ResolutionChangeViewModel.class), new ALambdaS851S0100000_20(this, NitaOptAB.OPEN_ALL), AFLambdaS318S0000000_20.get$arr$(63), 0);
    }
}
