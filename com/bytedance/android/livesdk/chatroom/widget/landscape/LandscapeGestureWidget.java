package com.bytedance.android.livesdk.chatroom.widget.landscape;

import X.AnonymousClass0569;
import X.AnonymousClass0774;
import X.C04L3;
import X.C060F;
import X.C061V;
import X.C067K;
import X.C067R;
import X.C06AB;
import X.C06FF;
import X.C06XK;
import X.C07GV;
import X.C1127204Mh;
import X.C1138404Qp;
import X.C1625106Hu;
import X.C1634230sWI;
import X.C1732106jc;
import X.C1875507Gc;
import X.C1H13;
import X.C279790Ar8;
import X.InterfaceC1162204Zt;
import X.InterfaceC1729406jB;
import X.InterfaceC1875307Ga;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.commonui.LIVE_LANDSCAPE_OPT_CONFIG;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LandscapeGestureWidget extends RoomRecyclableWidget implements Observer<KVData>, AnonymousClass0569 {
    public static final int P;
    public static final int Q;
    public static final int R;
    public boolean A;
    public InterfaceC1875307Ga C;
    public InterfaceC1729406jB D;
    public HSImageView E;
    public HSImageView F;
    public Guideline G;
    public Guideline H;
    public boolean L;
    public C06FF M;
    public Room a;
    public long b;
    public int c;
    public C06XK d;
    public VelocityTracker e;
    public float f;
    public InterfaceC1729406jB g;
    public boolean h;
    public boolean i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f6417m;
    public float n;
    public float o;
    public float p;
    public WeakReference<View> q;
    public WeakReference<ILivePlayerPosition> r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f6418t;
    public boolean u;
    public float v;
    public float w;
    public boolean x;
    public C1H13 y;
    public Disposable z;
    public boolean B = true;
    public final Lazy I = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 318));

    /* renamed from: J, reason: collision with root package name */
    public final Boolean f6415J = new SettingKey<Boolean>() { // from class: X.07GW
        {
            Boolean bool = Boolean.FALSE;
        }
    }.getValue();
    public final Lazy K = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(249));
    public final C07GV N = new C067R<C061V>() { // from class: X.07GV
        @Override // X.C067R
        public final Class<? extends C067Q<C061V>> LIZIZ() {
            return C067N.class;
        }

        /* JADX WARN: Removed duplicated region for block: B:103:0x01f2  */
        @Override // X.C067R
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean LIZ(X.C061V r18) {
            /*
                Method dump skipped, instructions count: 912
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C07GV.LIZ(java.lang.Object):boolean");
        }
    };

    /* renamed from: O, reason: collision with root package name */
    public final C067K f6416O = new C067R<C060F>() { // from class: X.067K
        @Override // X.C067R
        public final Class<? extends C067Q<C060F>> LIZIZ() {
            return C067O.class;
        }

        @Override // X.C067R
        public final boolean LIZ(C060F c060f) {
            C060F param = c060f;
            Intrinsics.checkNotNullParameter(param, "param");
            if (!this.LIZ.A) {
                return false;
            }
            int i = param.LIZIZ;
            if (i != 25 && i != 24) {
                return false;
            }
            RxBus.LIZJ().LIZ(new AnonymousClass0774(i, param.LIZJ));
            return true;
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3dc9;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a270";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    static {
        ScreenUtils.getScreenWidth();
        P = ScreenUtils.getScreenHeight();
        Q = UtilityKotlinExtentionsKt.LJIIJ(15);
        R = UtilityKotlinExtentionsKt.LJIIJ(21);
    }

    @Override // X.AnonymousClass0569
    public final Set<C067R<?>> H2() {
        return SetsKt__SetsKt.setOf((Object[]) new C067R[]{this.N, this.f6416O});
    }

    public final long Jg() {
        Long totalTimeInContext;
        IPlayerProgressService iPlayerProgressService = (IPlayerProgressService) this.I.getValue();
        if (iPlayerProgressService != null && (totalTimeInContext = iPlayerProgressService.getTotalTimeInContext()) != null) {
            return totalTimeInContext.longValue();
        }
        return 0L;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1875307Ga interfaceC1875307Ga = null;
        if (C1875507Gc.LIZJ() && (C1875507Gc.LJ || !C1875507Gc.LIZJ)) {
            MatchRoomLandScapeAnimUtil.LIZ.cancelAnimatorAndRestPlayerView();
            Lg();
            this.s = 0.0f;
            this.f6418t = 0.0f;
            this.v = 0.0f;
            this.w = 0.0f;
            this.q = null;
            this.r = null;
        }
        Disposable disposable = this.z;
        if (disposable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDisposable");
            disposable = null;
        }
        if (!disposable.isDisposed()) {
            Disposable disposable2 = this.z;
            if (disposable2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDisposable");
                disposable2 = null;
            }
            disposable2.dispose();
        }
        InterfaceC1729406jB interfaceC1729406jB = this.g;
        if (interfaceC1729406jB != null) {
            interfaceC1729406jB.hide();
        }
        InterfaceC1875307Ga interfaceC1875307Ga2 = this.C;
        if (interfaceC1875307Ga2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBrightnessView");
        } else {
            interfaceC1875307Ga = interfaceC1875307Ga2;
        }
        interfaceC1875307Ga.LIZJ();
        this.A = false;
    }

    public final void Lg() {
        View view;
        View view2;
        View view3;
        View view4;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        th(fValueOf, fValueOf, fValueOf2, fValueOf2);
        float f = this.v;
        float f2 = this.w;
        if (this.x) {
            WeakReference<View> weakReference = this.q;
            if (weakReference != null && (view4 = weakReference.get()) != null) {
                view4.setX(f);
            }
            WeakReference<View> weakReference2 = this.q;
            if (weakReference2 != null && (view3 = weakReference2.get()) != null) {
                view3.setY(f2);
            }
        }
        float f3 = this.s;
        float f4 = this.f6418t;
        if (this.u) {
            WeakReference<View> weakReference3 = this.q;
            if (weakReference3 != null && (view2 = weakReference3.get()) != null) {
                view2.setPivotX(f3);
            }
            WeakReference<View> weakReference4 = this.q;
            if (weakReference4 != null && (view = weakReference4.get()) != null) {
                view.setPivotY(f4);
            }
        }
        C1H13 c1h13 = this.y;
        if (c1h13 != null) {
            c1h13.LIZIZ();
        }
        C06FF c06ff = this.M;
        if (c06ff == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactionModel");
            c06ff = null;
        }
        c06ff.g.setValue(Boolean.FALSE);
        C1875507Gc.LJ = false;
        if (C1875507Gc.LJFF != null && new SSettingKey<Boolean>() { // from class: X.07GX
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            ALogger.d("SandwichBorderInfo", "resetPlayerViewOnUnload");
            th(null, null, null, fValueOf2);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    public final void onEvent(C1732106jc c1732106jc) {
        if (c1732106jc.LIZ || (this.L && C04L3.LIZ.getValue().LIZ())) {
            Kg(new C1127204Mh(C1875507Gc.LIZ, 0, 5, 0));
        }
    }

    public final void onEvent(AnonymousClass0774 anonymousClass0774) {
        if (anonymousClass0774.LIZ != 0) {
            return;
        }
        int i = anonymousClass0774.LIZIZ;
        InterfaceC1729406jB interfaceC1729406jB = null;
        if (i != 24) {
            if (i == 25) {
                InterfaceC1729406jB interfaceC1729406jB2 = this.D;
                if (interfaceC1729406jB2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVolumeView");
                    interfaceC1729406jB2 = null;
                }
                interfaceC1729406jB2.LIZIZ();
                InterfaceC1729406jB interfaceC1729406jB3 = this.D;
                if (interfaceC1729406jB3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVolumeView");
                } else {
                    interfaceC1729406jB = interfaceC1729406jB3;
                }
                interfaceC1729406jB.LIZLLL();
                return;
            }
            return;
        }
        InterfaceC1729406jB interfaceC1729406jB4 = this.D;
        if (interfaceC1729406jB4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVolumeView");
            interfaceC1729406jB4 = null;
        }
        interfaceC1729406jB4.LIZ();
        InterfaceC1729406jB interfaceC1729406jB5 = this.D;
        if (interfaceC1729406jB5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVolumeView");
        } else {
            interfaceC1729406jB = interfaceC1729406jB5;
        }
        interfaceC1729406jB.LIZLLL();
    }

    public final void Ig(boolean z) {
        C279790Ar8.h.getClass();
        if (C1138404Qp.LIZIZ()) {
            Guideline guideline = null;
            if (this.i) {
                HSImageView hSImageView = this.E;
                if (hSImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("brightHotArea");
                    hSImageView = null;
                }
                UtilityKotlinExtentionsKt.LJJIFFI(hSImageView, z);
                if (this.f6415J.booleanValue()) {
                    HSImageView hSImageView2 = this.E;
                    if (hSImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("brightHotArea");
                        hSImageView2 = null;
                    }
                    if (!(hSImageView2.getDrawable() instanceof BitmapDrawable)) {
                        int iLIZLLL = LiveLandscapeSlideConfig.LIZIZ.LIZLLL();
                        if (iLIZLLL != 1 && iLIZLLL != 2) {
                            return;
                        }
                        OfflineImageUtils offlineImageUtils = OfflineImageUtils.INSTANCE;
                        HSImageView hSImageView3 = this.E;
                        if (hSImageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("brightHotArea");
                            hSImageView3 = null;
                        }
                        offlineImageUtils.loadOfflineImg(hSImageView3, "/slide/ttlive_bg_hot_brightness_one_fifth.png");
                        Guideline guideline2 = this.G;
                        if (guideline2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("brightGuideline");
                        } else {
                            guideline = guideline2;
                        }
                        guideline.setGuidelinePercent(0.2f);
                        return;
                    }
                    return;
                }
                return;
            }
            HSImageView hSImageView4 = this.F;
            if (hSImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("volumeHotArea");
                hSImageView4 = null;
            }
            UtilityKotlinExtentionsKt.LJJIFFI(hSImageView4, z);
            if (!this.f6415J.booleanValue()) {
                return;
            }
            HSImageView hSImageView5 = this.F;
            if (hSImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("volumeHotArea");
                hSImageView5 = null;
            }
            if (hSImageView5.getDrawable() instanceof BitmapDrawable) {
                return;
            }
            int iLIZLLL2 = LiveLandscapeSlideConfig.LIZIZ.LIZLLL();
            if (iLIZLLL2 != 1 && iLIZLLL2 != 2) {
                return;
            }
            OfflineImageUtils offlineImageUtils2 = OfflineImageUtils.INSTANCE;
            HSImageView hSImageView6 = this.F;
            if (hSImageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("volumeHotArea");
                hSImageView6 = null;
            }
            offlineImageUtils2.loadOfflineImg(hSImageView6, "/slide/ttlive_bg_hot_volume_one_fifth.png");
            Guideline guideline3 = this.H;
            if (guideline3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("volumeGuideline");
            } else {
                guideline = guideline3;
            }
            guideline.setGuidelinePercent(0.8f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0094 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Kg(X.C1127204Mh r15) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeGestureWidget.Kg(X.04Mh):void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        boolean zBooleanValue;
        Room room;
        C06XK c06xkProvideVSPlayerViewControlService;
        InterfaceC1162204Zt<C1625106Hu> interfaceC1162204ZtUl1;
        WeakReference<View> weakReference;
        View view;
        View view2;
        Room room2;
        InterfaceC1162204Zt<Room> room3;
        Room value;
        long roomId;
        ILivePlatformPlayer iLivePlatformPlayerFindRoomPlayer;
        LivePlayerView livePlayerView;
        boolean z;
        Pair pair;
        Boolean bool;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_longer_video_within_live_type", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.A = !zBooleanValue;
        ViewModel viewModel = getViewModel(C06FF.class);
        Intrinsics.checkNotNullExpressionValue(viewModel, "getViewModel(...)");
        this.M = (C06FF) viewModel;
        KeyEvent.Callback callbackFindViewById = findViewById(R.id.cal);
        Intrinsics.checkNotNullExpressionValue(callbackFindViewById, "findViewById(...)");
        this.C = (InterfaceC1875307Ga) callbackFindViewById;
        KeyEvent.Callback callbackFindViewById2 = findViewById(R.id.zyn);
        Intrinsics.checkNotNullExpressionValue(callbackFindViewById2, "findViewById(...)");
        this.D = (InterfaceC1729406jB) callbackFindViewById2;
        if (getContext() instanceof Activity) {
            InterfaceC1875307Ga interfaceC1875307Ga = this.C;
            if (interfaceC1875307Ga == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBrightnessView");
                interfaceC1875307Ga = null;
            }
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            Window window = ((Activity) context).getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            interfaceC1875307Ga.LJII(window);
        }
        InterfaceC1875307Ga interfaceC1875307Ga2 = this.C;
        if (interfaceC1875307Ga2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBrightnessView");
            interfaceC1875307Ga2 = null;
        }
        interfaceC1875307Ga2.LJ();
        View viewFindViewById = findViewById(R.id.cae);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.E = (HSImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id._40__res_0x7f0ac8f3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.F = (HSImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.cad);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.G = (Guideline) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id._40__res_0x7f0ac8f2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.H = (Guideline) viewFindViewById4;
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (room = (Room) dataCenter2.get("data_room")) != null) {
            this.a = room;
            InterfaceC1875307Ga interfaceC1875307Ga3 = this.C;
            if (interfaceC1875307Ga3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBrightnessView");
                interfaceC1875307Ga3 = null;
            }
            Room room4 = this.a;
            if (room4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRoom");
                room4 = null;
            }
            interfaceC1875307Ga3.LJFF(room4);
            InterfaceC1875307Ga interfaceC1875307Ga4 = this.C;
            if (interfaceC1875307Ga4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBrightnessView");
                interfaceC1875307Ga4 = null;
            }
            DataCenter dataCenter3 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
            interfaceC1875307Ga4.LJI(dataCenter3);
            Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(AnonymousClass0774.class).compose(getAutoUnbindTransformer()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 715), 464));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.z = disposableSubscribe;
            C06AB c06abLIZ = C06AB.LIZ();
            DataCenter dataCenter4 = this.dataCenter;
            c06abLIZ.getClass();
            if (dataCenter4 instanceof DataCenter) {
                C06AB.LIZIZ = dataCenter4;
            }
            IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
            if (iVSPlayerService != null) {
                c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter);
            } else {
                c06xkProvideVSPlayerViewControlService = null;
            }
            this.d = c06xkProvideVSPlayerViewControlService;
            C06FF c06ff = this.M;
            if (c06ff == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactionModel");
                c06ff = null;
            }
            c06ff.c.observe(this, new AObjectS143S0100000_3(this, 110));
            RoomContext dataContext = getDataContext();
            if (dataContext != null && (room3 = dataContext.getRoom()) != null && (value = room3.getValue()) != null && (iLivePlatformPlayerFindRoomPlayer = LivePlatformPlayerManager.findRoomPlayer((roomId = value.getRoomId()), false)) != null && (livePlayerView = iLivePlatformPlayerFindRoomPlayer.getLivePlayerView()) != null) {
                ILivePlayerClient iLivePlayerClientPlayer = iLivePlatformPlayerFindRoomPlayer.player();
                if (iLivePlayerClientPlayer != null && (iLivePlayerClientPlayer.gameExtraRenderController().isEnable() || iLivePlayerClientPlayer.extraRenderController().isGameRoom())) {
                    z = true;
                } else {
                    z = false;
                }
                this.L = z;
                if (z) {
                    pair = TuplesKt.to(livePlayerView, null);
                } else {
                    IRenderView renderView = livePlayerView.getRenderView();
                    if ((renderView instanceof View) && renderView != null) {
                        pair = TuplesKt.to(renderView, LivePlatformPlayerManager.INSTANCE.getRoomPlayerPosition(roomId));
                    }
                }
                View view3 = (View) pair.getFirst();
                ILivePlayerPosition iLivePlayerPosition = (ILivePlayerPosition) pair.getSecond();
                this.s = view3.getPivotX();
                this.f6418t = view3.getPivotY();
                this.v = view3.getX();
                this.w = view3.getY();
                this.q = new WeakReference<>(view3);
                this.r = new WeakReference<>(iLivePlayerPosition);
                Context context2 = this.context;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                C06FF c06ff2 = this.M;
                if (c06ff2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactionModel");
                    c06ff2 = null;
                }
                C1H13 c1h13 = new C1H13(context2, view3, livePlayerView, c06ff2, iLivePlayerPosition);
                this.y = c1h13;
                c1h13.setFullGroup(true);
                Kg(new C1127204Mh(C1875507Gc.LIZ, 0, 5, 0));
            }
            registerRxBus(C1127204Mh.class, new AConsumerS91S0100000_3(this, 462));
            if (!LIVE_LANDSCAPE_OPT_CONFIG.INSTANCE.getValue().LJI() || (room2 = this.a) == null || !room2.isMediaRoom()) {
                registerRxBus(C1732106jc.class, new AConsumerS91S0100000_3(this, 463));
            }
            if (VrUtils.LJIILLIIL(this.dataCenter, true)) {
                Room room5 = this.a;
                if (room5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRoom");
                    room5 = null;
                }
                if (!room5.isMediaRoom() && (weakReference = this.q) != null && (view = weakReference.get()) != null) {
                    if (this.v != 0.0f || this.w != 0.0f) {
                        view.setLeft(0);
                        view.setTop(0);
                        view.setTranslationX(0.0f);
                        view.setTranslationY(0.0f);
                        this.v = 0.0f;
                        this.w = 0.0f;
                        this.x = true;
                    }
                    Object parent = view.getParent();
                    if ((parent instanceof FrameLayout) && (view2 = (View) parent) != null) {
                        float width = view2.getWidth();
                        float height = view2.getHeight();
                        float f = 2;
                        float f2 = width / f;
                        if (Math.abs(this.s - f2) > 1.0f || Math.abs(this.f6418t - (height / f)) > 1.0f) {
                            view.setPivotX(f2);
                            view.setPivotY(height / f);
                            this.s = view.getPivotX();
                            this.f6418t = view.getPivotY();
                            this.u = true;
                        }
                    }
                }
            }
            RoomContext dataContext2 = getDataContext();
            if (dataContext2 != null && (interfaceC1162204ZtUl1 = dataContext2.Ul1()) != null) {
                C1625106Hu value2 = interfaceC1162204ZtUl1.getValue();
                UIUtils.updateLayoutMargin(this.contentView, -value2.LIZJ, -3, -value2.LIZLLL, -3);
                ((InterfaceC918970Zue) interfaceC1162204ZtUl1.onValueChanged().observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS91S0100000_3((Function1) new LandscapeGestureWidget$onLoad$5$1(this), 464));
            }
        }
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }

    public final void th(Float f, Float f2, Float f3, Float f4) {
        View view;
        ILivePlayerPosition iLivePlayerPosition;
        View view2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setScale ref render view :");
        WeakReference<View> weakReference = this.q;
        ILivePlayerPosition iLivePlayerPosition2 = null;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        sb.append(view);
        sb.append(", layout position :");
        WeakReference<ILivePlayerPosition> weakReference2 = this.r;
        if (weakReference2 != null) {
            iLivePlayerPosition2 = weakReference2.get();
        }
        sb.append(iLivePlayerPosition2);
        sb.append(" scaleX:");
        sb.append(f);
        sb.append(",scaleY:");
        sb.append(f2);
        ALogger.i("LandscapeGestureWidget", StringBuilderCache.release(sb));
        WeakReference<View> weakReference3 = this.q;
        if (weakReference3 != null && (view2 = weakReference3.get()) != null) {
            if (f != null) {
                view2.setScaleX(f.floatValue());
            }
            if (f2 != null) {
                view2.setScaleY(f2.floatValue());
            }
            if (f3 != null) {
                view2.setTranslationX(f3.floatValue());
            }
            if (f4 != null) {
                view2.setTranslationY(f4.floatValue());
            }
        }
        WeakReference<ILivePlayerPosition> weakReference4 = this.r;
        if (weakReference4 != null && (iLivePlayerPosition = weakReference4.get()) != null) {
            if (f != null) {
                iLivePlayerPosition.setScaleX(f.floatValue());
            }
            if (f2 != null) {
                iLivePlayerPosition.setScaleY(f2.floatValue());
            }
            if (f3 != null) {
                iLivePlayerPosition.setTranslationX(f3.floatValue());
            }
            if (f4 != null) {
                iLivePlayerPosition.setTranslationY(f4.floatValue());
            }
        }
    }
}
