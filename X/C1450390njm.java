package X;

import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.camera.CameraDirtyCheckController;
import com.bytedance.android.live.broadcast.utils.PauseCountdownHelper;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.event.ReleaseSensitivePermissionEvent;
import com.bytedance.android.live.effect.soundeffect.SoundRepelContext;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.android.livehostapi.business.depend.livead.IMiddlewareLiveMiniAppService;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.crash.LiveAnchorCrashObserver;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.utils.AnchorFansGroupUtil;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.broadcast.IBroadCastVideoFloatWindowCallback;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0njm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1450390njm extends AbstractC304870BqU implements Observer<KVData>, InterfaceC1450560nk3 {
    public InterfaceC1450430njq A;
    public CameraDirtyCheckController B;
    public String G;
    public long b;
    public boolean c;
    public boolean d;
    public boolean e;
    public C1450400njn f;
    public final WeakHandler g;
    public final InterfaceC1450420njp h;
    public final PauseCountdownHelper i;
    public final InterfaceC304790BqM j;
    public final InterfaceC15942065x k;
    public final InterfaceC1447900nfl l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1450130njM f3343m;
    public C1450580nk5 n;
    public C1450590nk6 o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final InterfaceC1450270nja s;

    /* renamed from: t, reason: collision with root package name */
    public Room f3344t;
    public final RoomContext u;
    public Disposable v;
    public boolean w;
    public boolean x;
    public LiveAnchorCrashObserver y;
    public C1450460njt z;
    public final C1440000nT1 C = new InterfaceC1435890nMO() { // from class: X.0nT1
        @Override // X.InterfaceC1435890nMO
        public final void beforeAdd(String str, Sticker sticker) {
        }

        @Override // X.InterfaceC1435890nMO
        public final void onChange(boolean z, String str, Sticker sticker) {
            String str2;
            String str3 = C1431860nFt.LIZJ;
            if (str3.equals(str)) {
                Map<String, Object> extra = this.a.f3343m.getExtra();
                if (z) {
                    if (sticker != null) {
                        extra.put("current_sticker_id", Long.valueOf(sticker.getId()));
                    }
                } else {
                    extra.remove("current_sticker_id");
                }
            }
            this.a.getClass();
            if (str.equals(str3)) {
                str2 = "last_sticker_id";
            } else if (str.equals(C1431860nFt.LIZ)) {
                str2 = "last_filter_id";
            } else if (str.equals(C1431860nFt.LJIIJ)) {
                str2 = "last_makeups_id";
            } else if (!str.equals(C1431860nFt.LIZIZ) && !str.equals("magicGestureActivity")) {
                if (!str.equals("effect_gift")) {
                    str2 = "";
                } else {
                    str2 = "last_effect_gift_id";
                }
            } else {
                str2 = "last_gesture_sticker_id";
            }
            if (!str2.isEmpty() && sticker != null) {
                if (z) {
                    C1450390njm c1450390njm = this.a;
                    String strValueOf = String.valueOf(sticker.getId());
                    LiveAnchorCrashObserver liveAnchorCrashObserver = c1450390njm.y;
                    if (liveAnchorCrashObserver != null) {
                        try {
                            liveAnchorCrashObserver.LIZIZ(str2, strValueOf);
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ref1.liv132", "unptag", "java/lang/Exception", ProfileManager.VERSION);
                            ALogger.e("LiveCrashTag", "update sticker id error");
                            return;
                        }
                    }
                    return;
                }
                LiveAnchorCrashObserver liveAnchorCrashObserver2 = this.a.y;
                if (liveAnchorCrashObserver2 != null) {
                    try {
                        liveAnchorCrashObserver2.LIZIZ(str2, "");
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.ref1.liv132", "unptag", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("LiveCrashTag", "update sticker id error");
                    }
                }
            }
        }
    };
    public final Queue<KVData> D = new LinkedList();
    public final CompositeDisposable E = new CompositeDisposable();
    public Disposable F = null;
    public boolean H = false;

    public static void Jg(InterfaceC639450Ovs interfaceC639450Ovs, boolean z) {
        if (HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs)) {
            interfaceC639450Ovs.LJZL(z, "live stream sensitive permission_event");
            return;
        }
        Object[] objArr = {Boolean.valueOf(z), "live stream sensitive permission_event"};
        if (HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.LJZL(z, "live stream sensitive permission_event");
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/String;)V");
        extraInfo.setHashTokenValue(-1384422112);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200014, "com/bytedance/android/live/pushstream/ILiveStream", "setAudioMute", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.LJZL(z, "live stream sensitive permission_event");
    }

    @Override // X.AbstractC304870BqU, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0njo] */
    public final void Kg() {
        if (this.A != null || this.dataCenter == null) {
            return;
        }
        C1457610nvQ c1457610nvQLIZIZ = this.h.LIZIZ(this.f3344t, ((C1450070njG) this.j).vG(), this.context, new IBroadCastVideoFloatWindowCallback() { // from class: X.0njo
            @Override // com.bytedance.android.livesdkapi.depend.model.broadcast.IBroadCastVideoFloatWindowCallback
            public final void onFloatWindowError() {
                C1450390njm c1450390njm = this.LIZ;
                if (c1450390njm.e) {
                    if (((C1450070njG) c1450390njm.j).vG() != null) {
                        ((C1450070njG) this.LIZ.j).vG().pause("float window live pause");
                        C944660aa5 c944660aa5LIZIZ = NewBroadcastMonitor.LIZIZ(NewBroadcastMonitor.SERVICE.SERVICE_PAUSE_LIVE_STREAM);
                        c944660aa5LIZIZ.LIZJ("onFloatWindowError");
                        c944660aa5LIZIZ.LJIIIIZZ("onFloatWindowError", "status_msg");
                        c944660aa5LIZIZ.LIZ().LIZ();
                    }
                    InterfaceC1450130njM interfaceC1450130njM = this.LIZ.f3343m;
                    if (interfaceC1450130njM != null) {
                        interfaceC1450130njM.onPause("float window error");
                    }
                }
            }
        }, this.dataCenter);
        this.A = c1457610nvQLIZIZ;
        c1457610nvQLIZIZ.LJFF();
    }

    public final void vh() {
        this.w = true;
        InterfaceC1450430njq interfaceC1450430njq = this.A;
        if (interfaceC1450430njq != null && this.e) {
            interfaceC1450430njq.LIZ();
            ALogger.i("LiveStreamManager", "setIsLiveFinished");
        }
        CameraDirtyCheckController cameraDirtyCheckController = this.B;
        if (cameraDirtyCheckController != null) {
            Disposable disposable = cameraDirtyCheckController.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = cameraDirtyCheckController.LJFF;
            if (disposable2 != null) {
                disposable2.dispose();
            }
        }
    }

    public final void Ig() {
        InterfaceC1450130njM interfaceC1450130njM;
        if (((C1450070njG) this.j).vG() != null && ((C1450070njG) this.j).vG().getStatus().LIZ() && !this.d) {
            this.q = false;
            InterfaceC1450420njp interfaceC1450420njp = this.h;
            if ((interfaceC1450420njp == null || !interfaceC1450420njp.broadcastFloatWindowManager().LIZIZ(this.f3344t)) && !((IInteractService) ServiceManager.getService(IInteractService.class)).enableCaptureAudioOnBackground(true) && !this.H) {
                ((C1450070njG) this.j).vG().pause("live pause");
                this.r = false;
                C944660aa5 c944660aa5LIZIZ = NewBroadcastMonitor.LIZIZ(NewBroadcastMonitor.SERVICE.SERVICE_PAUSE_LIVE_STREAM);
                c944660aa5LIZIZ.LIZJ("enterBackground");
                c944660aa5LIZIZ.LJIIIIZZ("enterBackground", "status_msg");
                c944660aa5LIZIZ.LIZ().LIZ();
                if (!this.d && (interfaceC1450130njM = this.f3343m) != null) {
                    interfaceC1450130njM.onPause("");
                    return;
                }
                return;
            }
            this.q = true;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        InterfaceC1450130njM interfaceC1450130njM;
        super.onStop();
        ALogger.i("LiveStreamManager", "onstop");
        if (this.H && !this.e) {
            this.p = false;
            this.H = false;
            Lg("viewDisappear_stop");
        }
        if (this.w) {
            return;
        }
        if ((((C1450070njG) this.j).vG() == null || ((C1450070njG) this.j).vG().getStatus().LIZ == 3) && !this.d && (interfaceC1450130njM = this.f3343m) != null) {
            interfaceC1450130njM.onPause("");
        }
    }

    @Override // X.AbstractC304870BqU, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        CameraDirtyCheckController cameraDirtyCheckController;
        super.onCreate();
        this.F = RxBus.LIZJ().LIZIZ(ReleaseSensitivePermissionEvent.class).subscribe(new AConsumerS117S0100000_30(this, 139));
        this.E.add(RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS117S0100000_30(this, 142)));
        this.E.add(RxBus.LIZJ().LIZIZ(C1530605sD.class).subscribe(new AConsumerS117S0100000_30(this, 142)));
        C1450460njt c1450460njt = new C1450460njt(this.f3344t.getStreamType());
        this.z = c1450460njt;
        Context context = getContext();
        C1450540nk1 c1450540nk1 = new C1450540nk1(this);
        Intrinsics.checkNotNullParameter(context, "context");
        if (c1450460njt.LJFF.LIZJ() && (context instanceof FragmentActivity)) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            if (supportFragmentManager != null) {
                supportFragmentManager.registerFragmentLifecycleCallbacks(c1450460njt.LJII, false);
            }
            c1450460njt.LIZIZ = new WeakReference<>(context);
            c1450460njt.LIZJ = c1450540nk1;
        }
        if (this.f3344t != null && this.dataCenter != null && ((C1450070njG) this.j).vG() != null) {
            Room room = this.f3344t;
            InterfaceC639450Ovs liveStream = ((C1450070njG) this.j).vG();
            Intrinsics.checkNotNullParameter(room, "room");
            Intrinsics.checkNotNullParameter(liveStream, "liveStream");
            if (!C1450520njz.LIZ.getValue().LIZ() || (room.getStreamType() != LiveMode.VIDEO && room.getStreamType() != LiveMode.MEDIA)) {
                cameraDirtyCheckController = null;
            } else {
                cameraDirtyCheckController = new CameraDirtyCheckController(liveStream, "live_take_detail");
            }
            this.B = cameraDirtyCheckController;
            if (cameraDirtyCheckController != null) {
                cameraDirtyCheckController.LIZ();
                this.dataCenter.observe("cmd_anchor_broadcast_revese_camera", this);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        super.onDestroy();
        Disposable disposable = this.F;
        if (disposable != null && !disposable.isDisposed()) {
            this.F.dispose();
        }
        this.E.clear();
        if (this.f != null) {
            Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
            C1887107Ko.LIZ().LIZIZ(this.f);
        }
        InterfaceC1450130njM interfaceC1450130njM = this.f3343m;
        if (interfaceC1450130njM != null) {
            interfaceC1450130njM.LIZ();
            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().LLLLZLL(this.C);
        }
        if (((C1450070njG) this.j).vG() != null) {
            ((C1450070njG) this.j).vG().release();
        }
        Disposable disposable2 = this.v;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.E.clear();
        ILivePlayerService iLivePlayerServicePlayerService = LivePlayer.playerService();
        if (iLivePlayerServicePlayerService != null) {
            iLivePlayerServicePlayerService.vqosLogger().resetMark();
        }
        C1450460njt c1450460njt = this.z;
        if (c1450460njt != null && c1450460njt.LJFF.LIZJ()) {
            WeakReference<FragmentActivity> weakReference = c1450460njt.LIZIZ;
            if (weakReference != null && (fragmentActivity = weakReference.get()) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                supportFragmentManager.unregisterFragmentLifecycleCallbacks(c1450460njt.LJII);
            }
            c1450460njt.LIZIZ = null;
            c1450460njt.LIZJ = null;
        }
        InterfaceC1450430njq interfaceC1450430njq = this.A;
        if (interfaceC1450430njq != null) {
            interfaceC1450430njq.onDestroy();
            this.A = null;
        }
        CameraDirtyCheckController cameraDirtyCheckController = this.B;
        if (cameraDirtyCheckController != null) {
            Disposable disposable3 = cameraDirtyCheckController.LJ;
            if (disposable3 != null) {
                disposable3.dispose();
            }
            Disposable disposable4 = cameraDirtyCheckController.LJFF;
            if (disposable4 != null) {
                disposable4.dispose();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b3  */
    @Override // X.AbstractC304870BqU, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() throws java.lang.Exception {
        /*
            r12 = this;
            super.onResume()
            boolean r0 = r12.w
            if (r0 == 0) goto Le
            com.bytedance.common.utility.collection.WeakHandler r1 = r12.g
            r0 = 0
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacksAndMessages2(r1, r0)
            return
        Le:
            java.util.Queue<com.bytedance.ies.sdk.widgets.KVData> r0 = r12.D
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L24
            java.util.Queue<com.bytedance.ies.sdk.widgets.KVData> r0 = r12.D
            java.util.LinkedList r0 = (java.util.LinkedList) r0
            java.lang.Object r0 = r0.poll()
            com.bytedance.ies.sdk.widgets.KVData r0 = (com.bytedance.ies.sdk.widgets.KVData) r0
            r12.onChanged(r0)
            goto Le
        L24:
            boolean r0 = r12.p
            r2 = 1
            if (r0 != 0) goto Lac
            android.content.IntentFilter r3 = new android.content.IntentFilter
            java.lang.String r0 = "android.intent.action.PHONE_STATE"
            r3.<init>(r0)
            X.065x r0 = r12.k
            if (r0 == 0) goto L3d
            X.0nk5 r1 = r12.n
            X.0jtk r0 = (X.C1302810jtk) r0
            com.ss.android.ugc.aweme.live.LiveBroadcastActivity r0 = r0.LIZ
            com.GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(r0, r1, r3)
        L3d:
            X.0BqM r0 = r12.j
            X.0njG r0 = (X.C1450070njG) r0
            X.0Ovs r0 = r0.vG()
            if (r0 == 0) goto L9f
            boolean r0 = r12.d
            if (r0 != 0) goto L9f
            boolean r0 = r12.x
            if (r0 == 0) goto L53
            r0 = 6
            r12.uh(r0)
        L53:
            X.0BqM r0 = r12.j
            X.0njG r0 = (X.C1450070njG) r0
            X.0Ovs r8 = r0.vG()
            r4 = 9200004(0x8c6184, float:1.2891951E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            java.lang.String r1 = "live resume"
            if (r0 != 0) goto Lb3
            java.lang.Object[] r9 = new java.lang.Object[r2]
            r3 = 0
            r9[r3] = r1
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto Lb3
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)V"
            r11.<init>(r3, r0)
            r0 = 649370292(0x26b49ab4, float:1.2531941E-15)
            r11.setHashTokenValue(r0)
            r11.psm = r3
            r5 = 9200004(0x8c6184, float:1.2891951E-38)
            java.lang.String r6 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r7 = "resume"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto Lb3
        L98:
            java.lang.String r1 = "ttlive_resume_live"
            java.lang.String r0 = "viewAppear"
            com.bytedance.android.live.core.monitor.NewBroadcastMonitor.LJIIL(r1, r0)
        L9f:
            boolean r0 = r12.d
            if (r0 != 0) goto Lac
            X.0njM r1 = r12.f3343m
            if (r1 == 0) goto Lac
            java.lang.String r0 = ""
            r1.onResume(r0)
        Lac:
            boolean r0 = r12.x
            if (r0 != 0) goto Lb2
            r12.x = r2
        Lb2:
            return
        Lb3:
            r8.resume(r1)
            goto L98
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1450390njm.onResume():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y8() {
        /*
            r12 = this;
            java.lang.String r0 = "ttlive_stop_live_stream"
            java.lang.String r3 = "LiveStreamManager"
            com.bytedance.android.live.core.monitor.NewBroadcastMonitor.LJIIJJI(r0, r3)
            X.0BqM r0 = r12.j
            X.0njG r0 = (X.C1450070njG) r0
            X.0Ovs r4 = r0.vG()
            r2 = -1297333556(0xffffffffb2ac42cc, float:-2.0053811E-8)
            java.lang.String r1 = "()V"
            r0 = 0
            if (r4 == 0) goto L52
            X.0BqM r4 = r12.j
            X.0njG r4 = (X.C1450070njG) r4
            X.0Ovs r8 = r4.vG()
            r5 = 9200003(0x8c6183, float:1.289195E-38)
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8)
            if (r4 != 0) goto Lce
            java.lang.Object[] r9 = new java.lang.Object[r0]
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8, r9)
            if (r4 != 0) goto Lce
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            r11.<init>(r0, r1)
            r11.setHashTokenValue(r2)
            r11.psm = r0
            r5 = 9200003(0x8c6183, float:1.289195E-38)
            java.lang.String r6 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r7 = "stop"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r4 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r4 = r4.isIntercept()
            if (r4 == 0) goto Lce
        L52:
            com.bytedance.android.livesdkapi.depend.model.live.Room r4 = r12.f3344t
            if (r4 == 0) goto L5c
            boolean r4 = r4.isLiveTypeAudio()
            if (r4 != 0) goto L6a
        L5c:
            X.0QIt r4 = X.C672360QIt.LIZ
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto Laf
        L6a:
            X.0BqM r4 = r12.j
            X.0njG r4 = (X.C1450070njG) r4
            X.0Ovs r4 = r4.vG()
            if (r4 == 0) goto Laf
            X.0BqM r4 = r12.j
            X.0njG r4 = (X.C1450070njG) r4
            X.0Ovs r8 = r4.vG()
            r5 = 9200010(0x8c618a, float:1.289196E-38)
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8)
            if (r4 != 0) goto Lca
            java.lang.Object[] r9 = new java.lang.Object[r0]
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8, r9)
            if (r4 != 0) goto Lca
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            r11.<init>(r0, r1)
            r11.setHashTokenValue(r2)
            r11.psm = r0
            r5 = 9200010(0x8c618a, float:1.289196E-38)
            java.lang.String r6 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r7 = "stopVideoCapture"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto Lca
        Laf:
            X.0BqM r0 = r12.j
            X.0njG r0 = (X.C1450070njG) r0
            X.0Ovs r0 = r0.vG()
            if (r0 == 0) goto Lc4
            X.0BqM r0 = r12.j
            X.0njG r0 = (X.C1450070njG) r0
            X.0Ovs r0 = r0.vG()
            r0.release()
        Lc4:
            java.lang.String r0 = "release livecore after stop"
            com.bytedance.android.live.core.log.ALogger.d(r3, r0)
            return
        Lca:
            r8.stopVideoCapture()
            goto Laf
        Lce:
            r8.stop()
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1450390njm.y8():void");
    }

    @Override // X.AbstractC304870BqU, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        boolean miniAppActivityState;
        boolean z;
        super.onPause();
        ALogger.i("LiveStreamManager", "onPause");
        boolean z2 = false;
        this.H = false;
        if (C1408890meq.LIZ()) {
            InteractGameContext.o.getClass();
            if (InteractGameContext.Companion.LIZ() && (!AnchorFansGroupUtil.LIZ() || AnchorFansGroupUtil.LIZ != AnchorFansGroupUtil.IMManagePageState.STATE_OPEN)) {
                C1450510njy.LIZ("LiveStreamManager can pause");
                HashMap map = new HashMap();
                this.p = false;
                InterfaceC1450420njp interfaceC1450420njp = this.h;
                String str = "false";
                if ((interfaceC1450420njp == null || !interfaceC1450420njp.broadcastFloatWindowManager().LIZIZ(this.f3344t)) && !((IInteractService) ServiceManager.getService(IInteractService.class)).enableCaptureAudioOnBackground(true)) {
                    map.put("checkAudio", "true");
                    this.G = "";
                    InterfaceC1450420njp interfaceC1450420njp2 = this.h;
                    if (interfaceC1450420njp2 != null && interfaceC1450420njp2.LIZJ().LIZIZ(this.f3344t)) {
                        if (this.d) {
                            this.G = "VoluntaryPause";
                        } else if (((C1450070njG) this.j).vG() == null) {
                            this.G = "livestream null";
                        } else {
                            int i = ((C1450070njG) this.j).vG().getStatus().LIZ;
                            if (i != 4 && i != 5) {
                                if (((C1450070njG) this.j).LJJJIL()) {
                                    this.G = "live finished";
                                } else {
                                    DataCenter dataCenter = this.dataCenter;
                                    if (dataCenter != null && ((Integer) dataCenter.get("data_link_state", (String) 0)).intValue() <= 0) {
                                        Kg();
                                        if (this.A.LIZLLL()) {
                                            this.G = "isLockScreen";
                                        } else {
                                            z2 = true;
                                        }
                                    } else {
                                        this.G = "link state";
                                    }
                                }
                            } else {
                                this.G = "not running";
                            }
                        }
                    } else {
                        this.G = "cant show float window";
                    }
                    this.H = z2;
                    if (z2) {
                        str = "true";
                    }
                    map.put("checkFloatWindow", str);
                    if (!this.H) {
                        Lg("viewDisappear_pause");
                    } else {
                        C1450510njy.LIZ("LiveStreamManager cant pause,has video float window");
                    }
                } else {
                    map.put("checkAudio", "false");
                    this.p = true;
                    C1450510njy.LIZ("LiveStreamManager cant pause,has float window or enable capture");
                }
                NewBroadcastMonitor.LJIIJ(NewBroadcastMonitor.SERVICE.SERVICE_PAUSE_LIVE_STREAM_MANAGER, map);
                return;
            }
        }
        Integer numLIZ = LivePluginProperties.COMMERCE_GOODS_PAGE_STATUS.LIZ();
        IMiddlewareLiveMiniAppService iMiddlewareLiveMiniAppService = (IMiddlewareLiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
        if (iMiddlewareLiveMiniAppService != null) {
            miniAppActivityState = iMiddlewareLiveMiniAppService.getMiniAppActivityState();
        } else {
            miniAppActivityState = false;
        }
        InteractGameContext.o.getClass();
        boolean zLIZ = InteractGameContext.Companion.LIZ();
        if (AnchorFansGroupUtil.LIZ() && AnchorFansGroupUtil.LIZ == AnchorFansGroupUtil.IMManagePageState.STATE_OPEN) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveStreamManager cant pause,status=");
        sb.append(numLIZ);
        sb.append(",miniAppStatus=");
        sb.append(miniAppActivityState);
        sb.append(",canGamePauseStream=");
        sb.append(zLIZ);
        sb.append(",canAnchorFansPause=");
        sb.append(z);
        C1450510njy.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('#');
        sb2.append(z);
        NewBroadcastMonitor.LJIIJ(NewBroadcastMonitor.SERVICE.SERVICE_PAUSE_LIVE_STREAM_MANAGER, MapsKt__MapsKt.mapOf(TuplesKt.to("status", String.valueOf(numLIZ)), TuplesKt.to("miniAppStatus", String.valueOf(miniAppActivityState)), TuplesKt.to("canGamePauseStream", String.valueOf(zLIZ)), TuplesKt.to("canAnchorFansPause", StringBuilderCache.release(sb2))));
    }

    public void onEvent(C1530605sD c1530605sD) {
        c1530605sD.getClass();
        C1478810oTc.LIZ(getContext(), R.string.__res_0x7f11a314);
    }

    public final void uh(int i) {
        InterfaceC304790BqM interfaceC304790BqM = this.j;
        if (interfaceC304790BqM != null && ((C1450070njG) interfaceC304790BqM).vG() != null && ((C1450070njG) this.j).vG().getLiveCore() != null) {
            C1450620nk9.LIZJ(this.f3344t, i);
        }
    }

    public void onMiniAppEvent(LiveEvent liveEvent) {
        InterfaceC1450130njM interfaceC1450130njM;
        int action = liveEvent.getAction();
        if (action != 61) {
            if (action != 62) {
                if (action != 79) {
                    if (action == 80 && (interfaceC1450130njM = this.f3343m) != null) {
                        interfaceC1450130njM.onResume("mini_game_enter_foreground");
                        return;
                    }
                    return;
                }
                InterfaceC1450130njM interfaceC1450130njM2 = this.f3343m;
                if (interfaceC1450130njM2 == null) {
                    return;
                }
                interfaceC1450130njM2.onPause("mini_game_enter_background");
                return;
            }
            InterfaceC1450130njM interfaceC1450130njM3 = this.f3343m;
            if (interfaceC1450130njM3 == null) {
                return;
            }
            interfaceC1450130njM3.onResume("mini_app_enter_foreground");
            return;
        }
        InterfaceC1450130njM interfaceC1450130njM4 = this.f3343m;
        if (interfaceC1450130njM4 == null) {
            return;
        }
        interfaceC1450130njM4.onPause("mini_app_enter_background");
    }

    public final void Lg(String str) {
        C1450510njy.LIZ("LiveStreamManager can pause,no float window,mIsVoluntaryPause =" + this.d);
        try {
            InterfaceC15942065x interfaceC15942065x = this.k;
            if (interfaceC15942065x != null) {
                GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(((C1302810jtk) interfaceC15942065x).LIZ, this.n);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.ref1.liv132", "dopau", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (((C1450070njG) this.j).vG() != null && !this.d) {
            uh(5);
            C1450510njy.LIZ("LiveStream start pause");
            ((C1450070njG) this.j).vG().pause("push stream pause");
            this.r = false;
            C944660aa5 c944660aa5LIZIZ = NewBroadcastMonitor.LIZIZ(NewBroadcastMonitor.SERVICE.SERVICE_PAUSE_LIVE_STREAM);
            c944660aa5LIZIZ.LIZJ(str);
            c944660aa5LIZIZ.LJIIIIZZ("pause", "status_msg");
            c944660aa5LIZIZ.LIZ().LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEvent(com.bytedance.android.live.effect.event.ReleaseSensitivePermissionEvent r11) {
        /*
            r10 = this;
            com.bytedance.android.live.effect.event.ReleaseStatus r2 = r11.getStatus()
            com.bytedance.android.live.effect.event.ReleaseStatus r0 = com.bytedance.android.live.effect.event.ReleaseStatus.Start
            r4 = -1384422112(0xffffffffad7b6520, float:-1.4290152E-11)
            java.lang.String r3 = "()V"
            r1 = 0
            if (r2 != r0) goto L5a
            X.0BqM r0 = r10.j
            X.0njG r0 = (X.C1450070njG) r0
            X.0Ovs r6 = r0.vG()
            r2 = 9200010(0x8c618a, float:1.289196E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L56
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L56
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            r9.<init>(r1, r3)
            r9.setHashTokenValue(r4)
            r9.psm = r1
            r3 = 9200010(0x8c618a, float:1.289196E-38)
            java.lang.String r4 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r5 = "stopVideoCapture"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L56
        L49:
            X.0BqM r0 = r10.j
            X.0njG r0 = (X.C1450070njG) r0
            X.0Ovs r1 = r0.vG()
            r0 = 1
            Jg(r1, r0)
            return
        L56:
            r6.stopVideoCapture()
            goto L49
        L5a:
            X.0BqM r0 = r10.j
            X.0njG r0 = (X.C1450070njG) r0
            X.0Ovs r6 = r0.vG()
            r2 = 9200009(0x8c6189, float:1.2891958E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto La1
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto La1
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            r9.<init>(r1, r3)
            r9.setHashTokenValue(r4)
            r9.psm = r1
            r3 = 9200009(0x8c6189, float:1.2891958E-38)
            java.lang.String r4 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r5 = "startVideoCapture"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto La1
        L95:
            X.0BqM r0 = r10.j
            X.0njG r0 = (X.C1450070njG) r0
            X.0Ovs r0 = r0.vG()
            Jg(r0, r1)
            return
        La1:
            r6.startVideoCapture()
            goto L95
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1450390njm.onEvent(com.bytedance.android.live.effect.event.ReleaseSensitivePermissionEvent):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0169  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(com.bytedance.ies.sdk.widgets.KVData r14) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1450390njm.onChanged(com.bytedance.ies.sdk.widgets.KVData):void");
    }

    public void onEvent(LiveEvent liveEvent) {
        if (liveEvent.getAction() == 3) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.j.getView(), R.id.oz5).setVisibility(8);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("readyStartingLive: mIsStatusActive = ");
            sb.append(this.a);
            sb.append("& mIsLiveFinished = ");
            sb.append(this.w);
            sb.append("& mIsPushingStreamByOthers = ");
            sb.append(this.c);
            ALogger.i("zbd-test-push", StringBuilderCache.release(sb));
            if (this.a && !this.w && !this.c) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("initAndStartLive: mRoom = ");
                sb2.append(this.f3344t);
                sb2.append("& mIBroadcastFragment.getLiveStream() = ");
                sb2.append(((C1450070njG) this.j).vG());
                sb2.append("& mWeakHandler = ");
                sb2.append(this.g);
                sb2.append("& mIsLiveFinished = ");
                sb2.append(this.w);
                ALogger.i("LiveStreamManager", StringBuilderCache.release(sb2));
                if (this.f3344t != null && ((C1450070njG) this.j).vG() != null && this.g != null && !this.w) {
                    if (TextUtils.isEmpty(this.f3344t.getStreamUrl().getBindNodeRtmpUrl())) {
                        this.f3344t.getStreamUrl().setBindNodeRtmpUrl(this.f3344t.getStreamUrl().getRtmpPushUrl());
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("initAndStartLive, room id: ");
                    sb3.append(this.f3344t.getId());
                    ALogger.i("LiveStreamManager", StringBuilderCache.release(sb3));
                    this.j.op();
                    if (this.f3344t.isLiveTypeAudio()) {
                        Observable<Long> observableTimer = Observable.timer(1L, TimeUnit.SECONDS);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        this.v = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30(this, 140));
                    }
                }
                this.dataCenter.lambda$put$1("cmd_auto_join_channel", new Object());
            }
            DataCenter dataCenter = this.dataCenter;
            Boolean bool = Boolean.TRUE;
            dataCenter.lambda$put$1("cmd_ready_starting_live", bool);
            RoomContext roomContext = this.u;
            ((InterfaceC1162304Zu) roomContext.c5.LIZ(roomContext, MiddlewareRoomContext.z8[123])).setValue(bool);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d A[PHI: r3
      0x006d: PHI (r3v4 int) = (r3v3 int), (r3v3 int), (r3v6 int), (r3v3 int), (r3v7 int) binds: [B:11:0x0035, B:12:0x0037, B:23:0x0062, B:18:0x0058, B:21:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0njl] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void th(final int r12, boolean r13, final int r14, final java.lang.Throwable r15) {
        /*
            r11 = this;
            r8 = 30003(0x7533, float:4.2043E-41)
            r3 = 30001(0x7531, float:4.204E-41)
            if (r14 == r3) goto Ld
            r0 = 50002(0xc352, float:7.0068E-41)
            if (r14 == r0) goto Ld
            if (r14 != r8) goto Lc7
        Ld:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "room close onStatusResult errorCode:"
            r1.append(r0)
            r1.append(r14)
            java.lang.String r7 = "isFinish: "
            r1.append(r7)
            r1.append(r13)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "LiveStreamManager"
            com.bytedance.android.live.core.log.ALogger.d(r2, r0)
            r6 = 101(0x65, float:1.42E-43)
            r5 = 100
            if (r14 != r3) goto L3a
            r3 = 100
        L32:
            boolean r0 = r15 instanceof com.bytedance.android.live.base.exception.ApiServerException
            r4 = 0
            if (r0 == 0) goto L6d
            if (r14 != r8) goto L6d
            goto L41
        L3a:
            if (r14 != r8) goto L3f
            r3 = 101(0x65, float:1.42E-43)
            goto L32
        L3f:
            r3 = 1
            goto L32
        L41:
            com.google.gson.Gson r8 = com.bytedance.android.live.GsonHelper.get()     // Catch: java.lang.Exception -> L61
            r0 = r15
            com.bytedance.android.live.base.exception.ApiServerException r0 = (com.bytedance.android.live.base.exception.ApiServerException) r0     // Catch: java.lang.Exception -> L61
            java.lang.String r1 = r0.getExtra()     // Catch: java.lang.Exception -> L61
            java.lang.Class<X.0A0x> r0 = X.C260040A0x.class
            java.lang.Object r1 = r8.fromJson(r1, r0)     // Catch: java.lang.Exception -> L61
            X.0A0x r1 = (X.C260040A0x) r1     // Catch: java.lang.Exception -> L61
            int r0 = r1.getReason()     // Catch: java.lang.Exception -> L61
            if (r0 == 0) goto L6d
            int r3 = r1.getReason()     // Catch: java.lang.Exception -> L61
            if (r3 != 0) goto La5
            goto L6d
        L61:
            r10 = move-exception
            java.lang.String r9 = "c.b.a.l.bro.ref1.liv132"
            java.lang.String r8 = "ostares"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, r9, r8, r1, r0)
        L6d:
            if (r13 != 0) goto La5
            X.0On3 r0 = new com.bytedance.android.livesdk.config.SSettingKey<java.lang.Boolean>() { // from class: X.0On3
                static {
                    /*
                        X.0On3 r0 = new X.0On3
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0On3) X.0On3.LIZ X.0On3
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C633980On3.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        java.lang.String r2 = "ping anchor 接口关播double check"
                        java.lang.Boolean r1 = java.lang.Boolean.FALSE
                        java.lang.String r0 = "live_close_room_need_double_check"
                        r3.<init>(r0, r2, r1, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C633980On3.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto La5
            X.0njM r0 = r11.f3343m
            if (r0 == 0) goto La5
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "room close anchor ping double check errorCode:"
            r1.append(r0)
            r1.append(r14)
            r1.append(r7)
            r1.append(r13)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.d(r2, r0)
            X.0njM r1 = r11.f3343m
            X.0njl r0 = new X.0njl
            r0.<init>()
            r1.LJFF(r3, r0)
            return
        La5:
            com.bytedance.android.livesdkapi.depend.model.live.Room r2 = r11.f3344t
            java.lang.String r1 = "ping_anchor_error_close_live"
            java.lang.String r0 = "ping anchor error"
            X.C304880BqV.LIZ(r14, r2, r1, r0)
            X.0nja r0 = r11.s
            if (r0 == 0) goto Lc7
            X.0njG r0 = (X.C1450070njG) r0
            X.0njg r0 = r0.I
            if (r0 == 0) goto Lbb
            r0.Ig(r3, r4)
        Lbb:
            if (r3 == r6) goto Lbf
            if (r3 != r5) goto Lc7
        Lbf:
            android.content.Context r1 = r11.context
            r0 = 2131857249(0x7f118f61, float:1.9348253E38)
            com.bytedance.android.live.core.utils.ToastUtil.systemToast(r1, r0)
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1450390njm.th(int, boolean, int, java.lang.Throwable):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0nT1] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0njn] */
    public C1450390njm(DataCenter dataCenter, RoomContext roomContext, FragmentActivity fragmentActivity, WeakHandler weakHandler, InterfaceC1447900nfl interfaceC1447900nfl, PauseCountdownHelper pauseCountdownHelper, InterfaceC1450420njp interfaceC1450420njp, InterfaceC304790BqM interfaceC304790BqM, InterfaceC15942065x interfaceC15942065x, InterfaceC1450270nja interfaceC1450270nja) {
        this.dataCenter = dataCenter;
        this.u = roomContext;
        this.context = fragmentActivity;
        this.g = weakHandler;
        this.h = interfaceC1450420njp;
        this.i = pauseCountdownHelper;
        this.j = interfaceC304790BqM;
        this.k = interfaceC15942065x;
        this.l = interfaceC1447900nfl;
        this.s = interfaceC1450270nja;
        if (interfaceC1447900nfl != null) {
            interfaceC1447900nfl.init();
            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJIIIIZZ(interfaceC1447900nfl.LJII());
        }
        ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
        ILivePlayerService iLivePlayerServicePlayerService = LivePlayer.playerService();
        if (iLivePlayerServicePlayerService != null) {
            iLivePlayerServicePlayerService.vqosLogger().markStart();
        }
        Fragment fragment = (Fragment) interfaceC304790BqM;
        fragment.getClass();
        C183P.LIZLLL("SoundRepelContext", C183P.LIZIZ(fragment, null).LIZ(SoundRepelContext.class));
        this.dataCenter.observe("data_broadcast_pause_state", this);
        if (C1447710nfS.LJFF()) {
            this.dataCenter.observe("key_live_broadcast_hot_restart_state", this);
        }
        if (getContext() != null) {
            if (this.f == null) {
                this.f = new C18567078w() { // from class: X.0njn
                    /* JADX WARN: Removed duplicated region for block: B:86:0x0218  */
                    /* JADX WARN: Removed duplicated region for block: B:87:0x021c  */
                    /* JADX WARN: Type inference failed for: r0v22, types: [X.0nk6] */
                    @Override // X.C18567078w, X.InterfaceC1269100j1N
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJ(boolean r19, boolean r20) throws java.lang.Exception {
                        /*
                            Method dump skipped, instructions count: 875
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1450400njn.LJ(boolean, boolean):void");
                    }
                };
            }
            Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
            C1887107Ko.LIZ().LIZ(this.f);
        }
    }
}
