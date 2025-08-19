package X;

import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS296S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.api.IVisibilityControlBrickService;
import com.bytedance.android.live.room.api.screenrotation.entrance.EntranceChecker;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomFullVideoBtn;
import com.bytedance.android.livesdkapi.depend.model.live.RoomPlatformComponentsData;
import com.bytedance.common.jato.views.JatoOptDrawableCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import t.TimonTransmit;

@PlayerViewControl(key = PlayerViewControl.KEY.LiveOrientationControl, needDynamicControl = true, type = PlayerViewControl.Type.BOTTOM)
/* renamed from: X.079M, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C079M extends LiveWidget implements Observer<KVData>, InterfaceC1668106Yi, C06WO {
    public long a;
    public IRoom b;
    public boolean d;
    public boolean e;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;

    /* renamed from: m, reason: collision with root package name */
    public HSImageView f1238m;
    public View n;
    public boolean o;
    public C079O p;
    public EntranceChecker y;
    public boolean c = true;
    public boolean f = true;
    public boolean l = true;
    public final CompositeDisposable q = new CompositeDisposable();
    public Disposable r = null;
    public Disposable s = null;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f1239t = null;
    public ObjectAnimator u = null;
    public long v = 0;
    public int w = Integer.MIN_VALUE;
    public boolean x = false;
    public boolean z = true;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e82;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a161";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Kg() {
        Disposable disposable = this.r;
        if (disposable != null && !disposable.isDisposed()) {
            this.r.dispose();
        }
        Disposable disposable2 = this.s;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.s.dispose();
        }
        Disposable disposable3 = this.f1239t;
        if (disposable3 != null && !disposable3.isDisposed()) {
            this.f1239t.dispose();
        }
    }

    @Override // X.C06WO
    public final boolean Ka() {
        if (ServiceManager.getService(IVisibilityControlBrickService.class) == null || ((IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class)).provideVisibilityControlService(this.dataCenter) == null || ((IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class)).provideVisibilityControlService(this.dataCenter).provideContext() == null) {
            return true;
        }
        return !((IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class)).provideVisibilityControlService(this.dataCenter).provideContext().al1();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        if (LiveInfraSettingKeys.LIVE_ENABLE_LANDSCAPE_LOG_FIX.getValue().booleanValue()) {
            vh(this.d);
        }
        this.q.clear();
        Kg();
        this.dataCenter.removeObserver(this);
        ObjectAnimator objectAnimator = this.u;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.u.removeAllListeners();
            this.u = null;
        }
        RoomContext roomContextXo1 = RoomContext.xo1(this.dataCenter);
        if (roomContextXo1 != null) {
            roomContextXo1.ao1().getValue().release();
        }
        C0C7H.LJIIJ().LJIIIZ(this.p);
        super.onDestroy();
        Jg(0);
        this.w = Integer.MIN_VALUE;
        WeakReference<View> weakReference = C06R0.LIZJ;
        if (weakReference != null) {
            weakReference.clear();
        }
        Disposable disposable = C06R0.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        EntranceChecker entranceChecker = this.y;
        if (entranceChecker != null) {
            entranceChecker.LJII();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        if (C04OS.LIZ.getValue().LIZIZ() == 2) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.dataCenter;
            long j = this.a;
            c04yg.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
            xh(true);
            Kg();
            this.r = Observable.timer(r4.getValue().LIZ(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2(roomContextLIZ, 60));
        }
    }

    public final boolean th() {
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.dataCenter;
        long j = this.a;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (C04OS.LIZ.getValue().LIZIZ() == 2 && roomContextLIZ != null && !Lg(this.dataCenter) && roomContextLIZ.Qn1().getValue() != null) {
            return !roomContextLIZ.Qn1().getValue().booleanValue();
        }
        return false;
    }

    public final void zh() {
        boolean z;
        boolean z2;
        IRoom iRoom;
        if (!isViewValid()) {
            return;
        }
        Room room = (Room) this.dataCenter.get("data_room", (String) null);
        boolean zUh = uh(room);
        int i = 0;
        if (zUh && this.c && !this.e && ((!this.g || this.x) && ((!this.h || ((iRoom = this.b) != null && iRoom.getStreamType() == LiveMode.SCREEN_RECORD)) && this.z && !this.k))) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        if (this.f1238m.getVisibility() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnableSwitchLandscape:");
        sb.append(zUh);
        sb.append("\tmIsVideoHorizontal:");
        sb.append(this.c);
        sb.append("\t!mIsShowKeyboard:");
        sb.append(!this.e);
        sb.append("\t!mIsInLinkMode:");
        sb.append(!this.g);
        sb.append("\t!mIsInMultiLinkMode:");
        sb.append(!this.h);
        sb.append("\tisShowEntrance:");
        sb.append(this.z);
        sb.append("\t!mIsMediaIntroduceShowing:");
        sb.append(!this.k);
        ALogger.i("FullButton", StringBuilderCache.release(sb));
        HSImageView hSImageView = this.f1238m;
        if (!this.f) {
            i = 8;
        }
        hSImageView.setVisibility(i);
        if (th()) {
            this.f1238m.setVisibility(8);
        }
        if (z2) {
            if (!th()) {
                C1956807el.LIZLLL();
            }
            if (!th() && this.f && this.dataCenter != null && C079P.LIZ.getValue().booleanValue()) {
                C076D.LIZIZ("screen_rotate_icon_show", this.dataCenter, room, new AObjectS296S0100000_3(this, 5));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [X.079O] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        this.f1238m = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jn0);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jn2);
        boolean z = true;
        LiveAccessibilityHelper.LIZIZ(this.f1238m, C1621630sBy.LJJIII(R.string.__res_0x7f119f40), true);
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observe("data_keyboard_status", this);
        dataCenter.observe("cmd_pk_state_change", this, true);
        dataCenter.observe("multi_anchor_sei_update", this, true);
        dataCenter.observe("multi_anchor_sei_close", this, true);
        dataCenter.observe("cmd_video_orientation_changed", this, true);
        dataCenter.observe("data_media_introduction_showing", this);
        dataCenter.observe("paid_live_paid_info_update", this);
        dataCenter.observe("data_feedback_bottombar_height", this);
        dataCenter.observe("cmd_multi_state_change", this);
        this.dataCenter.observe("data_pc_landscape_linkmic", this);
        this.a = ((Long) this.dataCenter.get("data_room_id")).longValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f1238m, new ACListenerS40S0100000_2(this, 632));
        DataCenter dataCenter2 = this.dataCenter;
        Boolean bool = Boolean.TRUE;
        this.l = ((Boolean) dataCenter2.get("data_is_portrait", (String) bool)).booleanValue();
        EntranceChecker entranceChecker = this.y;
        if (entranceChecker != null) {
            entranceChecker.LIZLLL();
            this.z = this.y.LIZ(C079Q.LIZ);
            this.q.add(this.y.LIZLLL.LIZIZ.subscribe(new AConsumerS91S0100000_3(this, 360)));
        }
        C672110QHu c672110QHu = (C672110QHu) this.dataCenter.get("cmd_multi_state_change");
        if (c672110QHu != null && this.l) {
            wh(c672110QHu);
        }
        this.p = new InterfaceC1698806eF() { // from class: X.079O
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                boolean z2;
                C079M c079m = this.a;
                Integer num = (Integer) obj;
                c079m.getClass();
                if (num != null) {
                    c079m.Ig(num.intValue());
                    if (num.intValue() != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c079m.i = z2;
                    c079m.zh();
                }
            }
        };
        C0C7H.LJIIJ().LJI(this.p);
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter3 = this.dataCenter;
        long j = this.a;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter3);
        if (roomContextLIZ != null && roomContextLIZ.getRoom() != null) {
            this.b = roomContextLIZ.getRoom().getValue();
        }
        zh();
        if (!Lg(this.dataCenter) && LandscapeNewStyleUtils.LIZ() == 1) {
            if (this.f) {
                if (roomContextLIZ.Qn1().getValue() != null) {
                    roomContextLIZ.Qn1().setValue(bool);
                }
                RoomContext roomContextXo1 = RoomContext.xo1(this.dataCenter);
                if (roomContextXo1 != null) {
                    Kg();
                    this.r = roomContextXo1.ao1().getValue().LIZ().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2(roomContextXo1, 57));
                }
            }
            ((InterfaceC918970Zue) roomContextLIZ.Qn1().onValueChanged().as(autoDispose())).LIZ(new AConsumerS91S0100000_3(this, 369));
        }
        this.w = Integer.MIN_VALUE;
        C06R0.LIZ(this.containerView, this.dataCenter);
        if (LiveInfraSettingKeys.LIVE_XML_AND_DRAWABLE_CACHE_CONFIG.getValue().LIZ()) {
            try {
                JatoOptDrawableCache.preloadDrawableCache(this.context.getResources(), new int[]{R.drawable.__res_0x7f086980, R.drawable.__res_0x7f086981});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.new77", "chandpredra1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_FULL_VIDEO_BUTTON_GUIDE_SHOW;
        if (!pluginProperty.LIZ().booleanValue()) {
            if (((Boolean) this.dataCenter.get("data_longer_video_within_live_type", (String) Boolean.FALSE)).booleanValue()) {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                this.s = Observable.timer(20L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 361));
                this.f1239t = Observable.timer(25L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 362));
                C289910BHu.LJ(pluginProperty, Boolean.TRUE);
            } else {
                this.n.setVisibility(8);
            }
        }
        if (LiveInfraSettingKeys.LIVE_ENABLE_LANDSCAPE_LOG_FIX.getValue().booleanValue()) {
            if (!uh((Room) this.dataCenter.get("data_room", (String) null)) || !this.c) {
                z = false;
            }
            this.d = z;
            DataCenter dataCenter4 = this.dataCenter;
            if (dataCenter4 != null && RoomContext.xo1(dataCenter4) != null) {
                RoomContext.xo1(this.dataCenter).f9 = z;
            } else {
                ALogger.i("LandscapeButtonWidget", "dataCenter || RoomContext is null");
            }
        }
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.dataCenter;
        long j = this.a;
        c04yg.getClass();
        C04YG.LIZ(j, dataCenter);
        return true;
    }

    public final void wh(C672110QHu c672110QHu) {
        if (c672110QHu == null) {
            return;
        }
        if (c672110QHu.LJ == 1) {
            this.h = true;
        } else {
            this.h = false;
        }
        if (c672110QHu.LJIILJJIL) {
            this.x = true;
            this.h = false;
        } else {
            this.x = false;
        }
        zh();
    }

    public static boolean Lg(DataCenter dataCenter) {
        RoomPlatformComponentsData roomPlatformComponentsData;
        Room room = (Room) dataCenter.get("data_room", (String) null);
        if (room != null && (roomPlatformComponentsData = room.roomPlatformComponentsData) != null && roomPlatformComponentsData.getFullVideoBtn() != null && room.roomPlatformComponentsData.getFullVideoBtn().getShowType() == RoomFullVideoBtn.FullVideoBtnShowType.is_AUTO_DISMISS.getType()) {
            return false;
        }
        return true;
    }

    public final void Jg(int i) {
        View view = this.contentView;
        if (view != null && view.getVisibility() == 0 && this.l && (this.containerView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.containerView.getLayoutParams();
            if (this.w == Integer.MIN_VALUE) {
                this.w = marginLayoutParams.bottomMargin;
            }
            marginLayoutParams.bottomMargin = this.w + i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.containerView, marginLayoutParams);
        }
    }

    public final boolean uh(Room room) {
        boolean z;
        if (room != null && room.getRoomAuthStatus() != null && !room.getRoomAuthStatus().isEnableSwitchLandscape()) {
            z = false;
        } else {
            z = true;
        }
        if (C07NN.LIZLLL(this.dataCenter).ch()) {
            return true;
        }
        return z;
    }

    public final void vh(boolean z) {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && RoomContext.xo1(dataCenter) != null) {
            if (z && LiveInfraSettingKeys.LIVE_ENABLE_LANDSCAPE_LOG_FIX.getValue().booleanValue() && !RoomContext.xo1(this.dataCenter).g9) {
                C2359291HGy.LIZLLL().sendLog("live_landscape_screen_enabled", null, new C274780Aj3(), Room.class);
                RoomContext.xo1(this.dataCenter).g9 = true;
                return;
            }
            return;
        }
        ALogger.i("LandscapeButtonWidget", "dataCenter || RoomContext is null");
    }

    public final void xh(final boolean z) {
        if (Lg(this.dataCenter)) {
            return;
        }
        ObjectAnimator objectAnimator = this.u;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.u.cancel();
        }
        if (z) {
            this.u = ObjectAnimator.ofFloat(this.f1238m, "alpha", 0.0f, 1.0f);
        } else {
            this.u = ObjectAnimator.ofFloat(this.f1238m, "alpha", 1.0f, 0.0f);
        }
        this.u.setDuration(500L);
        this.u.removeAllListeners();
        TimonTransmit.android_animation_Animator_addListener(this.u, new AnimatorListenerAdapter() { // from class: X.04dZ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (!z) {
                    this.b.f1238m.setVisibility(8);
                }
            }
        });
        this.u.start();
    }

    public final void Ig(int i) {
        RoomPlatformComponentsData roomPlatformComponentsData;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            Room room = (Room) dataCenter.get("data_room", (String) null);
            if (room != null && (roomPlatformComponentsData = room.roomPlatformComponentsData) != null && roomPlatformComponentsData.getFullVideoBtn() != null && room.roomPlatformComponentsData.getFullVideoBtn().getShow() != RoomFullVideoBtn.FullVideoBtnShow.is_Close.getType()) {
                if (i == 0) {
                    if (room.roomPlatformComponentsData.getFullVideoBtn().getIcon() == null) {
                        ImageLoader.LIZIZ(this.f1238m, R.drawable.__res_0x7f086980);
                    } else {
                        LiveImageUtils.LJJ(this.f1238m, room.roomPlatformComponentsData.getFullVideoBtn().getIcon(), (int) C1752906my.LIZ(this.context, 36.0f), (int) C1752906my.LIZ(this.context, 36.0f), R.drawable.__res_0x7f086980);
                    }
                } else if (room.roomPlatformComponentsData.getFullVideoBtn().getIcon() == null) {
                    ImageLoader.LIZIZ(this.f1238m, R.drawable.__res_0x7f086981);
                } else {
                    LiveImageUtils.LJJ(this.f1238m, room.roomPlatformComponentsData.getFullVideoBtn().getDisableIcon(), (int) C1752906my.LIZ(this.context, 36.0f), (int) C1752906my.LIZ(this.context, 36.0f), R.drawable.__res_0x7f086981);
                }
                this.f1238m.setVisibility(0);
                return;
            }
            this.f1238m.setVisibility(8);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        LinkCrossRoomEvent linkCrossRoomEvent;
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && kVData.getData() != null && isViewValid()) {
            String key = kVData.getKey();
            key.getClass();
            boolean z = true;
            switch (key.hashCode()) {
                case -1540323875:
                    if (key.equals("cmd_pk_state_change") && this.l && (linkCrossRoomEvent = (LinkCrossRoomEvent) kVData.getData()) != null) {
                        int i = linkCrossRoomEvent.LIZ;
                        if (i == 0) {
                            this.g = true;
                            this.x = linkCrossRoomEvent.LJI;
                        } else if (i == 1) {
                            this.g = false;
                            this.x = false;
                        }
                        zh();
                        break;
                    }
                    break;
                case -1091008631:
                    if (key.equals("cmd_multi_state_change") && this.l && kVData.getData() != null) {
                        wh((C672110QHu) kVData.getData());
                        break;
                    }
                    break;
                case 192996530:
                    if (key.equals("data_pc_landscape_linkmic")) {
                        this.j = ((Boolean) kVData.getData()).booleanValue();
                        Ig(((Integer) C0C7H.LJIIJ().LIZIZ).intValue());
                        break;
                    }
                    break;
                case 309908432:
                    if (key.equals("data_media_introduction_showing")) {
                        this.k = ((Boolean) kVData.getData()).booleanValue();
                        zh();
                        break;
                    }
                    break;
                case 1060055221:
                    if (key.equals("data_keyboard_status") && this.y == null) {
                        this.e = ((Boolean) kVData.getData()).booleanValue();
                        zh();
                        break;
                    }
                    break;
                case 1450672227:
                    if (key.equals("data_feedback_bottombar_height")) {
                        Jg(((Integer) kVData.getData()).intValue());
                        break;
                    }
                    break;
                case 1631824572:
                    if (key.equals("cmd_video_orientation_changed")) {
                        this.c = ((C079R) kVData.getData()).LIZ;
                        zh();
                        if (LiveInfraSettingKeys.LIVE_ENABLE_LANDSCAPE_LOG_FIX.getValue().booleanValue()) {
                            if (!uh((Room) this.dataCenter.get("data_room", (String) null)) || !this.c) {
                                z = false;
                            }
                            this.d = z;
                            DataCenter dataCenter = this.dataCenter;
                            if (dataCenter != null && RoomContext.xo1(dataCenter) != null) {
                                RoomContext.xo1(this.dataCenter).f9 = z;
                            } else {
                                ALogger.i("LandscapeButtonWidget", "dataCenter || RoomContext is null");
                            }
                            vh(this.d);
                            break;
                        }
                    }
                    break;
                case 1992738009:
                    if (key.equals("has_group_purchase_business")) {
                        this.o = ((Boolean) kVData.getData()).booleanValue();
                        break;
                    }
                    break;
            }
        }
    }
}
