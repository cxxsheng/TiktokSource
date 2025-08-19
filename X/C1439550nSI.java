package X;

import Y.ACListenerS554S0100000_30;
import Y.AConsumerS102S0100000_15;
import Y.AConsumerS117S0100000_30;
import Y.AObjectS167S0100000_30;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.interacttools.InteractToolStatus;
import com.bytedance.android.live.broadcast.live.streampage.BroadcastEffectProxyManager;
import com.bytedance.android.live.broadcast.stream.CaptureImageUploadController;
import com.bytedance.android.live.broadcast.stream.CaptureVideoUploadController;
import com.bytedance.android.live.broadcast.stream.InteractiveToolsController;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.sticker.MultiAnchorEffectHelper;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel;
import com.bytedance.android.live.effect.view.EffectLiveBroadcastActivityProxy;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.CampaignStickerUpdateEvent;
import com.bytedance.android.livesdk.chatroom.event.ChangeStickerEvent;
import com.bytedance.android.livesdk.chatroom.event.ChangeStickerListener;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.event.OpenStickerEventKt;
import com.bytedance.android.livesdk.chatroom.interact.LiveVideoClientFactory$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.message.model.PropsBGData;
import com.bytedance.android.livesdk.message.model.PropsBgImgMessage;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.opengl.GlUtil;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nSI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1439550nSI extends C0QI5 implements InterfaceC672440QJb, InterfaceC2381661I4z, InterfaceC316240CLb, InterfaceC631040OiJ, WeakHandler.IHandler, Observer<KVData>, OnMessageListener, C15B6, C0QKN {
    public static final String M = C1439550nSI.class.getSimpleName();
    public boolean A;
    public boolean B;
    public final C1439570nSK C;
    public final CaptureImageUploadController D;
    public boolean E;
    public boolean F;
    public List<C672470QJe> G;
    public C1439590nSM H;
    public InsertStickerInfo I;

    /* renamed from: J, reason: collision with root package name */
    public final CompositeDisposable f3325J;
    public final AObjectS167S0100000_30 K;
    public InterfaceC637860OtJ L;
    public final EffectLiveBroadcastActivityProxy g;
    public final C0QK6 h;
    public final C0QCS i;
    public final InterfaceC637940OtR j;
    public C2381611I4u k;
    public C1439710nSY l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1439640nSR f3326m;
    public final StreamUrlExtra n;
    public Room o;
    public C1437910nPe p;
    public final WeakHandler q;
    public volatile boolean r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public final C1798406uJ f3327t;
    public FrameLayout u;
    public FragmentManager v;
    public Disposable w;
    public C1423900n33 x;
    public CaptureVideoUploadController y;
    public InteractiveToolsController z;

    @Override // X.C0QI5, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return 0;
    }

    public void onEvent(C672500QJh c672500QJh) {
    }

    @Override // X.C0QI5, X.C0QI6, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC2381661I4z
    public final void q4() {
    }

    @Override // X.InterfaceC1445020nb7
    public final void qh1() {
    }

    @Override // X.InterfaceC316240CLb
    public final /* synthetic */ void release() {
        LiveVideoClientFactory$CC.$default$release(this);
    }

    @Override // X.InterfaceC672440QJb
    public final void yc(InterfaceC1439650nSS interfaceC1439650nSS) {
    }

    @Override // X.InterfaceC2381661I4z
    public final InterfaceC639450Ovs getILiveStream() {
        return this.b;
    }

    @Override // X.InterfaceC316240CLb
    public final InterfaceC639450Ovs getLiveStream() {
        return this.b;
    }

    @Override // X.InterfaceC316240CLb
    public final LiveCore getLiveCore() {
        return this.b.getLiveCore();
    }

    public final long Kg() {
        Room room = this.o;
        if (room != null) {
            return room.getId();
        }
        return 0L;
    }

    @Override // X.InterfaceC2381661I4z
    public final void LJJJZ() {
        LiveEffectContext.LJIIIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LJJJZ();
    }

    @Override // X.InterfaceC672440QJb
    public final void ar() {
        C2381611I4u c2381611I4u = this.k;
        if (c2381611I4u != null) {
            c2381611I4u.LJJI();
        }
        C1439710nSY c1439710nSY = this.l;
        if (c1439710nSY != null) {
            c1439710nSY.LJ();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        CaptureImageUploadController captureImageUploadController = this.D;
        if (captureImageUploadController != null) {
            captureImageUploadController.LJ();
        }
    }

    public final int getScene() {
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            return iInteractService.getCurrentScene();
        }
        return -1;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        ALogger.i("NewVideoWidget2", "onResume");
        CaptureImageUploadController captureImageUploadController = this.D;
        if (captureImageUploadController != null) {
            captureImageUploadController.LJFF();
        }
        C2381611I4u c2381611I4u = this.k;
        if (c2381611I4u != null) {
            c2381611I4u.LJJI();
        }
        C1439710nSY c1439710nSY = this.l;
        if (c1439710nSY != null) {
            c1439710nSY.LJ();
        }
    }

    public final boolean Jg() {
        C0QK6 c0qk6 = this.h;
        if (c0qk6 != null) {
            C0QJO c0qjo = (C0QJO) c0qk6.LIZJ();
            if (C672450QJc.LIZ.getValue().intValue() > 0 && Boolean.TRUE.equals(c0qjo.LIZ)) {
                return true;
            }
            return false;
        }
        if (C672450QJc.LIZ.getValue().intValue() > 0) {
            return true;
        }
        return false;
    }

    public final void th() {
        C06RT c06rtLIZJ = C1673506aA.LIZJ();
        c06rtLIZJ.LIZJ(new AbstractC1799506uU() { // from class: X.06ua
            public View b;

            @Override // X.AbstractC1799506uU
            public final int LJ() {
                return R.id.red_dot;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LJFF(this, view);
                } else {
                    OperateMonitor.onClick(view, C1800106ua.class.getName());
                    LJFF(this, view);
                }
            }

            @Override // X.AbstractC1799506uU, X.C078W
            public final void qd(AbstractC1128204Mr abstractC1128204Mr) {
                View view;
                int i;
                if ((abstractC1128204Mr instanceof C07BA) && (view = this.b) != null) {
                    if (((C07BA) abstractC1128204Mr).LIZ) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    view.setVisibility(i);
                }
            }

            public static void LJFF(C1800106ua c1800106ua, View view) {
                String simpleName;
                EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy = c1800106ua.c.g;
                if (effectLiveBroadcastActivityProxy != null) {
                    effectLiveBroadcastActivityProxy.LJIILJJIL();
                }
                ((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).getBroadcastDotManager().LIZJ("room_toolbar_decoration", "sticker_gesture");
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c1800106ua.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.NewVideoWidget2$ToolbarGestureMagicBehavior", "com_bytedance_android_live_broadcast_widget_NewVideoWidget2$ToolbarGestureMagicBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // X.AbstractC1799506uU, X.C078W
            public final void LLLLLLIL(View view, DataCenter dataCenter) {
                super.LLLLLLIL(view, dataCenter);
                this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
                boolean zEquals = Boolean.TRUE.equals(((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).getBroadcastDotManager().LIZIZ("room_toolbar_decoration", "sticker_gesture", new WeakReference<>(this)));
                if (zEquals) {
                    ((IBroadcastService) ServiceManager.getService(IBroadcastService.class)).getBroadcastDotManager().LIZLLL("room_toolbar_decoration", "sticker_gesture");
                }
                if (C06BI.LIZ.getValue().booleanValue()) {
                    if (zEquals) {
                        this.b.setVisibility(0);
                        return;
                    }
                } else {
                    if (!zEquals) {
                    }
                    this.b.setVisibility(0);
                }
                if (this.c.g == null || !EffectLiveBroadcastActivityProxy.LJIILL()) {
                    return;
                }
                this.b.setVisibility(0);
            }
        }, ToolbarButton.GESTURE_MAGIC);
        c06rtLIZJ.LIZJ(new C1903507Qw(this), ToolbarButton.STICKER_NEW);
        c06rtLIZJ.LIZJ(new C078W() { // from class: X.06uP
            public boolean a;
            public long b;
            public View c;

            @Override // X.C078W
            public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
                IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
            }

            @Override // X.C078W
            public final /* synthetic */ void onDialogClose() {
                IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void onHide(boolean z) {
                IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
            }

            @Override // X.C078W
            public final /* synthetic */ RedDot q() {
                return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
            }

            @Override // X.C078W
            public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
            }

            @Override // X.C078W
            public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
                IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
            }

            @Override // X.C078W
            public final /* synthetic */ void setAlpha(float f) {
                IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
            }

            @Override // X.C078W
            public final /* synthetic */ boolean showRedDot() {
                return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C1799006uP.class.getName());
                    LIZ(this, view);
                }
            }

            @Override // X.C078W
            public final void LLLLLLIL(View view, DataCenter dataCenter) {
                this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
                PluginProperty<Integer> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_TYPE;
                pluginProperty.getClass();
                int iIntValue = ((Integer) C289870BHq.LIZIZ(pluginProperty)).intValue();
                boolean z = true;
                if (iIntValue != 1) {
                    z = false;
                }
                this.a = z;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00e1  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x011a  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(X.C1799006uP r16, android.view.View r17) {
                /*
                    Method dump skipped, instructions count: 633
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1799006uP.LIZ(X.06uP, android.view.View):void");
            }
        }, ToolbarButton.REVERSE_CAMERA);
        c06rtLIZJ.LIZJ(this.f3327t, ToolbarButton.REVERSE_MIRROR);
    }

    @Override // X.C0QI6
    public final void LLIILII() {
        Object obj;
        this.a = false;
        String str = "use";
        if (LivePluginProperties.LIVE_GEN_PLAY_SHOW.LIZ().booleanValue() && this.o != null) {
            HashMap map = new HashMap();
            if (LivePluginProperties.LIVE_GEN_PLAY_OPEN.LIZ().booleanValue()) {
                obj = "use";
            } else {
                obj = "unuse";
            }
            map.put("user_status", obj);
            map.put("room_id", String.valueOf(this.o.getIdStr()));
            map.put("anchor_id", String.valueOf(this.o.getOwnerUserIdString()));
            Room room = this.o;
            if (room != null && room.hasCommerceGoods()) {
                map.put("is_ecom", ProfileManager.VERSION);
            } else {
                map.put("is_ecom", "0");
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_live_replay_use", map, new C274780Aj3(), Room.class);
        }
        if (LivePluginProperties.LIVE_RECORD_SHOW.LIZ().booleanValue()) {
            HashMap map2 = new HashMap();
            if (!LivePluginProperties.LIVE_RECORD_OPEN.LIZ().booleanValue()) {
                str = "unuse";
            }
            map2.put("user_status", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_live_record_use", map2, new C274780Aj3(), Room.class);
        }
        CaptureImageUploadController captureImageUploadController = this.D;
        if (captureImageUploadController != null) {
            captureImageUploadController.LJIIIZ = 0L;
            captureImageUploadController.LJII();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0nPe, com.ss.avframework.effect.IVideoEffectProcessor$FaceDetectListener] */
    @Override // X.C0QI5, X.C0QI6, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        boolean zIsHardwareEncode;
        super.onCreate();
        ALogger.i("NewStreamFragmentTag", "load finished = VideoWidget2");
        BroadcastService.Companion.getClass();
        ((C1454900nr3) BroadcastService.diComponent).LIZ();
        this.f3325J.add(this.h.e.LIZLLL(InterfaceC672630QJu.class).subscribe(new AConsumerS102S0100000_15(this, 43)));
        this.h.e.LIZ(InterfaceC672440QJb.class, this);
        ?? r1 = new IVideoEffectProcessor.FaceDetectListener() { // from class: X.0nPe
            @Override // com.ss.avframework.effect.IVideoEffectProcessor.FaceDetectListener
            public final void onFaceDetectResultCallback(int i) {
                if (this.a.r) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C1439550nSI c1439550nSI = this.a;
                    if (jCurrentTimeMillis - c1439550nSI.s > 100) {
                        if (i == 0) {
                            c1439550nSI.getClass();
                            Map<String, Map<String, Sticker>> currentSticker = LiveEffectContext.LJIIIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker();
                            if (currentSticker.containsKey("livegame") && currentSticker.get("livegame").size() > 0) {
                                i = 1;
                            }
                        }
                        this.a.s = System.currentTimeMillis();
                        QmiHandler.removeMessages2(this.a.q, 101);
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 101;
                        messageObtain.obj = Integer.valueOf(i);
                        this.a.q.sendMessage(messageObtain);
                    }
                }
            }
        };
        this.p = r1;
        this.j.LJ(r1);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cast_game_panel_height_change", this);
        }
        MessageCenter.addListener(this.C);
        int iIntValue = C0QJG.LIZ.getValue().intValue();
        if (iIntValue > 0) {
            if (iIntValue == 2) {
                zIsHardwareEncode = true;
            } else {
                zIsHardwareEncode = false;
            }
        } else {
            zIsHardwareEncode = this.n.isHardwareEncode();
        }
        if (C1408380me1.LIZ.getValue().booleanValue()) {
            CaptureVideoUploadController captureVideoUploadController = new CaptureVideoUploadController(this.b, this.n.getWidth(), this.n.getHeight(), zIsHardwareEncode);
            this.y = captureVideoUploadController;
            captureVideoUploadController.LIZ();
        }
        this.z = new InteractiveToolsController();
        if (!Jg()) {
            ALogger.i("NewVideoWidget2", "createEffectManager old");
            this.k = new C2381611I4u(this);
            this.l = new C1439710nSY(this);
        }
        this.dataCenter.observe("data_revers_camera", this);
        this.dataCenter.observe("data_link_state", this);
        if (MultiAnchorEffectHelper.Companion.LJ().booleanValue()) {
            ALogger.e(M, "enbale share");
            MultiAnchorEffectHelper.LIZLLL(0);
        }
    }

    @Override // X.C0QI6, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.f3325J.clear();
        Ig(false);
        Disposable disposable = this.w;
        if (disposable != null) {
            disposable.dispose();
        }
        MessageCenter.removeListener(this.C);
        if (((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal() != null) {
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().LJIIIIZZ(this.K);
        }
        InterfaceC637940OtR interfaceC637940OtR = this.j;
        if (interfaceC637940OtR != null) {
            interfaceC637940OtR.LIZJ(this.p);
        }
        boolean zBooleanValue = MultiAnchorEffectHelper.Companion.LJ().booleanValue();
        String str = M;
        if (zBooleanValue) {
            ALogger.e(str, "reset MultiAnchorEffectHelper link mode");
            MultiAnchorEffectHelper.LIZLLL(0);
        }
        this.f3326m = null;
        C2381611I4u c2381611I4u = this.k;
        if (c2381611I4u != null) {
            c2381611I4u.LJI();
        }
        C1439710nSY c1439710nSY = this.l;
        if (c1439710nSY != null) {
            c1439710nSY.LIZLLL();
        }
        GlUtil.nativeDetachThreadToOpenGl();
        WeakHandler weakHandler = this.q;
        if (weakHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(weakHandler, null);
        }
        CaptureVideoUploadController captureVideoUploadController = this.y;
        if (captureVideoUploadController != null) {
            captureVideoUploadController.LIZIZ();
            this.y = null;
        }
        InteractiveToolsController interactiveToolsController = this.z;
        if (interactiveToolsController != null) {
            ((CompositeDisposable) interactiveToolsController.LIZ.getValue()).dispose();
        }
        InterfaceC1439630nSQ interfaceC1439630nSQHostStickerViewService = ((ILiveSDKService) ServiceManager.getService(ILiveSDKService.class)).hostStickerViewService();
        if (interfaceC1439630nSQHostStickerViewService != null) {
            interfaceC1439630nSQHostStickerViewService.releaseStickerView();
        }
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(MessageType.PROPS_BG_IMAGE_MESSAGE.getIntType(), this);
            ALogger.d(str, "remove message listener successful");
        }
        C1423900n33 c1423900n33 = this.x;
        if (c1423900n33 != null) {
            c1423900n33.LIZIZ = true;
        }
    }

    @Override // X.InterfaceC672440QJb
    public final void t4(InterfaceC1439640nSR interfaceC1439640nSR) {
        this.f3326m = interfaceC1439640nSR;
    }

    @Override // X.InterfaceC316240CLb
    public final Client LJLJJL(C641020OyP c641020OyP) {
        return this.b.LJLJJL(c641020OyP);
    }

    public void onEvent(OpenStickerEventKt openStickerEventKt) {
        wh(openStickerEventKt.getInsertStickerInfo());
    }

    @Override // X.InterfaceC2381661I4z
    public final void LLJJIJIIJIL(InterfaceC671050QDs interfaceC671050QDs) {
        LiveEffectContext.LJIIIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLJJIJIIJIL(interfaceC671050QDs);
    }

    @Override // X.InterfaceC2381661I4z
    public final void LLLLJ(InterfaceC671050QDs interfaceC671050QDs) {
        LiveEffectContext.LJIIIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLLLJ(interfaceC671050QDs);
    }

    public void onEvent(C672490QJg c672490QJg) {
        EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy = this.g;
        if (effectLiveBroadcastActivityProxy != null) {
            effectLiveBroadcastActivityProxy.l.LIZ();
        }
    }

    public void onEvent(C1430660nDx c1430660nDx) {
        EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy = this.g;
        if (effectLiveBroadcastActivityProxy != null) {
            effectLiveBroadcastActivityProxy.LJIILJJIL();
        }
    }

    public final <T> void uh(Class<T> cls) {
        RxBus.LIZJ().LIZIZ(cls).compose(getAutoUnbindTransformer()).subscribe(new AConsumerS117S0100000_30(this, 214));
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0nSM] */
    public final void Ig(boolean z) {
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null) {
            if (this.H == null) {
                if (z) {
                    this.H = new InterfaceC912780Zkf() { // from class: X.0nSM
                        @Override // X.InterfaceC912780Zkf
                        public final void LIZJ(Object obj, String str) {
                            if (TextUtils.equals(str, "show_flash_shop_type")) {
                                if (((Integer) obj).intValue() != 1) {
                                    this.a.xh(true);
                                } else {
                                    this.a.xh(false);
                                }
                            }
                        }
                    };
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("show_flash_shop_type");
                    iFeatureService.getFeatureManager().LJIILLIIL(this.H, arrayList);
                    return;
                }
            } else if (z) {
                return;
            }
            if (this.H == null) {
                return;
            }
            iFeatureService.getFeatureManager().LJIIJ(this.H);
            this.H = null;
        }
    }

    @Override // X.InterfaceC2381661I4z
    public final void Z5(Sticker sticker) {
        String str = M;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        List<String> list = LiveEffectContext.LJII;
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_finishPlayPKEnv");
        iLiveEffectComposerManagerLIZ.removeCurrentSticker("effect_interact_gift_pk_env", sticker, StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002d  */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(android.os.Message r4) {
        /*
            r3 = this;
            boolean r0 = r3.isViewValid()
            if (r0 != 0) goto L7
            return
        L7:
            int r1 = r4.what
            r0 = 101(0x65, float:1.42E-43)
            if (r1 != r0) goto L2c
            boolean r0 = r3.E
            if (r0 == 0) goto L12
            return
        L12:
            X.0nSR r2 = r3.f3326m
            if (r2 == 0) goto L2c
            boolean r0 = r3.B
            if (r0 != 0) goto L2d
            java.lang.Object r1 = r4.obj
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L2d
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            if (r0 != 0) goto L2d
            r0 = 1
        L29:
            r2.faceDetectHintView(r0)
        L2c:
            return
        L2d:
            r0 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1439550nSI.handleMsg(android.os.Message):void");
    }

    @Override // X.InterfaceC2381661I4z
    public final void of(ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        String str;
        if (effectInstanceType == ILiveEffectComposerManager.EffectInstanceType.RENDER_FILTER) {
            str = "effect_interact_gift";
        } else {
            str = "effect_interact_gift_special";
        }
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = LiveEffectContext.LJIIIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(M);
        sb.append("_finishPlayStickerGift");
        iLiveEffectComposerManagerLIZ.removeCurrentPanelSticker(str, StringBuilderCache.release(sb));
    }

    public void onEvent(C07BT c07bt) {
        if (this.g != null && LiveEffectSettings.LIVE_EFFECT_ENABLE_PERMEATE_STICKER_STRATEGY_UPGRADE.getValue().booleanValue()) {
            this.I = this.g.D;
            new C1903507Qw(this).onClick(this.contentView);
        }
    }

    public void onEvent(CampaignStickerUpdateEvent campaignStickerUpdateEvent) {
        if (this.g != null && LiveEffectSettings.LIVE_ANCHOR_PREVIEW_ENABLE_CAMPAIGN_EFFECT_INSERT.getValue().booleanValue()) {
            C1431480nFH c1431480nFH = this.g.l;
            LiveStickerDialog liveStickerDialog = c1431480nFH.LIZJ;
            if (liveStickerDialog != null) {
                liveStickerDialog.updateCampaignSticker();
            }
            StickerDataViewModel stickerDataViewModel = (StickerDataViewModel) C1431410nFA.LIZ(c1431480nFH.LIZ, StickerDataViewModel.class);
            if (stickerDataViewModel != null) {
                stickerDataViewModel.bl1();
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        String str;
        ImageModel imageModel;
        List<String> list;
        if (iMessage instanceof PropsBgImgMessage) {
            PropsBgImgMessage propsBgImgMessage = (PropsBgImgMessage) iMessage;
            Integer num = propsBgImgMessage.a;
            if (num != null && num.intValue() == 1) {
                String str2 = propsBgImgMessage.b;
                if (str2 != null) {
                    ToastUtil.centerToast(str2);
                }
                PropsBGData propsBGData = propsBgImgMessage.c;
                if (propsBGData != null && (imageModel = propsBGData.c) != null && (list = imageModel.mUrls) != null && list.size() > 0) {
                    str = propsBgImgMessage.c.c.mUrls.get(0);
                } else {
                    str = "";
                }
                String str3 = M;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set url to pixelLoopStickerHelper : ");
                sb.append(str);
                ALogger.d(str3, StringBuilderCache.release(sb));
                return;
            }
            String str4 = propsBgImgMessage.b;
            if (str4 == null) {
                return;
            }
            ToastUtil.centerToast(str4);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0nSK] */
    public C1439550nSI(C0QK6 c0qk6) {
        CaptureImageUploadController captureImageUploadController;
        C637700Ot3 c637700Ot3LIZ;
        C637880OtL c637880OtLLIZLLL;
        super(null, c0qk6.j.j.getLiveStream());
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "NewVideoWidget2_<init>_mHandler");
        this.q = weakHandler;
        this.f3327t = new C1798406uJ(this);
        this.B = false;
        this.C = new MessageCenter.Listener() { // from class: X.0nSK
            @Override // com.bef.effectsdk.message.MessageCenter.Listener
            public final void onMessageReceived(int i, int i2, int i3, String str) {
                String str2 = C1439550nSI.M;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMessageReceived messageType: ");
                sb.append(i);
                sb.append(", arg1: ");
                sb.append(i2);
                sb.append(", arg2: ");
                sb.append(i3);
                sb.append(", arg3: ");
                sb.append(str);
                ALogger.e(str2, StringBuilderCache.release(sb));
            }
        };
        if (C631800OjX.LIZ.getValue().LIZJ()) {
            captureImageUploadController = new C631780OjV();
        } else {
            captureImageUploadController = new CaptureImageUploadController();
        }
        this.D = captureImageUploadController;
        this.E = false;
        this.F = false;
        this.G = new ArrayList();
        this.H = null;
        this.I = null;
        this.f3325J = new CompositeDisposable();
        this.K = new AObjectS167S0100000_30(this, 31);
        this.h = c0qk6;
        this.n = new StreamUrlExtra();
        InterfaceC639050OvE interfaceC639050OvE = c0qk6.j.j;
        if (interfaceC639050OvE != null) {
            c637700Ot3LIZ = interfaceC639050OvE.LIZ();
        } else {
            c637700Ot3LIZ = null;
        }
        this.i = c637700Ot3LIZ;
        InterfaceC639050OvE interfaceC639050OvE2 = c0qk6.j.j;
        if (interfaceC639050OvE2 != null) {
            c637880OtLLIZLLL = interfaceC639050OvE2.LIZLLL();
        } else {
            c637880OtLLIZLLL = null;
        }
        this.j = c637880OtLLIZLLL;
        BroadcastEffectProxyManager broadcastEffectProxyManager = c0qk6.j.c;
        EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxyLIZJ = broadcastEffectProxyManager != null ? broadcastEffectProxyManager.LIZJ() : null;
        Intrinsics.checkNotNull(effectLiveBroadcastActivityProxyLIZJ);
        this.g = effectLiveBroadcastActivityProxyLIZJ;
    }

    public void onEvent(final ChangeStickerEvent changeStickerEvent) {
        if (this.g != null) {
            if (C1424180n3V.LIZ.getValue().LIZIZ() && changeStickerEvent.getPanel().equals(C1431860nFt.LIZLLL)) {
                if (changeStickerEvent.getUse()) {
                    this.z.LIZ(changeStickerEvent.getEffect().getEffect_id(), new InterfaceC1439670nSU() { // from class: X.0nR2
                        @Override // X.InterfaceC1439670nSU
                        public final void onFailure() {
                            ChangeStickerListener listener = changeStickerEvent.getListener();
                            if (listener != null) {
                                listener.onResult(false, "特效应用失败，请稍后重试");
                            }
                        }

                        @Override // X.InterfaceC1439670nSU
                        public final void onSuccess() {
                            this.LIZIZ.vh(changeStickerEvent, InteractToolStatus.START);
                            C1439550nSI c1439550nSI = this.LIZIZ;
                            ChangeStickerEvent changeStickerEvent2 = changeStickerEvent;
                            c1439550nSI.g.LIZIZ(changeStickerEvent2.getPanel(), changeStickerEvent2.getEffect(), changeStickerEvent2.getUse(), changeStickerEvent2.getListener(), new C1438740nQz(c1439550nSI, changeStickerEvent2));
                        }
                    });
                    return;
                } else {
                    vh(changeStickerEvent, InteractToolStatus.END);
                    this.g.LIZIZ(changeStickerEvent.getPanel(), changeStickerEvent.getEffect(), changeStickerEvent.getUse(), changeStickerEvent.getListener(), new C1438740nQz(this, changeStickerEvent));
                    return;
                }
            }
            this.g.LIZIZ(changeStickerEvent.getPanel(), changeStickerEvent.getEffect(), changeStickerEvent.getUse(), changeStickerEvent.getListener(), new InterfaceC1433480nIV() { // from class: X.0nR5
                @Override // X.InterfaceC1433480nIV
                public final void LIZ(C1433360nIJ c1433360nIJ) {
                    C1439550nSI c1439550nSI = this.LIZ;
                    c1439550nSI.getClass();
                    C0BVD c0bvdLIZ = C0BVD.LIZ();
                    Context context = c1439550nSI.getContext();
                    c0bvdLIZ.getClass();
                    LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
                    builder.LIZ.LJIIJJI = false;
                    builder.LJFF(R.string.__res_0x7f11918b);
                    builder.LIZIZ(0, R.string.__res_0x7f11918d, new ACListenerS554S0100000_30(c1433360nIJ, 26));
                    builder.LIZIZ(1, R.string.__res_0x7f119184, new ACListenerS554S0100000_30(c1433360nIJ, 27));
                    builder.LIZLLL(0, true);
                    builder.LJII();
                }
            });
        }
    }

    public final void wh(InsertStickerInfo insertStickerInfo) {
        boolean z;
        if (this.v != null && this.dataCenter != null) {
            InterfaceC701040RVb interfaceC701040RVb = new InterfaceC701040RVb() { // from class: X.0nPb
                @Override // X.InterfaceC701040RVb
                public final void LIZ(String str) {
                }

                @Override // X.InterfaceC701040RVb
                public final void LIZJ(String str) {
                    FrameLayout frameLayout = this.LIZ.u;
                    if (frameLayout != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout, null);
                    }
                }

                @Override // X.InterfaceC701040RVb
                public final void onTabChanged(String str) {
                    C1439550nSI c1439550nSI = this.LIZ;
                    c1439550nSI.getClass();
                    HashMap map = new HashMap();
                    map.put("tab", str);
                    ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                    map.put("room_id", String.valueOf(c1439550nSI.Kg()));
                    C274780Aj3 c274780Aj3 = new C274780Aj3();
                    c274780Aj3.LIZ = "live_take";
                    c274780Aj3.LJFF = "click";
                    c274780Aj3.LIZIZ = "live_take_detail";
                    iLiveLoggerLIZLLL.sendLog("pm_live_sticker_tab_change", map, c274780Aj3, Room.class);
                }

                @Override // X.InterfaceC701040RVb
                public final void LIZIZ(Sticker sticker) {
                    LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                    List<String> list = LiveEffectContext.LJII;
                    if (C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().getCurrentSticker(C1431860nFt.LIZJ).contains(sticker)) {
                        ALogger.w(C1439550nSI.M, "onStickerChosen: same sticker, skip");
                        return;
                    }
                    HashMap map = new HashMap();
                    map.put("id", String.valueOf(sticker.getId()));
                    map.put("name", sticker.getName());
                    ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onModuleStart("sticker", map);
                    C1434660nKP.LJII(sticker);
                    this.LIZ.dataCenter.lambda$put$1("cmd_sticker_tip", sticker.getHint());
                    if (sticker.getTags() != null) {
                        sticker.getTags().contains("background_photo_for_live");
                    }
                    C04YG c04yg = RoomContext.R9;
                    DataCenter dataCenter = this.LIZ.dataCenter;
                    c04yg.getClass();
                    RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
                    if (roomContextLIZ != null) {
                        roomContextLIZ.Rm1().setValue(Boolean.FALSE);
                    }
                }

                @Override // X.InterfaceC701040RVb
                public final void LIZLLL(Sticker sticker) {
                    ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onModuleStop("sticker");
                    this.LIZ.dataCenter.lambda$put$1("cmd_sticker_tip", "");
                    LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                    List<String> list = LiveEffectContext.LJII;
                    ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ();
                    String str = C1431860nFt.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1439550nSI.M);
                    sb.append("_onStickerCancel");
                    iLiveEffectComposerManagerLIZ.removeCurrentPanelSticker(str, StringBuilderCache.release(sb));
                    C04YG c04yg = RoomContext.R9;
                    DataCenter dataCenter = this.LIZ.dataCenter;
                    c04yg.getClass();
                    RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
                    if (roomContextLIZ != null) {
                        roomContextLIZ.Rm1().setValue(Boolean.FALSE);
                    }
                    if (sticker.getEffect() != null && !TextUtils.isEmpty(sticker.getEffect().getPanel())) {
                        sticker.getEffect().getPanel();
                    }
                    new Sticker().setStickerPanel(str);
                    this.LIZ.dataCenter.lambda$put$1("cmd_sticker_is_selected", new C1534805st(new Sticker()));
                }
            };
            if (this.g != null) {
                if (insertStickerInfo != null && insertStickerInfo.LJI) {
                    z = true;
                } else {
                    z = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy = this.g;
                int scene = getScene();
                HashMap map = new HashMap();
                if (this.o != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.o.getRoomId());
                    sb.append("");
                    map.put("room_id", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.o.getAnchorId());
                    sb2.append("");
                    map.put("anchor_id", StringBuilderCache.release(sb2));
                }
                effectLiveBroadcastActivityProxy.LJI(interfaceC701040RVb, scene, map, boolValueOf.booleanValue(), new InterfaceC1431790nFm() { // from class: X.0mm3
                    @Override // X.InterfaceC1431790nFm
                    public final void LLIIII(Context context, String str) {
                        ((IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class)).handle(context, str);
                    }
                });
                IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
                if (iMessageManager != null) {
                    iMessageManager.addMessageListener(MessageType.PROPS_BG_IMAGE_MESSAGE.getIntType(), this);
                    ALogger.d(M, "add message listener successful.");
                }
                this.g.LJIILLIIL(true, getScene(), insertStickerInfo);
            }
        }
    }

    public final void xh(boolean z) {
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && !z) {
            for (int iIntValue = ((Integer) iFeatureService.getFeatureManager().getFeature("capture_image_start_count", 0)).intValue(); iIntValue > 0; iIntValue--) {
                this.D.LJII();
            }
            iFeatureService.getFeatureManager().removeFeature("capture_image_start_count");
            return;
        }
        LiveMode liveMode = (LiveMode) this.dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
        if (iAiService != null && iAiService.enableAnchorContentDetect(liveMode)) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.dataCenter;
            long jKg = Kg();
            c04yg.getClass();
            if (!C04YG.LIZ(jKg, dataCenter).bl1().getValue().booleanValue() && z) {
                this.D.LJI(this.b, Kg());
                if (iFeatureService != null) {
                    iFeatureService.getFeatureManager().LJIILL("capture_image_start_count", Integer.valueOf(((Integer) iFeatureService.getFeatureManager().getFeature("capture_image_start_count", 0)).intValue() + 1), FeatureType.DYNAMIC);
                    return;
                }
                return;
            }
            return;
        }
        ALogger.w(M, "anchor content detector disabled");
    }

    @Override // X.C0QKN
    public final void LJJLIIIJJIZ(C0PH9 c0ph9) {
        String idStr;
        Room roomLIZ = c0ph9.LIZ();
        this.F = true;
        uh(LiveEvent.class);
        uh(OpenStickerEventKt.class);
        uh(C1430660nDx.class);
        uh(C672490QJg.class);
        uh(CampaignStickerUpdateEvent.class);
        uh(ChangeStickerEvent.class);
        uh(C07BT.class);
        uh(C672500QJh.class);
        if (Jg()) {
            ALogger.i("NewVideoWidget2", "createEffectManager");
            this.k = new C2381611I4u(this);
            this.l = new C1439710nSY(this);
            if (C672450QJc.LIZ.getValue().intValue() == 2) {
                C2381611I4u c2381611I4u = this.k;
                if (c2381611I4u != null) {
                    c2381611I4u.LJJI();
                }
                C1439710nSY c1439710nSY = this.l;
                if (c1439710nSY != null) {
                    c1439710nSY.LJ();
                }
            }
        }
        this.dataCenter.lambda$put$1("data_sticker_message_manager", this.k);
        this.o = roomLIZ;
        this.dataCenter.observe("data_broadcast_pause_state", this);
        if (C06GQ.LIZ.getValue().LIZ()) {
            this.dataCenter.observe("data_switch_camera_view", this);
        }
        if (((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal() != null) {
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().LJI(this.K);
        }
        th();
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.dataCenter;
        long jKg = Kg();
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(jKg, dataCenter);
        if (roomContextLIZ != null) {
            roomContextLIZ.cm1().onValueChanged().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(this, 224));
        }
        this.dataCenter.lambda$put$1("data_broadcast_preview_surface_view", new WeakReference(this.e));
        RoomContext roomContextLIZ2 = C04YG.LIZ(Kg(), this.dataCenter);
        roomContextLIZ2.Um1().setValue(new WeakReference<>(this.e));
        this.w = roomContextLIZ2.bl1().onValueChanged().subscribe(new AConsumerS117S0100000_30(this, 223));
        if (this.b != null) {
            if (this.x == null) {
                this.x = new C1423900n33();
            }
            C1423900n33 c1423900n33 = this.x;
            InterfaceC639450Ovs interfaceC639450Ovs = this.b;
            Room room = this.o;
            if (room != null && room.getOwner() != null) {
                idStr = this.o.getOwner().getIdStr();
            } else {
                idStr = "";
            }
            c1423900n33.LIZLLL(interfaceC639450Ovs, this, idStr);
        } else {
            ALogger.e(M, "CupRecognitionManager init fail,mLiveStream is null or  filterMgr is null");
        }
        ArrayList<C672470QJe> arrayListLIZIZ = this.j.LIZIZ();
        this.G = arrayListLIZIZ;
        if (!arrayListLIZIZ.isEmpty()) {
            for (C672470QJe c672470QJe : this.G) {
                Lg(c672470QJe.LIZ, c672470QJe.LIZIZ, c672470QJe.LIZJ, c672470QJe.LIZLLL);
            }
            this.G.clear();
        }
        this.L = new InterfaceC637860OtJ() { // from class: X.0nSP
            @Override // X.InterfaceC637860OtJ
            public final void onMessageReceived(int i, int i2, int i3, String str) {
                this.LIZ.Lg(i, i2, i3, str);
            }
        };
        this.j.LIZ((InterfaceC637860OtJ) C02OF.LIZ(this.L));
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().LLZLI(new InterfaceC1435890nMO() { // from class: X.0nPd
            @Override // X.InterfaceC1435890nMO
            public final void beforeAdd(String str, Sticker sticker) {
            }

            public final boolean LIZ(String str, Map map) {
                if (map.containsKey(str) && ((Map) map.get(str)).size() > 0) {
                    this.a.r = true;
                    if (((ILiveSDKService) ServiceManager.getService(ILiveSDKService.class)).hostStickerViewService() == null) {
                        this.a.dataCenter.lambda$put$1("cmd_sticker_is_selected", new C1534805st((Sticker) ((Map) map.get(str)).values().iterator().next()));
                    }
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1435890nMO
            public final void onChange(boolean z, String str, Sticker sticker) {
                LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type2 = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                List<String> list2 = LiveEffectContext.LJII;
                Map<String, Map<String, Sticker>> currentSticker = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type2).LIZ().getCurrentSticker();
                if (currentSticker != null) {
                    String str2 = C1431860nFt.LIZJ;
                    if (!LIZ(str2, currentSticker) && !LIZ(C1431860nFt.LIZLLL, currentSticker)) {
                        C04YG c04yg2 = RoomContext.R9;
                        DataCenter dataCenter2 = this.a.dataCenter;
                        c04yg2.getClass();
                        RoomContext roomContextLIZ3 = C04YG.LIZ(0L, dataCenter2);
                        if (roomContextLIZ3 == null || !roomContextLIZ3.Rm1().getValue().booleanValue() || !LIZ(C1431860nFt.LJI, currentSticker)) {
                            this.a.r = false;
                            if (((ILiveSDKService) ServiceManager.getService(ILiveSDKService.class)).hostStickerViewService() == null) {
                                Sticker sticker2 = new Sticker();
                                sticker2.setStickerPanel(str2);
                                this.a.dataCenter.lambda$put$1("cmd_sticker_is_selected", new C1534805st(sticker2));
                            }
                            QmiHandler.removeMessages2(this.a.q, 101);
                            InterfaceC1439640nSR interfaceC1439640nSR = this.a.f3326m;
                            if (interfaceC1439640nSR != null) {
                                interfaceC1439640nSR.faceDetectHintView(false);
                            }
                        }
                    }
                }
                if (C1431860nFt.LIZJ.equals(str)) {
                    if (sticker != null) {
                        C1439550nSI c1439550nSI = this.a;
                        c1439550nSI.getClass();
                        if (LivePluginProperties.PREVIEW_HAS_SELECTED_STICKER.LIZ().booleanValue() && !c1439550nSI.A && c1439550nSI.u != null) {
                            c1439550nSI.A = true;
                            c1439550nSI.dataCenter.lambda$put$1("cmd_sticker_is_selected", new C1534805st(sticker));
                        }
                    } else {
                        return;
                    }
                } else if (sticker == null) {
                    return;
                }
                if (sticker.getReviewOriginalFrame()) {
                    if (z) {
                        C1439550nSI c1439550nSI2 = this.a;
                        c1439550nSI2.D.LJI(c1439550nSI2.b, c1439550nSI2.Kg());
                    } else {
                        this.a.D.LJII();
                    }
                }
            }
        });
        C631790OjW value = C631800OjX.LIZ.getValue();
        if (value.LIZJ() && value.LIZLLL() && !C442650HHg.LIZIZ()) {
            Ig(true);
        } else {
            xh(true);
        }
    }

    public void onEvent(LiveEvent liveEvent) {
        String string;
        int action = liveEvent.getAction();
        String str = M;
        if (action != 2) {
            if (action != 28) {
                if (action != 70) {
                    if (action != 21) {
                        if (action == 22) {
                            PluginProperty<Boolean> pluginProperty = LivePluginProperties.KEY_LIVE_CAMERA_MIRROR;
                            boolean z = !pluginProperty.LIZ().booleanValue();
                            Boolean boolValueOf = Boolean.valueOf(z);
                            pluginProperty.getClass();
                            C289910BHu.LJ(pluginProperty, boolValueOf);
                            C0QCS c0qcs = this.i;
                            if (c0qcs != null) {
                                c0qcs.Nh();
                            }
                            Context context = this.context;
                            if (z) {
                                string = context.getResources().getString(R.string.__res_0x7f11a464);
                            } else {
                                string = context.getResources().getString(R.string.__res_0x7f11a465);
                            }
                            C1478810oTc.LIZIZ(context, string);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Reverse Mirror, CAMERA_MIRROR: ");
                            sb.append(z);
                            ALogger.d(str, StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy = this.g;
                    if (effectLiveBroadcastActivityProxy == null) {
                        return;
                    }
                    effectLiveBroadcastActivityProxy.LJIILLIIL(false, getScene(), null);
                    return;
                }
                C0QCS c0qcs2 = this.i;
                if (c0qcs2 != null) {
                    c0qcs2.c();
                }
                ALogger.d(str, "change to landscape");
                return;
            }
            List<Sticker> currentSticker = LiveEffectContext.LJIIIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(C1431860nFt.LIZJ);
            if (isViewValid() && !currentSticker.isEmpty() && currentSticker.get(0).getGame()) {
                ToastUtil.centerToast(R.string.__res_0x7f11a15e);
                return;
            }
            EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy2 = this.g;
            if (effectLiveBroadcastActivityProxy2 == null) {
                return;
            }
            effectLiveBroadcastActivityProxy2.LJIILJJIL();
            return;
        }
        C0QCS c0qcs3 = this.i;
        if (c0qcs3 != null) {
            c0qcs3.switchCamera();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Switch Camera, CAMERA_MIRROR: ");
        PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.KEY_LIVE_CAMERA_MIRROR;
        sb2.append(pluginProperty2);
        ALogger.d(str, StringBuilderCache.release(sb2));
        Boolean bool = Boolean.FALSE;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, bool);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1439550nSI.onChanged(java.lang.Object):void");
    }

    @Override // X.InterfaceC672440QJb
    public final void w51(FrameLayout frameLayout, FragmentManager fragmentManager) {
        this.u = frameLayout;
        this.v = fragmentManager;
    }

    @Override // X.C15B6
    public final boolean LLLJ(Effect effect, String str) {
        if (effect.getTags() != null && effect.getTags().contains("filtered_by_room_live")) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2381661I4z
    public final void P4(Sticker sticker, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        String str;
        if (effectInstanceType == ILiveEffectComposerManager.EffectInstanceType.RENDER_FILTER) {
            str = "effect_interact_gift";
        } else {
            str = "effect_interact_gift_special";
        }
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        List<String> list = LiveEffectContext.LJII;
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(M);
        sb.append("_startPlayStickerGift");
        iLiveEffectComposerManagerLIZ.LLLZZIL(str, sticker, StringBuilderCache.release(sb), null, null, effectInstanceType);
    }

    @Override // X.InterfaceC2381661I4z
    public final void V9(Sticker sticker, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        List<String> list = LiveEffectContext.LJII;
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(M);
        sb.append("_startPlayStickerGift");
        iLiveEffectComposerManagerLIZ.LLLZZIL("effect_interact_gift_pk_env", sticker, StringBuilderCache.release(sb), null, null, effectInstanceType);
    }

    @Override // X.InterfaceC2381661I4z
    public final void Zd(Sticker sticker, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        String str;
        if (effectInstanceType == ILiveEffectComposerManager.EffectInstanceType.RENDER_FILTER) {
            str = "effect_interact_gift";
        } else {
            str = "effect_gift";
        }
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        List<String> list = LiveEffectContext.LJII;
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(M);
        sb.append("_startPlayStickerGift");
        iLiveEffectComposerManagerLIZ.LLLZZIL(str, sticker, StringBuilderCache.release(sb), null, null, effectInstanceType);
    }

    public final void vh(ChangeStickerEvent changeStickerEvent, InteractToolStatus interactToolStatus) {
        String string;
        boolean z = changeStickerEvent.LJ.getBoolean("extra_key_enable_debug_mode", false);
        String string2 = changeStickerEvent.LJ.getString("extra_key_debug_schema_url", "");
        Bundle bundle = changeStickerEvent.LJ;
        if (bundle != null) {
            string = bundle.getString("challenge_id");
        } else {
            string = null;
        }
        RxBus.LIZJ().LIZ(new C1430550nDm(new C1430560nDn(C1434660nKP.LIZIZ(changeStickerEvent.getEffect()), string, new C1424860n4b(z, string2)), interactToolStatus));
    }

    @Override // X.InterfaceC316240CLb
    public final void LJZL(boolean z, String str) {
        InterfaceC639450Ovs interfaceC639450Ovs = this.b;
        if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs)) {
            Object[] objArr = {Boolean.valueOf(z), str};
            if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/String;)V");
                extraInfo.setHashTokenValue(-1699406755);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200014, "com/bytedance/android/live/pushstream/ILiveStream", "setAudioMute", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        interfaceC639450Ovs.LJZL(z, str);
    }

    @Override // X.InterfaceC2381661I4z
    public final void R4(ILiveEffectComposerManager.EffectInstanceType effectInstanceType, Sticker sticker) {
        String str;
        if (effectInstanceType == ILiveEffectComposerManager.EffectInstanceType.RENDER_FILTER) {
            str = "effect_interact_gift";
        } else {
            str = "effect_gift";
        }
        String str2 = M;
        if (sticker != null) {
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = LiveEffectContext.LJIIIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append("_finishPlayStickerGift");
            iLiveEffectComposerManagerLIZ.removeCurrentSticker(str, sticker, StringBuilderCache.release(sb));
            return;
        }
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ2 = LiveEffectContext.LJIIIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str2);
        sb2.append("_finishPlayStickerGift");
        iLiveEffectComposerManagerLIZ2.removeCurrentPanelSticker(str, StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC2381661I4z
    public final void LLJILLL(C638600OuV c638600OuV, ILiveEffectComposerManager.EffectInstanceType effectInstanceType, String str) {
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().LLJILLL(c638600OuV, effectInstanceType, str);
    }

    public final void Lg(int i, int i2, int i3, String str) {
        C2381611I4u c2381611I4u;
        if (!this.F) {
            this.G.add(new C672470QJe(i, i2, i3, str));
            return;
        }
        if (i == 48) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_effect_start", Boolean.TRUE);
                LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                List<String> list = LiveEffectContext.LJII;
                C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJII().LIZIZ().LIZ();
                this.g.getClass();
                C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJII().sendLog("live_gesture_use_success", new HashMap<>());
            }
        } else if (i == 55) {
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("cmd_magic_gesture_active", str);
            }
        } else if (i == 56) {
            C1423900n33 c1423900n33 = this.x;
            if (c1423900n33 != null) {
                c1423900n33.LJ(i, str);
            }
        } else if (i == 57 && i2 == 0 && i3 == 0 && str.equals("Reset_Gift_Timer") && (c2381611I4u = this.k) != null) {
            c2381611I4u.LJIJJ();
        }
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type2 = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        List<String> list2 = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type2).LIZ().LLLLLIL(new C638600OuV(i, i2, i3, str), ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
    }
}
