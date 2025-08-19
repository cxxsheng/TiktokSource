package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.AtomicTaskPriority;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyUnderTakeBubbleStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bSA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978190bSA extends AbstractC978140bS5<C978210bSC> {
    public C999050bzo LJIIJJI;
    public float LJIIL = AtomicTaskPriority.TopTabBubblePriority.getPriority();

    @Override // X.AbstractC978990bTS
    public final float LIZIZ() {
        return this.LJIIL;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978980bTR LIZ() {
        return new AbstractC977890bRg(this) { // from class: X.0bSC
            public final C999050bzo LIZLLL;

            @Override // X.InterfaceC979120bTf
            public final String getId() {
                return AtomicTaskProvider.grouponTopBubbleTask.getTaskId();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "builder");
                this.LIZLLL = this.LJIIJJI;
            }

            @Override // X.AbstractC978980bTR, X.InterfaceC979120bTf
            public final void LJIIJ(C979040bTX context) {
                Intrinsics.checkNotNullParameter(context, "context");
                C999050bzo c999050bzo = this.LIZLLL;
                if (c999050bzo != null) {
                    c999050bzo.LIZ();
                }
            }
        };
    }

    @Override // X.AbstractC978140bS5
    public final C978260bSH LJFF() {
        C978260bSH c978260bSH = new C978260bSH();
        c978260bSH.LJFF("bubble");
        c978260bSH.LJ("top_bubble");
        c978260bSH.LJI(2);
        return c978260bSH;
    }

    @Override // X.AbstractC978990bTS
    public final void LJ(float f) {
        this.LJIIL = f;
    }

    @Override // X.AbstractC978990bTS
    public final AbstractC978990bTS<?> LIZLLL(AtomicTaskStruct struct) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        try {
            Unit unit = null;
            C999050bzo c999050bzo = null;
            if (struct.getData() != null) {
                NearbyUnderTakeBubbleStruct nearbyUnderTakeBubbleStruct = (NearbyUnderTakeBubbleStruct) C021T.LIZ(struct.getData(), NearbyUnderTakeBubbleStruct.class);
                if (nearbyUnderTakeBubbleStruct != null) {
                    c999050bzo = new C999050bzo(nearbyUnderTakeBubbleStruct);
                }
                this.LJIIJJI = c999050bzo;
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
            return this;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.un.ha.ta.gro22", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return this;
        }
    }
}
