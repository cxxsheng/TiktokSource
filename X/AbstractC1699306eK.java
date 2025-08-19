package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.presenter.ReplayABSToolBarPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06eK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1699306eK extends LiveRecyclableWidget implements InterfaceC1707306fc {
    public ReplayABSToolBarPresenter a;

    public abstract ReplayABSToolBarPresenter Ig();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        Jg().LJIIIZ();
    }

    public final ReplayABSToolBarPresenter Jg() {
        ReplayABSToolBarPresenter replayABSToolBarPresenter = this.a;
        if (replayABSToolBarPresenter != null) {
            return replayABSToolBarPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onClear() {
        super.onClear();
        Jg().LJI();
    }

    @Override // X.InterfaceC1707306fc
    public final void onRefresh(Object model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Jg().LJIIIIZZ(model);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        ReplayABSToolBarPresenter replayABSToolBarPresenterIg = Ig();
        Intrinsics.checkNotNullParameter(replayABSToolBarPresenterIg, "<set-?>");
        this.a = replayABSToolBarPresenterIg;
        Jg().LJII(objArr);
    }
}
