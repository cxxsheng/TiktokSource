package X;

import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ROb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699220ROb extends C0RQ0 implements InterfaceC699700RPx {
    public final C1HRV LIZLLL;

    @Override // X.InterfaceC699700RPx
    public final C1HRV LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC699700RPx
    public final void LLILII(Function1<? super float[], Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZIZ.LLILII(action);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C699220ROb(IEffectController effectController, ICameraController cameraController) {
        super(effectController, cameraController);
        Intrinsics.checkNotNullParameter(effectController, "effectController");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        this.LIZLLL = C1HRV.LIZIZ;
    }
}
