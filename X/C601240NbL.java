package X;

import Y.AObjectS152S0100000_14;
import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.host.IECVideoHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.shopping.store.live.event.ShopLiveState;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.Set;

/* renamed from: X.0NbL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C601240NbL extends ECShopBasePresenter implements ByteXGenericLifecycleObserver {
    public boolean r;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        C0D5C.LIZ();
        E0().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.r = true;
        IECVideoHostService iECHostVideoService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECHostVideoService();
        if (iECHostVideoService != null) {
            iECHostVideoService.setAutoAudioFocusEnable(true);
        }
        if (C0()) {
            d0().p2.LIZJ(false);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        C602640Ndb c602640Ndb = d0().p2;
        if (c602640Ndb.LJIILIIL) {
            c602640Ndb.LJIILIIL = false;
            c602640Ndb.LIZJ(false);
        }
        this.r = false;
        IECVideoHostService iECHostVideoService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECHostVideoService();
        if (iECHostVideoService != null) {
            iECHostVideoService.setAutoAudioFocusEnable(false);
        }
    }

    public C601240NbL(Fragment fragment) {
        super(fragment);
    }

    public final void onLiveTabEvent(ShopLiveState.PlayState playState) {
        if (playState == ShopLiveState.PlayState.START_PLAY || playState == ShopLiveState.PlayState.ERROR) {
            d0().p2.LIZJ(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        FrameLayout frameLayout;
        IAdapterService iAdapterService;
        IVideoFloatWindowAdapter liveWindowService;
        E0().addObserver(this);
        Set<String> set = C601250NbM.LIZ;
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(getQContext().context());
        DialogFragment dialogFragmentB0 = b0();
        View viewK0 = K0();
        if (viewK0 instanceof FrameLayout) {
            frameLayout = (FrameLayout) viewK0;
        } else {
            frameLayout = null;
        }
        if (activityFindActivity != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            if (dialogFragmentB0 != null && frameLayout != null) {
                liveWindowService.preloadFloatView(dialogFragmentB0, frameLayout);
            } else {
                liveWindowService.preloadFloatView(activityFindActivity);
            }
        }
        d0().C.LIZIZ(i0(), new AObjectS152S0100000_14(this, 235), false);
        d0().s.LIZIZ(i0(), new AObjectS152S0100000_14(this, 236), false);
    }
}
