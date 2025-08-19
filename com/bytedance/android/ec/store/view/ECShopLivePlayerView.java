package com.bytedance.android.ec.store.view;

import X.C0XNL;
import X.C505980Jm5;
import X.RunnableC613540NvB;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub;
import com.bytedance.android.ec.adapter.api.model.ECLiveMode;
import com.bytedance.android.ec.adapter.api.player.ECLiveRequest;
import com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient;
import com.bytedance.android.ec.adapter.api.player.IECPlayerView;
import com.bytedance.android.ec.adapter.api.player.IECPlayerViewService;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.LiveUtil;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopLivePlayerView extends FrameLayout implements ByteXGenericLifecycleObserver {
    public final ECDraweeView a;
    public IECPlayerView b;
    public String c;
    public String d;
    public String e;
    public String f;
    public Boolean g;
    public final RunnableC613540NvB h;

    public static /* synthetic */ void getStartPlayAction$annotations() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onPageResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPagePause();
            return;
        }
        if (event == Lifecycle.Event.ON_STOP) {
            onPageStop();
        } else if (event == Lifecycle.Event.ON_START) {
            onPageStart();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onPageDestroy();
        }
    }

    public final void LIZLLL() {
        this.a.setVisibility(0);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onPageStart() {
        LIZIZ("onPageStart");
        if (ViewCompat.isAttachedToWindow(this)) {
            LJ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private final void onPageStop() {
        LIZIZ("onPageStop");
        LJFF();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onPageDestroy() {
        IECLivePlayerClient playerClient;
        LIZIZ("onPageDestroy");
        IECPlayerView iECPlayerView = this.b;
        if (iECPlayerView != null && (playerClient = iECPlayerView.getPlayerClient()) != null) {
            playerClient.release();
        }
        this.b = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onPagePause() {
        IECLivePlayerClient playerClient;
        LIZIZ("onPagePause");
        IECPlayerView iECPlayerView = this.b;
        if (iECPlayerView != null && (playerClient = iECPlayerView.getPlayerClient()) != null) {
            playerClient.stop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onPageResume() {
        IECLivePlayerClient playerClient;
        LIZIZ("onPageResume");
        IECPlayerView iECPlayerView = this.b;
        if (iECPlayerView != null && (playerClient = iECPlayerView.getPlayerClient()) != null) {
            playerClient.resume();
        }
    }

    public final void LJ() {
        LIZIZ("startPlay");
        IECPlayerView iECPlayerView = this.b;
        if (iECPlayerView == null) {
            LIZ();
        } else {
            LJI(iECPlayerView.getPlayerClient());
        }
    }

    public final void LJFF() {
        IECLivePlayerClient playerClient;
        LIZIZ("stopPlay");
        IECPlayerView iECPlayerView = this.b;
        if (iECPlayerView != null && (playerClient = iECPlayerView.getPlayerClient()) != null) {
            playerClient.stop();
        }
    }

    public final void LIZ() {
        IAdapterService iAdapterService;
        IECPlayerViewService playerViewService;
        if (!LiveUtil.INSTANCE.isLivePluginInstalled()) {
            return;
        }
        LIZLLL();
        String str = this.c;
        if (str != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (playerViewService = iAdapterService.getPlayerViewService()) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            IECPlayerView playView$default = IECPlayerViewService.DefaultImpls.getPlayView$default(playerViewService, context, null, 0, str, "ec_feed_shop", false, false, null, null, 384, null);
            if (playView$default != null) {
                playView$default.setScaleType(2);
                playView$default.getView().setVisibility(0);
                if (playView$default.getPlayerClient().isPlaying()) {
                    playView$default.getPlayerClient().resumePlay();
                } else {
                    LJI(playView$default.getPlayerClient());
                }
                this.b = playView$default;
                if (getChildCount() > 1) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this, getChildCount() - 1);
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                addView(playView$default.getView(), layoutParams);
                if (playView$default.getPlayerClient().isPlaying()) {
                    LIZJ();
                    this.a.setVisibility(8);
                }
            }
        }
    }

    public final void LIZJ() {
        IECLivePlayerClient playerClient;
        IECPlayerView iECPlayerView = this.b;
        if (iECPlayerView != null && (playerClient = iECPlayerView.getPlayerClient()) != null) {
            IECRoomEventHub eventHub = playerClient.getEventHub();
            eventHub.getFirstFrame().observe(playerClient.getLifecycleOwner(), new C505980Jm5(new ALambdaS898S0100000_14(this, 31)));
            eventHub.getStopped().observe(playerClient.getLifecycleOwner(), new C505980Jm5(new ALambdaS898S0100000_14(this, 32)));
            eventHub.getReleased().observe(playerClient.getLifecycleOwner(), new C505980Jm5(new ALambdaS898S0100000_14(this, 33)));
            eventHub.getPlayComplete().observe(playerClient.getLifecycleOwner(), new C505980Jm5(new ALambdaS898S0100000_14(this, 34)));
            eventHub.getLiveEnd().observe(playerClient.getLifecycleOwner(), new C505980Jm5(new ALambdaS898S0100000_14(this, 35)));
            eventHub.getPlayerMediaError().observe(playerClient.getLifecycleOwner(), new C505980Jm5(new ALambdaS898S0100000_14(this, 36)));
        }
    }

    public final void LIZIZ(String str) {
        ECLogService.INSTANCE.tag("ECShopLivePlayerView").i(str);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECShopLivePlayerView", "com_bytedance_android_ec_store_view_ECShopLivePlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(IECLivePlayerClient iECLivePlayerClient) {
        boolean zBooleanValue;
        String str = ECSettingKeys.getEC_LIVE_PLAYER_DEFAULT_RESOLUTION_CONFIG().get("ec_feed_shop");
        if (str == null) {
            str = ECSettingKeys.getEC_LIVE_PLAYER_DEFAULT_RESOLUTION().get("ec_feed_shop");
        }
        ECLiveRequest.Builder builder = new ECLiveRequest.Builder();
        String str2 = this.d;
        if (str2 == null) {
            str2 = "";
        }
        builder.streamData(str2);
        if (str != null) {
            builder.resolution(str);
        }
        builder.streamType(ECLiveMode.MEDIA);
        Boolean bool = this.g;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        builder.mute(zBooleanValue);
        builder.preview(true);
        ECLiveRequest eCLiveRequestBuild = builder.build();
        if (iECLivePlayerClient != null) {
            iECLivePlayerClient.stream(eCLiveRequestBuild, new ALambdaS898S0100000_14(this, 37));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0NvB] */
    public ECShopLivePlayerView(Context context, LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
        GenericDraweeHierarchy hierarchy = eCDraweeView.getHierarchy();
        if (hierarchy != null) {
            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        }
        addView(eCDraweeView, new ViewGroup.LayoutParams(-1, -1));
        this.a = eCDraweeView;
        this.h = new Runnable() { // from class: X.0NvB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ();
            }
        };
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0NvA
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.LIZIZ("onAttach");
                Lazy lazy = UIUtils.LIZ;
                UIUtils.LIZIZ().post(this.a.h);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.LIZIZ("onDetach");
                Lazy lazy = UIUtils.LIZ;
                QmiHandler.removeCallbacks2(UIUtils.LIZIZ(), this.a.h);
                this.a.LJFF();
            }
        });
    }
}
