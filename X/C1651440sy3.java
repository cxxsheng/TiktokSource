package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIOperationCarouselView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sy3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651440sy3 implements InterfaceC21101517b8, C07VH {
    @Override // X.InterfaceC21101517b8
    public final int LIZ() {
        return R.id.jy9;
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21101517b8
    public final GiftTopViewState.Mode LIZIZ() {
        return GiftTopViewState.Mode.Carousel;
    }

    @Override // X.InterfaceC21101517b8
    public final BaseGiftMVIViewChildNode<GiftTopViewState, ?, ?> LIZJ(Context context, ViewGroup containerView, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new GiftMVIOperationCarouselView(context, containerView);
    }
}
