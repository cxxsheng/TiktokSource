package X;

import android.os.Handler;
import com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.069V, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C069V extends AbsLiveWidgetLoadTaskScheduler implements InterfaceC15833061s {
    public final C069X LJIL;
    public final InterfaceC1144304Sw<C1544805uV> LJJ;

    @Override // X.InterfaceC15833061s
    public final boolean LIZ() {
        return !this.LJI;
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onDestroy() {
        super.onDestroy();
        C1572105yu.LJ("onDestroy");
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onContinueShow() {
        if (this.LJIL.checkCanLoad() && (!this.LJII)) {
            super.onContinueShow();
            C1572105yu.LJ("onContinueShow");
            LIZLLL();
            this.LJIIL.run();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onP0WidgetLoaded() {
        if (this.LJIL.checkCanLoad() && (!this.LJII)) {
            this.LJFF = true;
            LIZLLL();
        }
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onPartShow() {
        if (this.LJIL.checkCanLoad() && (!this.LJII)) {
            super.onPartShow();
            C1572105yu.LJ("onPartShow and direct loadP0Task");
            this.LJIIJ.run();
        }
    }

    @Override // X.InterfaceC15833061s
    public final void LIZIZ() {
        if (this.LJ) {
            ((Handler) this.LIZJ.getValue()).post(this.LJIILJJIL);
            ((Handler) this.LIZJ.getValue()).post(this.LJIILLIIL);
            ((Handler) this.LIZJ.getValue()).post(this.LJIJ);
        }
    }

    public final void LIZLLL() {
        if (this.LJIL.checkCanLoad() && (!this.LJII) && this.LJ && this.LJFF && !this.LIZLLL) {
            this.LJIL.updateP0Widget(this.LJJ.get().LIZ);
            C1572105yu.LJ("update p0 widget");
        }
    }

    @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
    public final void onDirectCompleteShow() {
        if (this.LJIL.checkCanLoad() && (!this.LJII)) {
            super.onDirectCompleteShow();
            C1572105yu.LJ("onDirectCompleteShow");
            this.LJIIJ.run();
            this.LJIIL.run();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C069V(InterfaceC1144304Sw interactionRoomSupplier, C069X widgetLoadStep) {
        super(widgetLoadStep, interactionRoomSupplier);
        Intrinsics.checkNotNullParameter(widgetLoadStep, "widgetLoadStep");
        Intrinsics.checkNotNullParameter(interactionRoomSupplier, "interactionRoomSupplier");
        this.LJIL = widgetLoadStep;
        this.LJJ = interactionRoomSupplier;
    }
}
