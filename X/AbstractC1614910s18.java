package X;

import X.AbstractC1614720s0p;
import X.C1627510sLS;
import X.InterfaceC1615110s1S;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.ActivityTopBannerViewIntent;
import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s18, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1614910s18<STATE extends AbstractC1614720s0p, INTENT, M extends InterfaceC1615110s1S<INTENT, STATE>, DATA extends C1627510sLS> extends LiveRecyclableWidget implements Observer {
    public TopRightBannerPresenter a;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        TopRightBannerPresenter topRightBannerPresenter = this.a;
        if (topRightBannerPresenter != null) {
            topRightBannerPresenter.LJI();
        }
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: Ig, reason: merged with bridge method [inline-methods] */
    public void onChanged(STATE state) {
        ((C1614890s16) this).Ch(state);
    }

    public final void Jg(ActivityTopBannerViewIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        TopRightBannerPresenter topRightBannerPresenter = this.a;
        if (topRightBannerPresenter != null) {
            topRightBannerPresenter.LIZJ(intent);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        TopRightBannerPresenter topRightBannerPresenter = ((C1614890s16) this).h;
        this.a = topRightBannerPresenter;
        if (topRightBannerPresenter != null) {
            LiveData liveViewState = (LiveData) topRightBannerPresenter.LJIIL.getValue();
            Intrinsics.checkNotNullParameter(liveViewState, "liveViewState");
            liveViewState.observe(this, this);
            TopRightBannerPresenter topRightBannerPresenter2 = this.a;
            if (topRightBannerPresenter2 != null) {
                topRightBannerPresenter2.LIZIZ(new C1615010s1I(this));
            }
            topRightBannerPresenter.LJ();
        }
    }
}
