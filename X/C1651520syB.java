package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview.GiftMVIGroupTopView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0syB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651520syB implements InterfaceC21101517b8, C07VH {
    @Override // X.InterfaceC21101517b8
    public final int LIZ() {
        return R.id.j_1_res_0x7f0a459e;
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21101517b8
    public final GiftTopViewState.Mode LIZIZ() {
        return GiftTopViewState.Mode.Group;
    }

    @Override // X.InterfaceC21101517b8
    public final BaseGiftMVIViewChildNode<GiftTopViewState, ?, ?> LIZJ(Context context, ViewGroup containerView, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new GiftMVIGroupTopView(context, containerView, dataCenter);
    }
}
