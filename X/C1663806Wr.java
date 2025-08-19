package X;

import Y.ACListenerS41S0100000_3;
import Y.AObjectS143S0100000_3;
import android.view.View;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveGuidePageViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Wr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1663806Wr extends LiveTetris {
    public static final /* synthetic */ int w = 0;
    public View o;
    public LiveGuidePageViewModel p;
    public HSImageView q;
    public LottieAnimationView r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public View f1205t;
    public View u;
    public Animation v;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean LJJJIL() {
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        IRoom iRoom = null;
        if (dataCenter != null) {
            iRoom = (IRoom) dataCenter.get("data_room", (String) null);
        }
        if (iRoom == null || !iRoom.isLiveTypeAudio()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        MutableLiveData<C06X3> mutableLiveData;
        C06X3 value;
        ALogger.d("LiveGuidePage", "guide tetris onDestroy");
        super.onDestroy();
        Animation animation = this.v;
        String str = null;
        if (animation != null) {
            animation.setAnimationListener(null);
        }
        Animation animation2 = this.v;
        if (animation2 != null) {
            animation2.cancel();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ondestroy: guide info is  ");
        LiveGuidePageViewModel liveGuidePageViewModel = this.p;
        if (liveGuidePageViewModel != null && (mutableLiveData = liveGuidePageViewModel.c) != null && (value = mutableLiveData.getValue()) != null) {
            str = value.LIZIZ;
        }
        sb.append(str);
        ALogger.d("LiveGuidePage", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        ViewModel viewModel;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl12;
        C078C value2;
        MutableLiveData<C06X3> mutableLiveData;
        C06X3 value3;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        C04YG c04yg = RoomContext.R9;
        String str = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) roomContextLIZLLL.P6.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[217])) != null) {
            LJJIJIIJI();
            ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
            interfaceC1162304Zu2.setValue(new ViewModelProvider.NewInstanceFactory() { // from class: X.06Ws
                @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    return new LiveGuidePageViewModel();
                }
            }.create(LiveGuidePageViewModel.class));
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL2.P6.LIZ(roomContextLIZLLL2, MiddlewareRoomContext.z8[217])) != null) {
            viewModel = (ViewModel) interfaceC1162304Zu.getValue();
        } else {
            viewModel = null;
        }
        this.p = (LiveGuidePageViewModel) viewModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("guide info is  ");
        LiveGuidePageViewModel liveGuidePageViewModel = this.p;
        if (liveGuidePageViewModel != null && (mutableLiveData = liveGuidePageViewModel.c) != null && (value3 = mutableLiveData.getValue()) != null) {
            str = value3.LIZIZ;
        }
        sb.append(str);
        ALogger.d("LiveGuidePage", StringBuilderCache.release(sb));
        LiveGuidePageViewModel liveGuidePageViewModel2 = this.p;
        if (liveGuidePageViewModel2 != null) {
            LayerContext layerContextLJJIJIIJI = LJJIJIIJI();
            ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
            this.g.addObserver(new C06X5(layerContextLJJIJIIJI, this, liveGuidePageViewModel2));
        }
        LiveGuidePageViewModel liveGuidePageViewModel3 = this.p;
        if (liveGuidePageViewModel3 != null) {
            AObjectS143S0100000_3 aObjectS143S0100000_3 = new AObjectS143S0100000_3(this, 134);
            if (liveGuidePageViewModel3.c == null) {
                liveGuidePageViewModel3.c = new MutableLiveData<>();
            }
            MutableLiveData<C06X3> mutableLiveData2 = liveGuidePageViewModel3.c;
            if (mutableLiveData2 != null) {
                mutableLiveData2.observe(this, aObjectS143S0100000_3);
            }
        }
        RoomContext roomContextLIZIZ = ((C1567205y7) LJJIJIIJI()).LIZIZ();
        if (roomContextLIZIZ != null && (interfaceC1162704ZyIl12 = roomContextLIZIZ.Il1()) != null && (value2 = interfaceC1162704ZyIl12.getValue()) != null && value2.f6(EXTERNAL_CONFIG_TYPE.Gesture, "zoom")) {
            return;
        }
        RoomContext roomContextLIZIZ2 = ((C1567205y7) LJJIJIIJI()).LIZIZ();
        if (roomContextLIZIZ2 != null && (interfaceC1162704ZyIl1 = roomContextLIZIZ2.Il1()) != null && (value = interfaceC1162704ZyIl1.getValue()) != null && value.f6(EXTERNAL_CONFIG_TYPE.Guide, "zoomGuide")) {
            return;
        }
        try {
            C1774606qT.LIZIZ().getClass();
            if (C1774606qT.LIZJ()) {
                return;
            }
            if (LJJJJ()) {
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJIIJJI;
                if (!pluginProperty.LIZ().booleanValue()) {
                    C15947066c c15947066c = C15947066c.LIZ;
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b229);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    C06X9 c06x9 = new C06X9(c15947066c, strLJJIII);
                    c06x9.LJI = 10L;
                    c06x9.LJFF = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/clear_screen_scale_guide.webp";
                    c06x9.LIZJ = "live.pref.PREF_CLEARSCREEN_ZOOM_GUIDE";
                    c06x9.LIZLLL = 1;
                    RxBus.LIZJ().LIZ(c06x9);
                    C289910BHu.LJ(pluginProperty, Boolean.TRUE);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.w.liv497", "svisca1gu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final boolean LJJJJ() {
        boolean z;
        MiddlewareBaseLayerContext middlewareBaseLayerContext;
        DataCenter dataCenter;
        MiddlewareBaseLayerContext middlewareBaseLayerContext2;
        DataCenter dataCenter2;
        C04YG c04yg;
        RoomContext roomContextLIZLLL;
        RoomContext roomContextLIZLLL2;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Map<String, Long> map;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        MiddlewareBaseLayerContext middlewareBaseLayerContext3;
        DataCenter dataCenter3;
        MiddlewareBaseLayerContext middlewareBaseLayerContext4;
        InterfaceC1663606Wp pkService;
        IRoom iRoom;
        Map<String, Long> linkMap;
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        if (!C270180Abd.LIZ(linkMode, 2) && !C270180Abd.LIZ(linkMode, 8) && !C270180Abd.LIZ(linkMode, 32)) {
            z = false;
        } else {
            z = true;
        }
        if (z || (((dataCenter2 = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter()) != null && (iRoom = (IRoom) dataCenter2.get("data_room", (String) null)) != null && (linkMap = iRoom.getLinkMap()) != null && linkMap.get("7") != null) || (!C1662406Wd.LIZ.getValue().booleanValue() ? !(((roomContextLIZLLL = C04YG.LIZLLL((c04yg = RoomContext.R9), null, 0L, 3)) == null || (room2 = roomContextLIZLLL.getRoom()) == null || (value2 = room2.getValue()) == null || value2.getLinkMicInfo() == null) && ((roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3)) == null || (room = roomContextLIZLLL2.getRoom()) == null || (value = room.getValue()) == null || (map = value.linkMap) == null || !map.containsKey(ProfileManager.VERSION))) : !((pkService = ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).getPkService()) == null || pkService.LJFF() == 0)))) {
            if (!C1662906Wi.LIZ.getValue().booleanValue() || !C1577005zh.LIZ.getValue().booleanValue() || (middlewareBaseLayerContext = (MiddlewareBaseLayerContext) LJJIJIIJI()) == null || (dataCenter = middlewareBaseLayerContext.getDataCenter()) == null || !DataCenterExtensionsKt.isPortrait(dataCenter, true) || LJJJIL() || ((middlewareBaseLayerContext2 = (MiddlewareBaseLayerContext) LJJIJIIJI()) != null && C06AF.LIZ(middlewareBaseLayerContext2))) {
                return false;
            }
            return true;
        }
        if (!C1577005zh.LIZ.getValue().booleanValue() || (middlewareBaseLayerContext3 = (MiddlewareBaseLayerContext) LJJIJIIJI()) == null || (dataCenter3 = middlewareBaseLayerContext3.getDataCenter()) == null || !DataCenterExtensionsKt.isPortrait(dataCenter3, true) || LJJJIL() || ((middlewareBaseLayerContext4 = (MiddlewareBaseLayerContext) LJJIJIIJI()) != null && C06AF.LIZ(middlewareBaseLayerContext4))) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d3c42);
        this.o = viewLIZJ;
        if (viewLIZJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            viewLIZJ = null;
        }
        this.r = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.kd__res_0x7f0a46c0);
        View view = this.o;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view = null;
        }
        this.q = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kd9);
        View view2 = this.o;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view2 = null;
        }
        this.s = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tv_desc);
        View view3 = this.o;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view3 = null;
        }
        this.f1205t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ey2);
        View view4 = this.o;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view4 = null;
        }
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.e11);
        View view5 = this.o;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS41S0100000_3(this, 241));
        View view6 = this.o;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view6 = null;
        }
        view6.setVisibility(8);
        View view7 = this.o;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            return null;
        }
        return view7;
    }
}
