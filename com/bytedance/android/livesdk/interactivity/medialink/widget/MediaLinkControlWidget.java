package com.bytedance.android.livesdk.interactivity.medialink.widget;

import X.AbstractC15869063c;
import X.C063P;
import X.C06AS;
import X.C078V;
import X.C07GC;
import X.C07GG;
import X.C07GL;
import X.C0BWV;
import X.C0C73;
import X.C0PPM;
import X.C0WW3;
import X.C1295704vQ;
import X.C1615940s2n;
import X.C1633706Lc;
import X.C1673506aA;
import X.C1680006bD;
import X.C17JF;
import X.C17JG;
import X.C183P;
import X.C183Q;
import X.C1873007Fd;
import X.C197309121o;
import X.C21244117y8;
import X.C2359291HGy;
import X.C270180Abd;
import X.C289910BHu;
import X.C312230C5q;
import X.C312340C6b;
import X.InterfaceC1162204Zt;
import X.InterfaceC1561905xG;
import X.InterfaceC1680106bE;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import X.InterfaceC1774330wAG;
import X.InterfaceC312240C5r;
import X.InterfaceC918970Zue;
import Y.AConsumerS130S0100000_43;
import Y.ADListenerS723S0100000_43;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaLinkDialog;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.BusinessTaskChain;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MediaLinkControlWidget extends AbstractC15869063c implements InterfaceC312240C5r, InterfaceC1680106bE, C17JG {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f6640t = 0;
    public final C06AS b;
    public final ViewGroup c;
    public int d;
    public MediaMultiLinkAnchorControlWidget e;
    public MediaMultiLinkAudienceControlWidget f;
    public MediaMultiLinkAnchorWidget g;
    public MediaMultiLinkAudienceWidget h;
    public C312230C5q i;
    public Room j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f6641m;
    public MediaLinkDialog n;
    public final C1680006bD o;
    public Disposable p;
    public C312340C6b q;
    public String r;
    public final CompositeDisposable s;

    static {
        new C1615940s2n();
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d426c;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a315";
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // X.InterfaceC1525205rL
    public final boolean o9(Runnable afterInterceptRunnable, boolean z) {
        Intrinsics.checkNotNullParameter(afterInterceptRunnable, "afterInterceptRunnable");
        return false;
    }

    @Override // X.AbstractC15869063c, X.C068O, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C17JG
    public final int LIZJ() {
        return this.f6641m;
    }

    @Override // X.C17JG
    public final DialogFragment vc() {
        return this.n;
    }

    @Override // X.C17JG
    public final void onClickLinkIcon() {
        MediaMultiLinkAnchorWidget mediaMultiLinkAnchorWidget = this.g;
        if (mediaMultiLinkAnchorWidget != null) {
            mediaMultiLinkAnchorWidget.th();
        }
    }

    @Override // X.InterfaceC312240C5r
    public final void AR0() {
        if (!this.l) {
            ea(null);
        }
    }

    @Override // X.C17JG
    public final void LJIILL() {
        ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getControlServiceExternal().LJIILL();
    }

    @Override // X.C17JG
    public final LiveWidget LLJLLL() {
        if (this.l) {
            return this.g;
        }
        return this.h;
    }

    @Override // X.C17JG
    public final void cd() {
        C0BWV c0bwvMediaBuilder = MediaLinkDialog.mediaBuilder(this);
        c0bwvMediaBuilder.getClass();
        MediaLinkDialog mediaLinkDialog = new MediaLinkDialog();
        mediaLinkDialog.params = c0bwvMediaBuilder;
        mediaLinkDialog.lifecycleOwner = c0bwvMediaBuilder.LIZ;
        mediaLinkDialog.initialType = 10;
        MediaLinkDialog mediaLinkDialog2 = this.n;
        if (mediaLinkDialog2 != null) {
            mediaLinkDialog2.setOnDismissListener(new ADListenerS723S0100000_43(this, 1));
        }
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        mediaLinkDialog.show(supportFragmentManager, "MediaLinkControlWidget");
        this.n = mediaLinkDialog;
    }

    @Override // X.InterfaceC1680106bE
    public final void h7() {
        MediaMultiLinkAnchorWidget mediaMultiLinkAnchorWidget;
        int i;
        BroadcastPauseEvent broadcastPauseEvent = (BroadcastPauseEvent) this.dataCenter.get("data_broadcast_pause_state");
        if (broadcastPauseEvent != null && ((i = broadcastPauseEvent.LIZ) == 1 || i == 2)) {
            ToastUtil.centerToast(R.string.__res_0x7f119c02);
            return;
        }
        HashMap map = new HashMap();
        map.put("current_mode", String.valueOf(this.f6641m));
        LiveTraceLogger.inst().LJIIJJI("ttlive_pk", map);
        int i2 = this.f6641m;
        if (i2 == 0) {
            Ig();
        } else {
            if (!C270180Abd.LIZ(i2, 256) || (mediaMultiLinkAnchorWidget = this.g) == null) {
                return;
            }
            mediaMultiLinkAnchorWidget.th();
        }
    }

    public final void Ig() {
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.REQUEST_BLUETOOTH_PERMISSION;
        if (!pluginProperty.LIZ().booleanValue() && !C197309121o.LJ(this.context, "android.permission.BLUETOOTH_CONNECT") && new SSettingKey<Boolean>() { // from class: X.0mfN
            {
                boolean z = LiveFlavorUtils.isDouyin;
                Boolean.valueOf(z);
                Boolean.valueOf(z);
            }
        }.getValue().booleanValue() && Build.VERSION.SDK_INT >= 31) {
            C289910BHu.LJ(pluginProperty, Boolean.TRUE);
            Activity activityLIZ = C1295704vQ.LIZ(this.context);
            if (activityLIZ != null) {
                SettingKey<Boolean> settingKey = C0WW3.LIZ;
                C21244117y8 c21244117y8 = new C21244117y8(activityLIZ);
                c21244117y8.LIZLLL = new Runnable() { // from class: X.17LC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                    }
                };
                c21244117y8.LJ = new Runnable() { // from class: X.17LD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                    }
                };
                c21244117y8.LIZJ(new InterfaceC1774330wAG() { // from class: X.16ij
                    @Override // X.InterfaceC1774330wAG
                    public final void LIZ(String... permissions) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        ALogger.e("PK_BLUETOOTH_CONNECT", "permission_denied");
                        this.LIZ.Ig();
                    }

                    @Override // X.InterfaceC1774330wAG
                    public final void LIZJ(String... permissions) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        ALogger.e("PK_BLUETOOTH_CONNECT", "permission_grant");
                        this.LIZ.Ig();
                    }
                }, "android.permission.BLUETOOTH_CONNECT");
                return;
            }
            return;
        }
        HashMap map = new HashMap();
        map.put("from_media", ProfileManager.VERSION);
        C2359291HGy.LIZLLL().sendLog("livesdk_connection_icon_click", map, this.j);
        if (this.o.f != 0) {
            C0BWV c0bwvMediaBuilder = MediaLinkDialog.mediaBuilder(this);
            c0bwvMediaBuilder.getClass();
            MediaLinkDialog mediaLinkDialog = new MediaLinkDialog();
            mediaLinkDialog.params = c0bwvMediaBuilder;
            mediaLinkDialog.lifecycleOwner = c0bwvMediaBuilder.LIZ;
            mediaLinkDialog.initialType = 10;
            MediaLinkDialog mediaLinkDialog2 = this.n;
            if (mediaLinkDialog2 != null) {
                mediaLinkDialog2.setOnDismissListener(new ADListenerS723S0100000_43(this, 1));
            }
            Context context = this.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            mediaLinkDialog.show(supportFragmentManager, "MediaLinkControlWidget");
            this.n = mediaLinkDialog;
            return;
        }
        if (!isViewValid()) {
            return;
        }
        MediaLinkDialog mediaLinkDialog3 = this.n;
        if (mediaLinkDialog3 == null || !mediaLinkDialog3.isVisible()) {
            C0BWV c0bwvMediaBuilder2 = MediaLinkDialog.mediaBuilder(this);
            c0bwvMediaBuilder2.getClass();
            MediaLinkDialog mediaLinkDialog4 = new MediaLinkDialog();
            mediaLinkDialog4.params = c0bwvMediaBuilder2;
            mediaLinkDialog4.lifecycleOwner = c0bwvMediaBuilder2.LIZ;
            mediaLinkDialog4.initialType = 10;
            Context context2 = this.context;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager2 = ((FragmentActivity) context2).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
            mediaLinkDialog4.show(supportFragmentManager2, "MediaLinkControlWidget");
            this.n = mediaLinkDialog4;
        }
        MediaLinkDialog mediaLinkDialog5 = this.n;
        if (mediaLinkDialog5 != null) {
            mediaLinkDialog5.setOnDismissListener(new ADListenerS723S0100000_43(this, 1));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC1702406ep<C0C73> interfaceC1702406epVl1;
        C0C73 value;
        CompositeDisposable compositeDisposable;
        C1633706Lc.LIZLLL(this);
        C063P.LIZLLL(getComponentContext(), InterfaceC1561905xG.class);
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("link_mic_media");
        C312340C6b c312340C6b = this.q;
        if (c312340C6b != null && (compositeDisposable = c312340C6b.LJFF) != null) {
            compositeDisposable.dispose();
        }
        this.q = null;
        C312230C5q c312230C5q = this.i;
        if (c312230C5q != null) {
            c312230C5q.detachView();
        }
        try {
            MediaLinkDialog mediaLinkDialog = this.n;
            if (mediaLinkDialog != null && mediaLinkDialog.isVisible()) {
                mediaLinkDialog.dismiss();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.int.med2.w.med50", "disancint4di", "java/lang/Throwable", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(th, (String) null);
        }
        Disposable disposable = this.p;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        PluginProperty<Long> pluginProperty = LivePluginProperties.VIDEO_FRIEND_OPEN_PAIR_TIME;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, 0L);
        RoomContext roomContext = this.a;
        if (roomContext != null && (interfaceC1702406epVl1 = roomContext.Vl1()) != null && (value = interfaceC1702406epVl1.getValue()) != null) {
            value.LIZIZ();
        }
        BusinessTaskChain.Companion.clear();
        this.s.dispose();
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1702406ep<C0C73> interfaceC1702406epVl1;
        C0C73 value;
        InterfaceC918970Zue interfaceC918970Zue;
        RoomContext roomContext;
        InterfaceC1702406ep<C0C73> interfaceC1702406epVl12;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.j = (Room) this.dataCenter.get("data_room");
        Object obj = this.dataCenter.get("data_is_anchor");
        Intrinsics.checkNotNull(obj);
        this.l = ((Boolean) obj).booleanValue();
        this.dataCenter.get("data_live_mode");
        Object obj2 = this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        this.k = ((Boolean) obj2).booleanValue();
        Room room = this.j;
        if (room != null && (roomContext = this.a) != null && (interfaceC1702406epVl12 = roomContext.Vl1()) != null) {
            interfaceC1702406epVl12.LIZLLL(new C0C73(room, this.dataCenter));
        }
        C078V c078vLJFF = C1673506aA.LJFF();
        Intrinsics.checkNotNullExpressionValue(c078vLJFF, "unfolded(...)");
        if (this.k) {
            C07GL c07gl = C07GC.B2;
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            c07gl.getClass();
            final C07GC c07gcLIZ = C07GL.LIZ(dataCenter);
            c07gcLIZ.Oc1("room_auth_media_linkmic", new C07GG() { // from class: X.07GE
                @Override // X.C07GG
                public final C1873007Fd LIZIZ() {
                    C1873007Fd c1873007FdSW0 = c07gcLIZ.sW0("room_auth_media_linkmic", C07GF.LIZJ);
                    if (c1873007FdSW0 == null) {
                        c1873007FdSW0 = new C1873007Fd(2, 6);
                    }
                    if (c1873007FdSW0.LIZ == 0) {
                        return new C1873007Fd(2, 6);
                    }
                    return c1873007FdSW0;
                }
            });
            C1873007Fd c1873007FdRh0 = c07gcLIZ.Rh0("room_auth_media_linkmic");
            if (c1873007FdRh0 != null && c1873007FdRh0.LIZ()) {
                c078vLJFF.LIZJ(this.o, ToolbarButton.PK);
            }
            Property<C1873007Fd> propertyDB = c07gcLIZ.dB("room_auth_media_linkmic");
            if (propertyDB != null && (interfaceC918970Zue = (InterfaceC918970Zue) propertyDB.as(autoDispose())) != null) {
                interfaceC918970Zue.LIZ(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(c078vLJFF, this, 85), 216));
            }
        }
        C312230C5q c312230C5q = new C312230C5q(this.j, this.l);
        c312230C5q.LJJJJL();
        Room room2 = this.j;
        if (room2 != null) {
            this.q = new C312340C6b(room2, c312230C5q);
        }
        this.i = c312230C5q;
        Pair pairLIZ = C183P.LIZ(AFLambdaS312S0000000_15.get$arr$(141));
        C0PPM c0ppm = (C0PPM) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        ((InterfaceC1702506eq) c0ppm.b.LIZ(c0ppm, C0PPM.c[0])).LIZLLL(this);
        C183Q.LIZ("IMediaRoomService", c0ppm);
        this.p = disposable;
        enableSubWidgetManager();
        boolean zLIZ = WidgetFrameworkOptHelper.LIZ();
        if (this.l) {
            this.e = new MediaMultiLinkAnchorControlWidget();
            this.subWidgetManager.load(this.e, zLIZ, zLIZ);
        } else {
            this.f = new MediaMultiLinkAudienceControlWidget();
            this.subWidgetManager.load(this.f, zLIZ, zLIZ);
        }
        RoomContext roomContext2 = this.a;
        if (roomContext2 != null && (interfaceC1702406epVl1 = roomContext2.Vl1()) != null && (value = interfaceC1702406epVl1.getValue()) != null) {
            value.LIZ();
        }
        if (C063P.LIZIZ(getComponentContext())) {
            C063P.LIZJ(getComponentContext(), InterfaceC1561905xG.class, this);
        }
    }

    @Override // X.C17JG
    public final boolean LJLJJLL(int i) {
        return C270180Abd.LIZ(this.f6641m, i);
    }

    @Override // X.C17JG
    public final void onMultiAnchorStateChange(int i) {
        this.o.LIZIZ(i);
    }

    @Override // X.C17JG
    public final void ea(C17JF c17jf) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHn1;
        if (!isViewValid()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchMode ");
        sb.append(256);
        sb.append(' ');
        sb.append(C270180Abd.LIZ(this.f6641m, 256));
        ALogger.e("ttlive_link", StringBuilderCache.release(sb));
        if (C270180Abd.LIZ(this.f6641m, 256)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("duplicate switchMode ");
            sb2.append(this.f6641m);
            sb2.append(" target=");
            sb2.append(256);
            ALogger.i("ktv", StringBuilderCache.release(sb2));
            return;
        }
        int i = this.f6641m | 256;
        this.f6641m = i;
        this.dataCenter.lambda$put$1("data_link_state", Integer.valueOf(i));
        if (this.l) {
            this.g = (MediaMultiLinkAnchorWidget) this.b.LIZIZ(c17jf);
        } else {
            this.h = (MediaMultiLinkAudienceWidget) this.b.LIZIZ(c17jf);
        }
        RoomContext roomContext = this.a;
        if (roomContext != null && (interfaceC1162204ZtHn1 = roomContext.Hn1()) != null) {
            interfaceC1162204ZtHn1.setValue(Boolean.TRUE);
        }
        C1615940s2n.LIZ(this.l);
        this.o.LIZIZ(2);
    }

    @Override // X.C17JG
    public final void x(int i) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHn1;
        if (!C270180Abd.LIZ(this.f6641m, 256)) {
            return;
        }
        Object obj = this.dataCenter.get("data_online_changed_list", (String) new ArrayList());
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        ArrayList arrayList = new ArrayList((List) obj);
        arrayList.clear();
        this.f6641m = C270180Abd.LIZIZ(this.f6641m, 256);
        DataCenter dataCenter = this.dataCenter;
        dataCenter.lambda$put$1("data_online_changed_list", arrayList);
        dataCenter.lambda$put$1("data_link_state", Integer.valueOf(this.f6641m));
        if (this.l) {
            this.b.LIZ(this.g);
            this.g = null;
        } else {
            this.b.LIZ(this.h);
            this.h = null;
        }
        RoomContext roomContext = this.a;
        if (roomContext != null && (interfaceC1162204ZtHn1 = roomContext.Hn1()) != null) {
            interfaceC1162204ZtHn1.setValue(Boolean.FALSE);
        }
        onMultiAnchorStateChange(0);
        C1680006bD c1680006bD = this.o;
        if (c1680006bD.d != null) {
            LottieAnimationView lottieAnimationView = c1680006bD.e;
            if (lottieAnimationView != null) {
                lottieAnimationView.clearAnimation();
                lottieAnimationView.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView2 = c1680006bD.e;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setVisibility(0);
                lottieAnimationView2.setImageResource(R.drawable.__res_0x7f0868b6);
            }
        }
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("link_mic_media");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b A[PHI: r4
      0x007b: PHI (r4v5 boolean) = (r4v1 boolean), (r4v0 boolean) binds: [B:59:0x0114, B:31:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.live.liveinteract.api.ILinkControlWidget, X.InterfaceC1562005xH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSei(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.medialink.widget.MediaLinkControlWidget.onSei(java.lang.String):void");
    }

    @Override // X.AbstractC15869063c, X.InterfaceC1561905xG
    public void onRoomRootViewTouchEvent(View view, MotionEvent motionEvent) {
        super.onRoomRootViewTouchEvent(view, motionEvent);
        MediaMultiLinkAnchorWidget mediaMultiLinkAnchorWidget = this.g;
        if (mediaMultiLinkAnchorWidget != null) {
            mediaMultiLinkAnchorWidget.onRoomRootViewTouchEvent(view, motionEvent);
        }
    }

    public MediaLinkControlWidget(C06AS mCallback, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(mCallback, "mCallback");
        this.b = mCallback;
        this.c = viewGroup;
        this.o = new C1680006bD(this, this);
        this.s = new CompositeDisposable();
    }
}
