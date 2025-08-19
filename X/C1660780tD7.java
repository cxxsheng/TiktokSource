package X;

import com.bytedance.android.horizon.HorizonView;
import com.bytedance.android.horizon.base.model.HorizonModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tD7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660780tD7 extends C1660770tD6 implements InterfaceC1660290tCK, InterfaceC1661310tDy {
    @Override // X.InterfaceC1661310tDy
    public final InterfaceC1661350tE2 LJIIJJI() {
        return null;
    }

    @Override // X.InterfaceC1661310tDy
    public final void LJIIZILJ(InterfaceC1660920tDL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC1661310tDy
    public final InterfaceC1660870tDG LJIJ() {
        return null;
    }

    @Override // X.InterfaceC1661310tDy
    public final void LJIJJ(InterfaceC1660900tDJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC1661290tDw
    public final void LJIL(InterfaceC1661360tE3 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
    }

    @Override // X.InterfaceC1661310tDy
    public final void LJJ(InterfaceC1660910tDK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void addIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final boolean enableAutoPlay() {
        return false;
    }

    @Override // X.InterfaceC1661290tDw
    public final float getSpeed() {
        return 1.0f;
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void initialLoop() {
    }

    @Override // X.InterfaceC1661290tDw
    public final boolean isPaused() {
        return false;
    }

    @Override // X.InterfaceC1661290tDw
    public final boolean isPlaying() {
        return false;
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void onDragByUser() {
    }

    @Override // X.InterfaceC1661310tDy
    public final void onUnBind() {
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void pauseLoop() {
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void removeIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void reset(int i, long j) {
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void restartLoop() {
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void resumeLoop() {
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void seek(float f, boolean z) {
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void setEnableAutoPlay(boolean z) {
    }

    @Override // X.InterfaceC1661290tDw
    public final void setMute(boolean z) {
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void setSingleLoop(boolean z) {
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void startLoop(boolean z) {
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void startSingleLoop() {
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void stopLoop() {
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void updateSpeed(float f) {
    }

    @Override // X.InterfaceC1661290tDw
    public final C1660930tDM pause() {
        return C1660930tDM.LIZLLL;
    }

    @Override // X.InterfaceC1661290tDw
    public final C1660930tDM resume() {
        return C1660930tDM.LIZLLL;
    }

    @Override // X.InterfaceC1661290tDw
    public final C1660930tDM start() {
        return C1660930tDM.LIZLLL;
    }

    @Override // X.InterfaceC1661290tDw
    public final C1660930tDM stop() {
        return C1660930tDM.LIZLLL;
    }

    @Override // X.InterfaceC1661290tDw
    public final C1660930tDM auto() {
        return C1661320tDz.LIZ(this);
    }

    @Override // X.InterfaceC1661290tDw
    public final C1660930tDM setSpeed(float f) {
        return C1660930tDM.LIZLLL;
    }

    @Override // X.InterfaceC1661310tDy
    public final void LJIIIZ(HorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.InterfaceC1661290tDw
    public final void setData(HorizonModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public C1660780tD7(HorizonView horizonView) {
        Intrinsics.checkNotNullParameter(horizonView, "horizonView");
    }
}
