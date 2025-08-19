package X;

import com.ss.android.ugc.pendant_base.new_pendant_frame.pipline.allowance.ShoppingAllowanceAnimationPipeline;
import com.ss.android.ugc.pendant_base.new_pendant_frame.pipline.allowance.ShoppingAllowanceAwardPipeline;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fMT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1128420fMT {
    public final InterfaceC1128430fMU LIZ;
    public InterfaceC1128470fMY LIZIZ;
    public final InterfaceC1129440fO7 LIZJ;
    public final InterfaceC1129480fOB LIZLLL;
    public final InterfaceC1128650fMq LJ;

    public C1128420fMT(C1127600fL9 pendantConfig, C1128440fMV viewCreator, C1103170ehk timerPipeline, ShoppingAllowanceAwardPipeline awardPipeline, ShoppingAllowanceAnimationPipeline animationPipeline) {
        Intrinsics.checkNotNullParameter(pendantConfig, "pendantConfig");
        Intrinsics.checkNotNullParameter(viewCreator, "viewCreator");
        Intrinsics.checkNotNullParameter(timerPipeline, "timerPipeline");
        Intrinsics.checkNotNullParameter(awardPipeline, "awardPipeline");
        Intrinsics.checkNotNullParameter(animationPipeline, "animationPipeline");
        this.LIZ = pendantConfig;
        this.LIZIZ = viewCreator;
        this.LIZJ = timerPipeline;
        this.LIZLLL = awardPipeline;
        this.LJ = animationPipeline;
    }
}
