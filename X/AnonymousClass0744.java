package X;

import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.vscore_impl.behavior.MultiCameraLinkedRoomBehavior;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0744, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0744 implements AnonymousClass0743 {
    public final /* synthetic */ MultiCameraLinkedRoomBehavior LIZ;

    public final void LIZIZ() {
        this.LIZ.f6918m = true;
    }

    public AnonymousClass0744(MultiCameraLinkedRoomBehavior multiCameraLinkedRoomBehavior) {
        this.LIZ = multiCameraLinkedRoomBehavior;
    }

    @Override // X.AnonymousClass0743
    public final void LIZ(Disposable disposable) {
        RxUtilKt.LIZIZ(disposable, this.LIZ.l);
    }
}
