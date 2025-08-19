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
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.api.IVisibilityControlBrickService;
import com.bytedance.android.live.room.api.screenrotation.entrance.EntranceChecker;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.ListenLiveStatus;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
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
/* renamed from: X.079L, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C079L extends LiveWidget implements Observer<KVData>, InterfaceC1668106Yi, C06WO {
    public long a;
    public boolean c;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public View j;
    public boolean k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1236m;
    public C079K n;
    public EntranceChecker v;
    public boolean b = true;
    public boolean d = true;
    public boolean i = true;
    public final CompositeDisposable o = new CompositeDisposable();
    public Disposable p = null;
    public Disposable q = null;
    public Disposable r = null;
    public ObjectAnimator s = null;

    /* renamed from: t, reason: collision with root package name */
    public long f1237t = 0;
    public int u = Integer.MIN_VALUE;
    public boolean w = true;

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

    public final void Jg() {
        Disposable disposable = this.p;
        if (disposable != null && !disposable.isDisposed()) {
            this.p.dispose();
        }
        Disposable disposable2 = this.q;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.q.dispose();
        }
        Disposable disposable3 = this.r;
        if (disposable3 != null && !disposable3.isDisposed()) {
            this.r.dispose();
        }
    }

    @Override // X.C06WO
    public final boolean Ka() {
        if (ServiceManager.getService(IVisibilityControlBrickService.class) == null || ((IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class)).provideVisibilityControlService(this.dataCenter) == null || ((IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class)).provideVisibilityControlService(this.dataCenter).provideContext() == null) {
            return true;
        }
        return !((IVisibilityControlBrickService) ServiceManager.getService(IVisibilityControlBrickService.class)).provideVisibilityControlService(this.dataCenter).provideContext().al1();
    }

    public final boolean Kg() {
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.dataCenter;
        long j = this.a;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (C04OS.LIZ.getValue().LIZIZ() == 2 && roomContextLIZ != null && !VSMediaUIConfigHelper.LIZJ(this.dataCenter) && roomContextLIZ.Qn1().getValue() != null) {
            return !roomContextLIZ.Qn1().getValue().booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        if (LiveInfraSettingKeys.LIVE_ENABLE_LANDSCAPE_LOG_FIX.getValue().booleanValue()) {
            th(this.k);
        }
        this.o.clear();
        Jg();
        this.dataCenter.removeObserver(this);
        ObjectAnimator objectAnimator = this.s;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.s.removeAllListeners();
            this.s = null;
        }
        RoomContext roomContextXo1 = RoomContext.xo1(this.dataCenter);
        if (roomContextXo1 != null) {
            roomContextXo1.ao1().getValue().release();
        }
        C0C7H.LJIIJ().LJIIIZ(this.n);
        super.onDestroy();
        Ig(0);
        this.u = Integer.MIN_VALUE;
        WeakReference<View> weakReference = C06R0.LIZJ;
        if (weakReference != null) {
            weakReference.clear();
        }
        Disposable disposable = C06R0.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        EntranceChecker entranceChecker = this.v;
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
            uh(true);
            Jg();
            this.p = Observable.timer(r4.getValue().LIZ(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2(roomContextLIZ, 56));
        }
    }

    public final void vh() {
        boolean z;
        boolean z2;
        ListenLiveStatus listenLiveStatus;
        if (!isViewValid()) {
            return;
        }
        Room room = (Room) this.dataCenter.get("data_room", (String) null);
        boolean zLg = Lg(room);
        int i = 0;
        if (!zLg || !this.b || this.c || this.e || this.f || !this.w || this.h || ((listenLiveStatus = (ListenLiveStatus) this.dataCenter.get("cmd_change_listen_live_status", (String) null)) != null && listenLiveStatus.isOpen())) {
            z = false;
        } else {
            z = true;
        }
        this.d = z;
        if (this.j.getVisibility() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnableSwitchLandscape:");
        sb.append(zLg);
        sb.append("\tmIsVideoHorizontal:");
        sb.append(this.b);
        sb.append("\t!mIsShowKeyboard:");
        sb.append(!this.c);
        sb.append("\t!mIsInLinkMode:");
        sb.append(!this.e);
        sb.append("\t!mIsInMultiLinkMode:");
        sb.append(!this.f);
        sb.append("\tisShowEntrance:");
        sb.append(this.w);
        sb.append("\t!mIsMediaIntroduceShowing:");
        sb.append(!this.h);
        ALogger.i("FullButton", StringBuilderCache.release(sb));
        View view = this.j;
        if (!this.d) {
            i = 8;
        }
        view.setVisibility(i);
        if (Kg()) {
            this.j.setVisibility(8);
        }
        if (z2) {
            if (!Kg()) {
                C1956807el.LIZLLL();
            }
            if (!Kg() && this.d && this.dataCenter != null && C079P.LIZ.getValue().booleanValue()) {
                C076D.LIZIZ("screen_rotate_icon_show", this.dataCenter, room, new AObjectS296S0100000_3(this, 8));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [X.079K] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jn0);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jn2);
        boolean z = true;
        LiveAccessibilityHelper.LIZIZ(this.j, C1621630sBy.LJJIII(R.string.__res_0x7f119f40), true);
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observe("data_keyboard_status", this);
        dataCenter.observe("cmd_pk_state_change", this, true);
        dataCenter.observe("multi_anchor_sei_update", this, true);
        dataCenter.observe("multi_anchor_sei_close", this, true);
        dataCenter.observe("cmd_video_orientation_changed", this, true);
        dataCenter.observe("data_media_introduction_showing", this);
        dataCenter.observe("paid_live_paid_info_update", this);
        dataCenter.observe("data_feedback_bottombar_height", this);
        dataCenter.observe("cmd_change_listen_live_status", this);
        this.a = ((Long) this.dataCenter.get("data_room_id")).longValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, new ACListenerS40S0100000_2(this, 633));
        DataCenter dataCenter2 = this.dataCenter;
        Boolean bool = Boolean.TRUE;
        this.i = ((Boolean) dataCenter2.get("data_is_portrait", (String) bool)).booleanValue();
        EntranceChecker entranceChecker = this.v;
        if (entranceChecker != null) {
            entranceChecker.LIZLLL();
            this.w = this.v.LIZ(C079Q.LIZ);
            this.o.add(this.v.LIZLLL.LIZIZ.subscribe(new AConsumerS91S0100000_3(this, 434)));
        }
        this.n = new InterfaceC1698806eF() { // from class: X.079K
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                boolean zLJIJJ;
                C079L c079l = this.a;
                Integer num = (Integer) obj;
                c079l.getClass();
                if (num != null) {
                    int iIntValue = num.intValue();
                    boolean z2 = true;
                    if (VSMediaUIConfigHelper.LIZJ(c079l.dataCenter)) {
                        c079l.j.setBackgroundResource(R.drawable.__res_0x7f086632);
                    } else {
                        if (!LandscapeNewStyleUtils.LIZIZ() && !LandscapeNewStyleUtils.isNewLandscapeInMedia(c079l.dataCenter)) {
                            if (iIntValue == 0) {
                                c079l.j.setBackgroundResource(R.drawable.__res_0x7f08697d);
                            } else {
                                c079l.j.setBackgroundResource(R.drawable.__res_0x7f08697f);
                            }
                        } else if (iIntValue == 0) {
                            c079l.j.setBackgroundResource(R.drawable.__res_0x7f086980);
                        } else {
                            c079l.j.setBackgroundResource(R.drawable.__res_0x7f086981);
                        }
                        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                        if (currentClient != null) {
                            zLJIJJ = currentClient.extraRenderController().LJIJJ();
                        } else {
                            zLJIJJ = false;
                        }
                        if (LandscapeNewStyleUtils.LIZ() == 1) {
                            c079l.j.setBackgroundResource(R.drawable.__res_0x7f08697e);
                        } else if (LandscapeNewStyleUtils.LIZ() == 2 && !zLJIJJ) {
                            c079l.j.setBackgroundResource(R.drawable.__res_0x7f086982);
                        } else if (LandscapeNewStyleUtils.LIZ() == 3 && !zLJIJJ) {
                            c079l.j.setBackgroundResource(R.drawable.__res_0x7f086983);
                        }
                    }
                    if (num.intValue() == 0) {
                        z2 = false;
                    }
                    c079l.g = z2;
                    c079l.vh();
                }
            }
        };
        C0C7H.LJIIJ().LJI(this.n);
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter3 = this.dataCenter;
        long j = this.a;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter3);
        vh();
        if (!VSMediaUIConfigHelper.LIZJ(this.dataCenter) && LandscapeNewStyleUtils.LIZ() == 1) {
            if (this.d) {
                if (roomContextLIZ.Qn1().getValue() != null) {
                    roomContextLIZ.Qn1().setValue(bool);
                }
                RoomContext roomContextXo1 = RoomContext.xo1(this.dataCenter);
                if (roomContextXo1 != null) {
                    Jg();
                    this.p = roomContextXo1.ao1().getValue().LIZ().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2(roomContextXo1, 61));
                }
            }
            ((InterfaceC918970Zue) roomContextLIZ.Qn1().onValueChanged().as(autoDispose())).LIZ(new AConsumerS91S0100000_3(this, 355));
        }
        this.u = Integer.MIN_VALUE;
        C06R0.LIZ(this.containerView, this.dataCenter);
        if (LiveInfraSettingKeys.LIVE_XML_AND_DRAWABLE_CACHE_CONFIG.getValue().LIZ()) {
            try {
                JatoOptDrawableCache.preloadDrawableCache(this.context.getResources(), new int[]{R.drawable.__res_0x7f08697d, R.drawable.__res_0x7f08697f, R.drawable.__res_0x7f086980, R.drawable.__res_0x7f086981, R.drawable.__res_0x7f08697e, R.drawable.__res_0x7f086982, R.drawable.__res_0x7f086983});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.ful16", "chandpredra1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_FULL_VIDEO_BUTTON_GUIDE_SHOW;
        if (!pluginProperty.LIZ().booleanValue()) {
            if (((Boolean) this.dataCenter.get("data_longer_video_within_live_type", (String) Boolean.FALSE)).booleanValue()) {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                this.q = Observable.timer(20L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 436));
                this.r = Observable.timer(25L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 437));
                C289910BHu.LJ(pluginProperty, Boolean.TRUE);
            } else {
                this.l.setVisibility(8);
            }
        }
        if (LiveInfraSettingKeys.LIVE_ENABLE_LANDSCAPE_LOG_FIX.getValue().booleanValue()) {
            if (!Lg((Room) this.dataCenter.get("data_room", (String) null)) || !this.b) {
                z = false;
            }
            this.k = z;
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

    public final void Ig(int i) {
        View view = this.contentView;
        if (view != null && view.getVisibility() == 0 && this.i && (this.containerView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.containerView.getLayoutParams();
            if (this.u == Integer.MIN_VALUE) {
                this.u = marginLayoutParams.bottomMargin;
            }
            marginLayoutParams.bottomMargin = this.u + i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.containerView, marginLayoutParams);
        }
    }

    public final boolean Lg(Room room) {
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

    public final void th(boolean z) {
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

    public final void uh(final boolean z) {
        if (VSMediaUIConfigHelper.LIZJ(this.dataCenter)) {
            return;
        }
        ObjectAnimator objectAnimator = this.s;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.s.cancel();
        }
        if (z) {
            this.s = ObjectAnimator.ofFloat(this.j, "alpha", 0.0f, 1.0f);
        } else {
            this.s = ObjectAnimator.ofFloat(this.j, "alpha", 1.0f, 0.0f);
        }
        this.s.setDuration(500L);
        this.s.removeAllListeners();
        TimonTransmit.android_animation_Animator_addListener(this.s, new AnimatorListenerAdapter() { // from class: X.079N
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (!z) {
                    this.b.j.setVisibility(8);
                }
            }
        });
        this.s.start();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        LinkCrossRoomEvent linkCrossRoomEvent;
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && kVData.getData() != null && isViewValid()) {
            String key = kVData.getKey();
            key.getClass();
            boolean z = false;
            switch (key.hashCode()) {
                case -1540323875:
                    if (key.equals("cmd_pk_state_change") && this.i && (linkCrossRoomEvent = (LinkCrossRoomEvent) kVData.getData()) != null) {
                        int i = linkCrossRoomEvent.LIZ;
                        if (i == 0) {
                            this.e = true;
                        } else if (i == 1) {
                            this.e = false;
                        } else {
                            this.e = ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getControlServiceExternal().LJIJI();
                        }
                        vh();
                        break;
                    }
                    break;
                case 61848565:
                    if (key.equals("multi_anchor_sei_update") && this.i) {
                        this.f = true;
                        vh();
                        break;
                    }
                    break;
                case 193203799:
                    if (key.equals("cmd_change_listen_live_status")) {
                        vh();
                        break;
                    }
                    break;
                case 262358348:
                    if (key.equals("multi_anchor_sei_close") && this.i) {
                        this.f = false;
                        vh();
                        break;
                    }
                    break;
                case 309908432:
                    if (key.equals("data_media_introduction_showing")) {
                        this.h = ((Boolean) kVData.getData()).booleanValue();
                        vh();
                        break;
                    }
                    break;
                case 1060055221:
                    if (key.equals("data_keyboard_status") && this.v == null) {
                        this.c = ((Boolean) kVData.getData()).booleanValue();
                        vh();
                        break;
                    }
                    break;
                case 1450672227:
                    if (key.equals("data_feedback_bottombar_height")) {
                        Ig(((Integer) kVData.getData()).intValue());
                        break;
                    }
                    break;
                case 1631824572:
                    if (key.equals("cmd_video_orientation_changed")) {
                        this.b = ((C079R) kVData.getData()).LIZ;
                        vh();
                        if (LiveInfraSettingKeys.LIVE_ENABLE_LANDSCAPE_LOG_FIX.getValue().booleanValue()) {
                            if (Lg((Room) this.dataCenter.get("data_room", (String) null)) && this.b) {
                                z = true;
                            }
                            this.k = z;
                            DataCenter dataCenter = this.dataCenter;
                            if (dataCenter != null && RoomContext.xo1(dataCenter) != null) {
                                RoomContext.xo1(this.dataCenter).f9 = z;
                            } else {
                                ALogger.i("LandscapeButtonWidget", "dataCenter || RoomContext is null");
                            }
                            th(this.k);
                            break;
                        }
                    }
                    break;
                case 1992738009:
                    if (key.equals("has_group_purchase_business")) {
                        this.f1236m = ((Boolean) kVData.getData()).booleanValue();
                        break;
                    }
                    break;
            }
        }
    }
}
