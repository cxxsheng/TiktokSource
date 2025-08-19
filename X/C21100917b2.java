package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftOnlineReceiverMVIView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftReceiverViewState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17b2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21100917b2 implements C07VH, InterfaceC21101017b3 {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21101017b3
    public final GiftReceiverViewState.Mode LIZIZ() {
        return GiftReceiverViewState.Mode.Receiver;
    }

    @Override // X.InterfaceC21101017b3
    public final GiftOnlineReceiverMVIView LIZ(Context context, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        return new GiftOnlineReceiverMVIView(context, containerView);
    }
}
