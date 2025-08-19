package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.xigua.AccessibilityUtils;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.bytedance.android.ec.core.widget.RoundedFrameLayout;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15VA, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15VA extends RoundedFrameLayout implements InterfaceC20567115Te {
    public final ViewGroup a;
    public final View b;
    public final ECStatusView c;
    public ECVideoView d;
    public ECVideoPlayer e;
    public AbstractC20568415Tr f;
    public int g;
    public Function2<? super Integer, ? super Integer, Unit> h;

    @Override // X.InterfaceC20567115Te
    public ECVideoPlayerView getECSimVideoView() {
        return null;
    }

    @Override // X.InterfaceC20567115Te
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC20567115Te
    public ECVideoView getECVideoView() {
        return this.d;
    }

    public final ECVideoView getVideoView() {
        return this.d;
    }

    @Override // X.InterfaceC20567115Te
    public final void pause() {
        ECVideoPlayer eCVideoPlayer = this.e;
        if (eCVideoPlayer != null) {
            eCVideoPlayer.LJIIJ();
        }
    }

    @Override // X.InterfaceC20567115Te
    public final void release() {
        ECVideoPlayer eCVideoPlayer = this.e;
        if (eCVideoPlayer != null) {
            eCVideoPlayer.LJIIL();
        }
    }

    @Override // X.InterfaceC20567115Te
    public final void stop() {
        ECVideoPlayer eCVideoPlayer = this.e;
        if (eCVideoPlayer != null) {
            eCVideoPlayer.LJIJ();
        }
    }

    @Override // X.InterfaceC20567115Te
    public final boolean isPlaying() {
        ECVideoPlayer eCVideoPlayer = this.e;
        if (eCVideoPlayer != null) {
            return eCVideoPlayer.LJFF();
        }
        return false;
    }

    @Override // X.InterfaceC20567115Te
    public final void LIZIZ() {
        AbstractC20568415Tr abstractC20568415Tr = this.f;
        if (abstractC20568415Tr != null && !abstractC20568415Tr.a) {
            Function2<? super Integer, ? super Integer, Unit> function2 = this.h;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(abstractC20568415Tr.LJI()), Integer.valueOf(this.g));
            }
            abstractC20568415Tr.a = true;
        }
    }

    public final void setVideoView(ECVideoView eCVideoView) {
        this.d = eCVideoView;
    }

    public final void LIZ(boolean z) {
        if (z) {
            ECStatusView eCStatusView = this.c;
            if (eCStatusView != null) {
                eCStatusView.showLoading();
                return;
            }
            return;
        }
        ECStatusView eCStatusView2 = this.c;
        if (eCStatusView2 == null) {
            return;
        }
        eCStatusView2.reset();
    }

    @Override // X.InterfaceC20567115Te
    public final void LJJJJ(boolean z) {
        if (!NetworkUtils.isWifi(getContext())) {
            return;
        }
        View view = this.b;
        if (view != null) {
            view.setVisibility(8);
        }
        ECVideoPlayer eCVideoPlayer = this.e;
        if (eCVideoPlayer != null && eCVideoPlayer.LJ()) {
            View view2 = this.b;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            ECVideoPlayer eCVideoPlayer2 = this.e;
            if (eCVideoPlayer2 != null) {
                eCVideoPlayer2.LJIIJJI();
                return;
            }
            return;
        }
        View view3 = this.b;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        ECVideoPlayer eCVideoPlayer3 = this.e;
        if (eCVideoPlayer3 == null) {
            return;
        }
        eCVideoPlayer3.LJIIJJI();
    }

    @Override // com.bytedance.android.ec.core.widget.RoundedFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentItemVideoView", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentItemVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15VA(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = -1;
        C344460DVp.LIZ.getClass();
        if (C344460DVp.LIZJ) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d03, this, true);
        } else {
            PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0d03, this, true);
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eet);
        this.a = viewGroup;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eew);
        ECStatusView eCStatusView = (ECStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eev);
        this.c = eCStatusView;
        ECVideoView eCVideoView = new ECVideoView(context, null, 6);
        this.d = eCVideoView;
        if (viewGroup != null) {
            viewGroup.addView(eCVideoView, 0, new ViewGroup.LayoutParams(-1, -1));
        }
        if (eCStatusView != null) {
            eCStatusView.setEmptyViewAndErrorView(context, null, null);
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ECVideoPlayer eCVideoPlayer = new ECVideoPlayer(context2, AVScene.CONTENT_COMMENT_ITEM);
        ECVideoView eCVideoView2 = this.d;
        if (eCVideoView2 != null) {
            eCVideoView2.setPlayer(eCVideoPlayer);
        }
        this.e = eCVideoPlayer;
        eCVideoPlayer.LIZ(new InterfaceC20268814Cl() { // from class: X.15VI
            @Override // X.InterfaceC20268814Cl
            public final void onError(Error error) {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onIdle() {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onProgressUpdate(int i2, int i3) {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onRelease() {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onVideoSizeChanged(int i2, int i3) {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onBuffering() {
                this.a.LIZ(true);
            }

            @Override // X.InterfaceC20268814Cl
            public final void onPreparing() {
                this.a.LIZ(true);
            }

            @Override // X.InterfaceC20268814Cl
            public final void onPaused() {
                View view = this.a.b;
                if (view != null) {
                    view.setVisibility(0);
                }
            }

            @Override // X.InterfaceC20268814Cl
            public final void onPlayCompleted() {
                View view = this.a.b;
                if (view != null) {
                    view.setVisibility(0);
                }
            }

            @Override // X.InterfaceC20268814Cl
            public final void onPlaying() {
                View view = this.a.b;
                if (view != null) {
                    view.setVisibility(8);
                }
                this.a.LIZ(false);
            }

            @Override // X.InterfaceC20268814Cl
            public final void onRenderStart() {
                View view = this.a.b;
                if (view != null) {
                    view.setVisibility(8);
                }
                this.a.LIZ(false);
            }
        });
    }

    @Override // X.InterfaceC20567115Te
    public final void LJJJJI(final AbstractC20568415Tr mediaInfo, final int i, int i2, final InterfaceC549920Lal interfaceC549920Lal, final Function2<? super Integer, ? super Integer, Unit> function2) {
        ECVideoPlayer eCVideoPlayer;
        TTVideoEngine tTVideoEngine;
        ECVideoPlayer eCVideoPlayer2;
        TTVideoEngine tTVideoEngine2;
        Intrinsics.checkNotNullParameter(mediaInfo, "mediaInfo");
        this.f = mediaInfo;
        this.g = i;
        this.h = function2;
        ViewGroup viewGroup = this.a;
        ViewGroup.LayoutParams layoutParams = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.LayoutParams) && layoutParams != null) {
            layoutParams.width = i2;
            layoutParams.height = i2;
            ViewGroup viewGroup2 = this.a;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
            }
        }
        ViewGroup viewGroup3 = this.a;
        if (viewGroup3 != null) {
            C047V.LIZ(viewGroup3, 4.0f, 4.0f, 4.0f, 4.0f);
        }
        PromotionVideoInfo promotionVideoInfoLJII = mediaInfo.LJII();
        if (promotionVideoInfoLJII != null) {
            ECVideoView eCVideoView = this.d;
            if (eCVideoView != null) {
                eCVideoView.setCoverUrl(promotionVideoInfoLJII.getPosterUrl());
            }
            String mainUrl = promotionVideoInfoLJII.getMainUrl();
            if (mainUrl.length() == 0) {
                mainUrl = promotionVideoInfoLJII.getBackupUrl();
            }
            ECVideoPlayer eCVideoPlayer3 = this.e;
            if (eCVideoPlayer3 != null) {
                eCVideoPlayer3.LJIIZILJ(mainUrl);
            }
            if (ECSettingKeys.getCOMMENT_ADD_COOKIE()) {
                String cookie = CookieManager.getInstance().getCookie(mainUrl);
                if (StringUtilsKt.isNonNullOrEmpty(cookie) && (eCVideoPlayer2 = this.e) != null && (tTVideoEngine2 = eCVideoPlayer2.b) != null) {
                    tTVideoEngine2.setCustomHeader("Cookie", cookie);
                }
                String userToken = ((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).getIECHostUserService().getUserToken();
                if (userToken != null && (eCVideoPlayer = this.e) != null && (tTVideoEngine = eCVideoPlayer.b) != null) {
                    tTVideoEngine.setCustomHeader("X-Tt-Token", userToken);
                }
            }
        }
        ViewGroup viewGroup4 = this.a;
        if (viewGroup4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup4, new View.OnClickListener() { // from class: X.0Lam
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC549930Lam.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC549930Lam viewOnClickListenerC549930Lam, View view) {
                    String simpleName;
                    AbstractC20568415Tr abstractC20568415Tr = mediaInfo;
                    if (abstractC20568415Tr != null) {
                        InterfaceC549920Lal interfaceC549920Lal2 = interfaceC549920Lal;
                        C15VA c15va = this;
                        if (interfaceC549920Lal2 != null) {
                            interfaceC549920Lal2.LIZ(abstractC20568415Tr, abstractC20568415Tr.LJ(), c15va, String.valueOf(abstractC20568415Tr.LIZIZ()));
                        }
                    }
                    AbstractC20568415Tr abstractC20568415Tr2 = mediaInfo;
                    if (!abstractC20568415Tr2.a) {
                        Function2<Integer, Integer, Unit> function22 = function2;
                        if (function22 != null) {
                            function22.invoke(Integer.valueOf(abstractC20568415Tr2.LJI()), Integer.valueOf(i));
                        }
                        mediaInfo.a = true;
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC549930Lam.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentItemVideoView$bindVideo$3", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentItemVideoView$bindVideo$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AccessibilityUtils.setContentDescriptionWithButtonType(this.a, companion.getString(context, R.string.__res_0x7f1116cb, String.valueOf(this.g + 1)));
    }
}
