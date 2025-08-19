package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.AtomicTaskPriority;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bS9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978180bS9 extends AbstractC978140bS5<C978290bSK> {
    public ElementGuideBubbleStruct LJIIJJI;
    public float LJIIL = AtomicTaskPriority.ElementGuideBubblePriority.getPriority();

    @Override // X.AbstractC978990bTS
    public final float LIZIZ() {
        return this.LJIIL;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978980bTR LIZ() {
        return new C978290bSK(this);
    }

    @Override // X.AbstractC978140bS5
    public final C978260bSH LJFF() {
        C978260bSH c978260bSH = new C978260bSH();
        c978260bSH.LJFF("bubble");
        c978260bSH.LJ("element_guide_bubble");
        c978260bSH.LJI(1);
        return c978260bSH;
    }

    @Override // X.AbstractC978990bTS
    public final void LJ(float f) {
        this.LJIIL = f;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978990bTS<?> LIZLLL(AtomicTaskStruct struct) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(struct, "struct");
        try {
            if (struct.getData() != null) {
                this.LJIIJJI = (ElementGuideBubbleStruct) C021T.LIZ(struct.getData(), ElementGuideBubbleStruct.class);
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.ta.ele6", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        return this;
    }
}
