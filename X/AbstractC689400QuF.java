package X;

import X.AbstractC420980GVx;
import X.InterfaceC383470Ety;
import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.performance.ScheduleType;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.sub.record.RecordUIFrameLogComponents;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QuF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC689400QuF<A extends InterfaceC383470Ety, S extends AbstractC420980GVx> extends LogicComponent<A> implements InterfaceC680210QfQ {
    public final AbstractC2274651Dts a;
    public final int b;

    public abstract void t0();

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        super.onCreate();
        final ScheduleType scheduleType = ((RecordUIFrameLogComponents) this).l;
        if (scheduleType.compareTo(C690140QvR.LIZIZ) <= 0) {
            s0();
            t0();
        } else {
            C690140QvR.LIZ.add(new InterfaceC690160QvT() { // from class: X.0QuG
                @Override // X.InterfaceC690160QvT
                public final void LIZ(ScheduleType state) throws Resources.NotFoundException {
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (scheduleType == state) {
                        this.s0();
                        this.t0();
                    }
                }
            });
        }
    }

    public final void s0() throws Resources.NotFoundException {
        RecordUIFrameLogComponents recordUIFrameLogComponents = (RecordUIFrameLogComponents) this;
        recordUIFrameLogComponents.j.getValue().getClass();
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addScene:");
        sb.append("RecordUIFrameScene");
        C1G59.LJIILJJIL(c1339120kqJ, "AbstractRecordLogicComponent", StringBuilderCache.release(sb));
        if (!this.a.isAdded((Scene) recordUIFrameLogComponents.j.getValue())) {
            this.a.add(this.b, (Scene) recordUIFrameLogComponents.j.getValue(), "RecordUIFrameScene");
        } else {
            this.a.show((Scene) recordUIFrameLogComponents.j.getValue());
        }
    }

    public AbstractC689400QuF(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = parentScene;
        this.b = R.id.vo4;
    }
}
