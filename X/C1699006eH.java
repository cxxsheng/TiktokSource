package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayPortraitBottomToolbarPresenter;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06eH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1699006eH extends AbstractC1699306eK {
    public C06YM b;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d410e;
    }

    @Override // X.AbstractC1699306eK, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1699306eK
    public ReplayABSToolBarPresenter Ig() {
        View view = this.contentView;
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return new ReplayPortraitBottomToolbarPresenter(view, (FragmentActivity) context, this, this.dataCenter);
    }

    @Override // X.AbstractC1699306eK, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C06NI.class);
        ViewGroup containerView = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        abstractC1711206gFLIZ.getClass();
        C06YM c06ymProvideVSPlayerViewControlService = null;
        if (abstractC1711206gFLIZ.LJIIL()) {
            C06YQ c06yq = new C06YQ(0.0f, containerView, null, PlayerViewControl.KEY.PortraitBottomToolBar, PlayerViewControl.Style.HIDE, PlayerViewControl.Type.ALPHA, false, false, false);
            InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
            if (interfaceC1669606YxLJ != null) {
                c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.dataCenter);
            }
            this.b = c06ymProvideVSPlayerViewControlService;
            if (c06ymProvideVSPlayerViewControlService != null) {
                c06ymProvideVSPlayerViewControlService.LIZIZ(c06yq);
            }
        }
    }
}
