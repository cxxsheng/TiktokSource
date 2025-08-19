package com.bytedance.android.ec.core.widget.liveboxview;

import X.C0XNL;
import X.C613680NvP;
import X.C613700NvR;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.player.ECLiveRequest;
import com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient;
import com.bytedance.android.ec.adapter.api.player.IECPlayerView;
import com.bytedance.android.ec.adapter.api.player.IECPlayerViewService;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class HybridLiveBoxView extends IHybridLiveBoxView implements View.OnAttachStateChangeListener {
    public static final C613700NvR Companion = new Object() { // from class: X.0NvR
    };
    public final AttributeSet attrs;
    public final int defStyleAttr;
    public int initScaleType;
    public C613680NvP mallLiveData;
    public boolean mute;
    public IECPlayerView playerView;
    public String posterUrl;
    public SimpleDraweeView posterView;
    public String qualities;
    public String roomID;
    public final Lazy smoothEnterRoom$delegate;
    public final Lazy smoothEnterRoomWithAnim$delegate;
    public String streamData;

    private final void enterRoom(Map<String, ? extends Object> map) {
    }

    public boolean com_bytedance_android_ec_core_widget_liveboxview_HybridLiveBoxView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ec_core_widget_liveboxview_HybridLiveBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void saveFrameV2(Function2<? super Map<String, ? extends Object>, ? super Bitmap, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final int getDefStyleAttr() {
        return this.defStyleAttr;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void destroy() {
        releasePlayerClient("live card destroy");
    }

    private final boolean getSmoothEnterRoom() {
        return ((Boolean) this.smoothEnterRoom$delegate.getValue()).booleanValue();
    }

    private final boolean getSmoothEnterRoomWithAnim() {
        return ((Boolean) this.smoothEnterRoomWithAnim$delegate.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public boolean playing() {
        IECLivePlayerClient playerClient;
        IECPlayerView iECPlayerView = this.playerView;
        if (iECPlayerView == null || (playerClient = iECPlayerView.getPlayerClient()) == null || !playerClient.isPlaying()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void setStreamData(String str) {
        this.streamData = str;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void setPoster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        this.posterUrl = poster;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void setRoomID(String roomID) {
        Intrinsics.checkNotNullParameter(roomID, "roomID");
        this.roomID = roomID;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HybridLiveBoxView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void enterDetail(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        enterRoom(params);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        setSharePlayer(false);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        releasePlayerClient("live card on detach");
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void setVolume(float f) {
        IECLivePlayerClient playerClient;
        IECPlayerView iECPlayerView = this.playerView;
        if (iECPlayerView != null && (playerClient = iECPlayerView.getPlayerClient()) != null) {
            playerClient.setPlayerVolume(f);
        }
    }

    private final void runOnMainThread(final Function0<Unit> function0) {
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0JZZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        } else {
            function0.invoke();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void setMute(boolean z) {
        IECLivePlayerClient playerClient;
        IECLivePlayerClient playerClient2;
        if (z) {
            IECPlayerView iECPlayerView = this.playerView;
            if (iECPlayerView != null && (playerClient2 = iECPlayerView.getPlayerClient()) != null) {
                playerClient2.mute();
            }
        } else {
            IECPlayerView iECPlayerView2 = this.playerView;
            if (iECPlayerView2 != null && (playerClient = iECPlayerView2.getPlayerClient()) != null) {
                playerClient.unmute();
            }
        }
        this.mute = z;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void switchResolution(String resolution) {
        IECLivePlayerClient playerClient;
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        this.qualities = resolution;
        IECPlayerView iECPlayerView = this.playerView;
        if (iECPlayerView != null && (playerClient = iECPlayerView.getPlayerClient()) != null) {
            playerClient.switchResolution(resolution);
        }
    }

    public final C613680NvP parseLiveData(String liveData) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        try {
            return (C613680NvP) GsonUtil.LIZ().fromJson(liveData, C613680NvP.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.w.liv465.hyb24", "palivd", "java/lang/Throwable", ProfileManager.VERSION);
            throw new RuntimeException("Error while parse liveData.");
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void setLiveData(String liveData) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        C613680NvP liveData2 = parseLiveData(liveData);
        this.mallLiveData = liveData2;
        String strLIZ = null;
        if (liveData2 != null) {
            strLIZIZ = liveData2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        this.streamData = strLIZIZ;
        C613680NvP c613680NvP = this.mallLiveData;
        if (c613680NvP != null) {
            strLIZ = c613680NvP.LIZ();
        }
        this.roomID = strLIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void handleObjectfit(String objectfit) {
        Intrinsics.checkNotNullParameter(objectfit, "objectfit");
        int iHashCode = objectfit.hashCode();
        if (iHashCode != -1183789060) {
            if (iHashCode != 94852023) {
                if (iHashCode == 951526612 && objectfit.equals("contain")) {
                    this.initScaleType = 1;
                    this.posterView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                }
            } else if (objectfit.equals("cover")) {
                this.initScaleType = 2;
                this.posterView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
        } else if (objectfit.equals("inside")) {
            this.initScaleType = 0;
            this.posterView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_INSIDE);
        }
        IHybridLiveBoxView.handlePoster$default(this, false, 1, null);
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void handlePoster(boolean z) {
        IECPlayerView iECPlayerView;
        IECHostFrescoService iECHostFrescoService;
        IECLivePlayerClient playerClient;
        if (z) {
            this.posterView.setVisibility(8);
            return;
        }
        if (TextUtils.isEmpty(this.posterUrl) || ((iECPlayerView = this.playerView) != null && (playerClient = iECPlayerView.getPlayerClient()) != null && playerClient.isPlaying())) {
            this.posterView.setVisibility(8);
            return;
        }
        this.posterView.setVisibility(0);
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if (iECHostService != null && (iECHostFrescoService = iECHostService.getIECHostFrescoService()) != null) {
            iECHostFrescoService.bindImage(this.posterView, this.posterUrl);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void releasePlayerClient(String str) {
        Integer numValueOf;
        IECPlayerView iECPlayerView;
        IECLivePlayerClient playerClient;
        IECLivePlayerClient playerClient2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try to release the player[");
        IECPlayerView iECPlayerView2 = this.playerView;
        if (iECPlayerView2 != null && (playerClient2 = iECPlayerView2.getPlayerClient()) != null) {
            numValueOf = Integer.valueOf(playerClient2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("], invoke scene: ");
        sb.append(str);
        sb.append(", sharePlayer: ");
        sb.append(getSharePlayer());
        Logger.i("ec_mall_homepage_live_card_preview_log_tag", StringBuilderCache.release(sb));
        if (!getSharePlayer() && (iECPlayerView = this.playerView) != null && (playerClient = iECPlayerView.getPlayerClient()) != null) {
            playerClient.release();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void stopPlayerClient(String str) {
        Integer numValueOf;
        IECPlayerView iECPlayerView;
        IECLivePlayerClient playerClient;
        IECLivePlayerClient playerClient2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try to stop the player[");
        IECPlayerView iECPlayerView2 = this.playerView;
        if (iECPlayerView2 != null && (playerClient2 = iECPlayerView2.getPlayerClient()) != null) {
            numValueOf = Integer.valueOf(playerClient2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("], invoke scene: ");
        sb.append(str);
        sb.append(", sharePlayer: ");
        sb.append(getSharePlayer());
        Logger.i("ec_mall_homepage_live_card_preview_log_tag", StringBuilderCache.release(sb));
        if (!getSharePlayer() && (iECPlayerView = this.playerView) != null && (playerClient = iECPlayerView.getPlayerClient()) != null) {
            playerClient.stop();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void stream(Function2<? super String, ? super Map<String, ? extends Object>, Unit> sendCustomEvents) {
        IECLivePlayerClient playerClient;
        Intrinsics.checkNotNullParameter(sendCustomEvents, "sendCustomEvents");
        if (TextUtils.isEmpty(this.streamData)) {
            return;
        }
        String str = this.roomID;
        if (str == null) {
            str = "0";
        }
        createPlayer(str, this.initScaleType);
        ECLiveRequest.Builder builder = new ECLiveRequest.Builder();
        builder.mute(this.mute);
        String str2 = this.streamData;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        builder.streamData(str2);
        String str4 = this.qualities;
        if (str4 != null) {
            str3 = str4;
        }
        builder.resolution(str3);
        HybridAppInfoService hybridAppInfoService = HybridAppInfoService.INSTANCE;
        if (hybridAppInfoService.isToutiao() || hybridAppInfoService.isFanqieXS() || hybridAppInfoService.isFanqieShortSeries()) {
            builder.enterLiveSource("order_center");
        }
        builder.preview(true);
        ECLiveRequest eCLiveRequestBuild = builder.build();
        IECPlayerView iECPlayerView = this.playerView;
        if (iECPlayerView != null && (playerClient = iECPlayerView.getPlayerClient()) != null) {
            playerClient.stream(eCLiveRequestBuild, new ALambdaS475S0200000_2(this, (HybridLiveBoxView) sendCustomEvents, (Function2<? super String, ? super Map<String, ? extends Object>, Unit>) 0));
        }
    }

    public static boolean com_bytedance_android_ec_core_widget_liveboxview_HybridLiveBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(HybridLiveBoxView hybridLiveBoxView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(hybridLiveBoxView.com_bytedance_android_ec_core_widget_liveboxview_HybridLiveBoxView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, hybridLiveBoxView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.liv465.hyb24", "com_bytedance_android_ec_core_widget_liveboxview_HybridLiveBoxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void createPlayer(String str, int i) {
        ViewParent parent;
        ViewGroup viewGroup;
        FrameLayout view;
        IECPlayerViewService playerViewService;
        FrameLayout view2;
        FrameLayout view3;
        if (TextUtils.equals("0", str)) {
            return;
        }
        releasePlayerClient("before createPlayer");
        IECPlayerView iECPlayerView = this.playerView;
        IECPlayerView playView$default = null;
        if (iECPlayerView != null && (view3 = iECPlayerView.getView()) != null) {
            parent = view3.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (Intrinsics.areEqual(viewGroup, this) && viewGroup != null) {
            IECPlayerView iECPlayerView2 = this.playerView;
            if (iECPlayerView2 != null) {
                view2 = iECPlayerView2.getView();
            } else {
                view2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view2);
        }
        ECSdk eCSdk = ECSdk.INSTANCE;
        if (eCSdk.isInitialized()) {
            IAdapterService iAdapterService = (IAdapterService) eCSdk.getService(IAdapterService.class);
            if (iAdapterService != null && (playerViewService = iAdapterService.getPlayerViewService()) != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                playView$default = IECPlayerViewService.DefaultImpls.getPlayView$default(playerViewService, context, this.attrs, this.defStyleAttr, str, "ec_mall_homepage_live_card_preview", false, false, null, null, 480, null);
            }
            this.playerView = playView$default;
        }
        IECPlayerView iECPlayerView3 = this.playerView;
        if (iECPlayerView3 != null) {
            iECPlayerView3.setScaleType(i);
        }
        IECPlayerView iECPlayerView4 = this.playerView;
        if (iECPlayerView4 != null && (view = iECPlayerView4.getView()) != null) {
            view.setVisibility(0);
        }
        IECPlayerView iECPlayerView5 = this.playerView;
        if (iECPlayerView5 == null) {
            return;
        }
        Intrinsics.checkNotNull(iECPlayerView5);
        addView(iECPlayerView5.getView(), -1, -1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HybridLiveBoxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.defStyleAttr = i;
        this.initScaleType = 2;
        this.posterView = new SimpleDraweeView(context);
        this.smoothEnterRoomWithAnim$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(20));
        this.smoothEnterRoom$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(19));
        addView(this.posterView, -1, -1);
        addOnAttachStateChangeListener(this);
    }
}
