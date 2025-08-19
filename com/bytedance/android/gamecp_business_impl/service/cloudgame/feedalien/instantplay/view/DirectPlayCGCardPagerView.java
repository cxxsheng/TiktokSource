package com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.view;

import X.C0XNL;
import X.C1680550tj0;
import X.C2129308Fs;
import X.InterfaceC1680580tj3;
import X.InterfaceC1680610tj6;
import X.RunnableC1680480tit;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.AlignType;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.DirectPlayCloudGameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameInfo;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.datamodel.GameOrientation;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class DirectPlayCGCardPagerView extends FrameLayout implements InterfaceC1680610tj6 {
    public final FrameLayout a;
    public final FrameLayout b;
    public final SimpleDraweeView c;
    public final SimpleDraweeView d;
    public final View e;
    public View f;
    public boolean g;
    public int h;
    public Pair<Integer, Integer> i;
    public String j;
    public final String k;

    @Override // X.InterfaceC1680620tj7
    public final void LIZ() {
    }

    @Override // X.InterfaceC1680620tj7
    public final void LJ() {
    }

    @Override // X.InterfaceC1680620tj7
    public void setContext(C2129308Fs cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
    }

    @Override // X.InterfaceC1680620tj7
    public final void LLLL() {
        LJFF();
    }

    @Override // android.view.View
    public String getTag() {
        return this.k;
    }

    @Override // X.InterfaceC1680620tj7
    public final void onPageSelected() {
        LJFF();
    }

    @Override // X.InterfaceC1680610tj6
    public final void LIZLLL() {
        LJFF();
        this.d.setVisibility(8);
        this.c.setVisibility(8);
        View view = this.f;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final void LJFF() {
        FrameLayout frameLayout;
        View view = this.f;
        if (view != null) {
            if (this.g) {
                frameLayout = this.a;
            } else {
                frameLayout = this.b;
            }
            if (view.getParent() instanceof ViewGroup) {
                ViewParent parent = view.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, view);
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TimonTransmit.android_view_View_post(this, new RunnableC1680480tit(this));
    }

    @Override // X.InterfaceC1680610tj6
    public void setMaskBackground(Pair<Integer, Integer> colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        setBackground(new ColorDrawable(colors.getFirst().intValue()));
    }

    @Override // X.InterfaceC1680610tj6
    public final void LIZIZ(Bitmap bitmap) {
        if (this.g) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, this.f);
            this.c.setVisibility(0);
            LJI(this.c, bitmap);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.b, this.f);
            this.d.setVisibility(0);
            LJI(this.d, bitmap);
        }
        View view = this.f;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1680610tj6
    public final void LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!Intrinsics.areEqual(this.f, view)) {
            if (this.g) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, this.f);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.b, this.f);
            }
            this.f = view;
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.fee7.ins2.v.dir9", "com_bytedance_android_gamecp_business_impl_service_cloudgame_feedalien_instantplay_view_DirectPlayCGCardPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirectPlayCGCardPagerView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = AlignType.CENTER.getValue();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1f90, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jwy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jwz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jw1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jw2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jw0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        final AFLambdaS391S0000000_33 block = AFLambdaS391S0000000_33.get$arr$(9);
        Intrinsics.checkNotNullParameter(block, "block");
        final long j = 500;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new View.OnClickListener(j, block) { // from class: X.04ku
            public final long a;
            public final Function1<? super View, Unit> b;
            public long c;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1230504ku.class.getName());
                    LIZ(this, view);
                }
            }

            {
                Intrinsics.checkNotNullParameter(block, "block");
                this.a = j;
                this.b = block;
            }

            public static void LIZ(ViewOnClickListenerC1230504ku viewOnClickListenerC1230504ku, View v) {
                viewOnClickListenerC1230504ku.getClass();
                Intrinsics.checkNotNullParameter(v, "v");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - viewOnClickListenerC1230504ku.c > viewOnClickListenerC1230504ku.a) {
                    viewOnClickListenerC1230504ku.c = jCurrentTimeMillis;
                    viewOnClickListenerC1230504ku.b.invoke(v);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1230504ku.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.clo1.ut.ThrottleClickListener", "com_bytedance_android_gamecp_business_impl_service_cloudgame_utils_ThrottleClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.k = "DirectPlayCGCardPagerView";
    }

    @Override // X.InterfaceC1680620tj7
    public final void bind(Aweme aweme) {
        String aid;
        String aid2;
        Pair<Integer, Integer> pairLJIIIZ;
        String aid3;
        GameInfo gameInfo;
        GameInfo gameInfo2;
        boolean z;
        String gamecpPlaceholderUrl = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        DirectPlayCloudGameInfo directPlayCloudGameInfoLIZIZ = C1680550tj0.LIZIZ(aid);
        if (directPlayCloudGameInfoLIZIZ != null && (gameInfo2 = directPlayCloudGameInfoLIZIZ.getGameInfo()) != null) {
            if (gameInfo2.getGameOrientation() == GameOrientation.LANDSCAPE.getValue()) {
                z = true;
            } else {
                z = false;
            }
            this.g = z;
            this.h = gameInfo2.getAlignType();
        }
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        InterfaceC1680580tj3 interfaceC1680580tj3LIZJ = C1680550tj0.LIZJ(aid2);
        if (interfaceC1680580tj3LIZJ != null) {
            pairLJIIIZ = interfaceC1680580tj3LIZJ.LJIIIZ();
        } else {
            pairLJIIIZ = null;
        }
        this.i = pairLJIIIZ;
        if (aweme != null) {
            aid3 = aweme.getAid();
        } else {
            aid3 = null;
        }
        DirectPlayCloudGameInfo directPlayCloudGameInfoLIZIZ2 = C1680550tj0.LIZIZ(aid3);
        if (directPlayCloudGameInfoLIZIZ2 != null && (gameInfo = directPlayCloudGameInfoLIZIZ2.getGameInfo()) != null) {
            gamecpPlaceholderUrl = gameInfo.getGamecpPlaceholderUrl();
        }
        this.j = gamecpPlaceholderUrl;
        if (this.g) {
            this.a.setVisibility(0);
            this.b.setVisibility(8);
        } else {
            this.a.setVisibility(8);
            this.b.setVisibility(0);
        }
        TimonTransmit.android_view_View_post(this, new RunnableC1680480tit(this));
    }

    public final void LJI(SimpleDraweeView simpleDraweeView, Bitmap bitmap) {
        Object objCreateFailure;
        if (bitmap == null) {
            String str = this.j;
            if (str != null && str.length() != 0) {
                try {
                    ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                    imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
                    imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
                    imageDecodeOptionsBuilder.setDecodeAllFrames(false);
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(this.j));
                    imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(new ImageDecodeOptions(imageDecodeOptionsBuilder));
                    ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                    pipelineDraweeControllerBuilder.setImageRequest(imageRequestBuild);
                    simpleDraweeView.setController(pipelineDraweeControllerBuilder.build());
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.fee7.ins2.v.dir9", "sepla10", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
                return;
            }
            return;
        }
        simpleDraweeView.setImageBitmap(bitmap);
    }
}
