package X;

import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.HideShortTouchAreaEvent;
import com.bytedance.android.livesdk.chatroom.event.VrLandscapeEnterImmersedMode;
import com.bytedance.android.livesdk.chatroom.event.WidgetVisibilityChangeEvent;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.TopRightBannerWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06H4, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06H4 extends LiveTetris implements InterfaceC1631406Kf {
    public final CompositeDisposable o = new CompositeDisposable();
    public ViewGroup p;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsJVMKt.listOf(HideShortTouchAreaEvent.class);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        this.o.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        boolean zEnableLongTouch;
        ViewGroup viewGroup;
        Disposable disposableRegisterExpBizListener;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKn1;
        RoomAuthStatus roomAuthStatus;
        Room roomLJIJ = C1618306Fe.LJIJ((C1567205y7) LJJIJIIJI());
        boolean z = false;
        if (roomLJIJ != null && (roomAuthStatus = roomLJIJ.getRoomAuthStatus()) != null) {
            zEnableLongTouch = roomAuthStatus.enableLongTouch();
        } else {
            zEnableLongTouch = false;
        }
        Room roomLJIJ2 = C1618306Fe.LJIJ((C1567205y7) LJJIJIIJI());
        if ((roomLJIJ2 == null || ((!roomLJIJ2.isMediaRoom() && !roomLJIJ2.isMergeVSRoom()) || zEnableLongTouch)) && (viewGroup = this.p) != null) {
            LJJIL(viewGroup, TopRightBannerWidget.class, true, false, null);
        }
        if (VrUtils.LJIILLIIL(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), false)) {
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(VrLandscapeEnterImmersedMode.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 227));
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1162204ZtKn1 = roomContextLIZLLL.kn1()) != null && interfaceC1162204ZtKn1.getValue().booleanValue()) {
                z = true;
            }
            LJJJIL(!z);
        }
        if (C1618306Fe.LIZJ((C1567205y7) LJJIJIIJI())) {
            this.o.add(RxBus.LIZJ().LIZIZ(WidgetVisibilityChangeEvent.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS936S0100000_52(this, 63), 228)));
        }
        ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
        if (iLiveExpMiddlewareService != null && (disposableRegisterExpBizListener = iLiveExpMiddlewareService.registerExpBizListener(C1611010ruq.LJ, new C06H6() { // from class: X.06H5
            @Override // X.C06H6, X.InterfaceC1620800sAd
            public final boolean LIZ() {
                this.LIZ.LJJJIL(true);
                return super.LIZ();
            }

            @Override // X.C06H6, X.InterfaceC1620800sAd
            public final boolean LIZJ() {
                this.LIZ.LJJJIL(false);
                return super.LIZJ();
            }
        })) != null) {
            RxUtilKt.LIZIZ(disposableRegisterExpBizListener, this.o);
        }
    }

    public final void LJJJIL(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            viewGroup.setVisibility(i);
        }
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        float f;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof HideShortTouchAreaEvent) {
            boolean shouldHideShortTouchAreaEvent = ((HideShortTouchAreaEvent) event).getShouldHideShortTouchAreaEvent();
            View viewLJJIJIIJIL = LJJIJIIJIL();
            if (shouldHideShortTouchAreaEvent) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            viewLJJIJIIJIL.setAlpha(f);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (C1618306Fe.LJIIJ((C1567205y7) LJJIJIIJI())) {
            View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d3e9f);
            this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.uc__res_0x7f0a85df);
            return viewLIZJ;
        }
        View viewLIZJ2 = inflater.LIZJ(R.layout.__res_0x7f0d3e55);
        this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ2, R.id.n9c);
        return viewLIZJ2;
    }
}
