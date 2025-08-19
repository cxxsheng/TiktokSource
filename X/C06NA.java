package X;

import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.room.api.userinfo.INavigationProxyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.VrLandscapeEnterImmersedMode;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06NA, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06NA extends LiveTetris implements InterfaceC1631406Kf {
    public C06N9 o;
    public boolean p;
    public ImageView q;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        return CollectionsKt__CollectionsJVMKt.listOf(C06EV.class);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onCreate() {
        C06NB linkPlayerState;
        C0C7H c0c7hLIZ;
        super.onCreate();
        INavigationProxyService iNavigationProxyService = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class);
        if (iNavigationProxyService != null && (linkPlayerState = iNavigationProxyService.getLinkPlayerState()) != null && (c0c7hLIZ = linkPlayerState.LIZ()) != null) {
            c0c7hLIZ.LJI(this.o);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        INavigationProxyService iNavigationProxyService;
        C06NB linkPlayerState;
        C0C7H c0c7hLIZ;
        super.onDestroy();
        if (this.o != null && (iNavigationProxyService = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class)) != null && (linkPlayerState = iNavigationProxyService.getLinkPlayerState()) != null && (c0c7hLIZ = linkPlayerState.LIZ()) != null) {
            c0c7hLIZ.LJIIIZ(this.o);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.06N9] */
    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        ImageView imageView;
        C06XK c06xkProvideVSPlayerViewControlService;
        C06NC vSMediaUIConfigHelper;
        View viewLJJIJIIJIL = LJJIJIIJIL();
        Intrinsics.checkNotNull(viewLJJIJIIJIL, "null cannot be cast to non-null type android.widget.ImageView");
        this.q = (ImageView) viewLJJIJIIJIL;
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
        boolean zLIZ = false;
        if (interfaceC1613830rzOLIZJ != null && interfaceC1613830rzOLIZJ.isInVrLandscape(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) {
            InterfaceC1613830rzO interfaceC1613830rzOLIZJ2 = C1689206ch.LIZJ(0L, ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
            if (interfaceC1613830rzOLIZJ2 != null && interfaceC1613830rzOLIZJ2.LJIL(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) {
                ImageView imageView2 = this.q;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                    return;
                }
                return;
            }
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(VrLandscapeEnterImmersedMode.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 60));
        }
        ImageView imageView3 = this.q;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS41S0100000_3(this, 89));
        }
        this.o = new InterfaceC1698806eF() { // from class: X.06N9
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                if (num != null) {
                    if (num.intValue() == 0) {
                        ImageView imageView4 = this.a.q;
                        if (imageView4 != null) {
                            imageView4.setBackgroundResource(R.drawable.__res_0x7f086e48);
                        }
                        this.a.p = false;
                        return;
                    }
                    ImageView imageView5 = this.a.q;
                    if (imageView5 != null) {
                        imageView5.setBackgroundResource(R.drawable.__res_0x7f086e49);
                    }
                    this.a.p = true;
                }
            }
        };
        INavigationProxyService iNavigationProxyService = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class);
        if (iNavigationProxyService != null && (vSMediaUIConfigHelper = iNavigationProxyService.getVSMediaUIConfigHelper()) != null) {
            zLIZ = vSMediaUIConfigHelper.LIZ((MiddlewareBaseLayerContext) LJJIJIIJI());
        }
        if ((C1619206Fn.LJIIIZ((MiddlewareBaseLayerContext) LJJIJIIJI()) || zLIZ) && (imageView = this.q) != null && (c06xkProvideVSPlayerViewControlService = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerViewControlService(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) != null) {
            c06xkProvideVSPlayerViewControlService.LIZLLL(0.0f, imageView, null, PlayerViewControl.KEY.MatchRoomBack, PlayerViewControl.Style.HIDE, PlayerViewControl.Type.TOP, false, false, false);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d3dd1);
        LayerContext layerContext = LJJIJIIJI();
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        return viewLIZJ;
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C06EV) {
            boolean z = ((C06EV) event).LIZ;
            InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter());
            int i = 0;
            if (interfaceC1613830rzOLIZJ == null || !interfaceC1613830rzOLIZJ.isInVrLandscape(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter()) ? !z : z) {
                i = 4;
            }
            ImageView imageView = this.q;
            if (imageView != null) {
                imageView.setVisibility(i);
            }
            ImageView imageView2 = this.q;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS41S0100000_3(this, 89));
            }
        }
    }
}
