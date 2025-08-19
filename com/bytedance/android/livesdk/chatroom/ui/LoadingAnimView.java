package com.bytedance.android.livesdk.chatroom.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.ui.LoadingAnimView;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes34.dex */
public class LoadingAnimView extends FrameLayout {
    public HSImageView a;
    public HSImageView b;
    public TextView c;
    public Animatable d;
    public Animatable e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public Drawable j;
    public Drawable k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6352m;

    public final void LIZJ() {
        Animatable animatable = this.d;
        if (animatable != null && animatable.isRunning()) {
            this.d.stop();
        }
        Animatable animatable2 = this.e;
        if (animatable2 != null && animatable2.isRunning()) {
            this.e.stop();
        }
    }

    public final void LIZIZ() {
        Animatable animatable = this.d;
        if (animatable != null && !animatable.isRunning()) {
            this.d.start();
            this.c.setVisibility(0);
        }
        Animatable animatable2 = this.e;
        if (animatable2 != null && !animatable2.isRunning()) {
            this.e.start();
            this.c.setVisibility(0);
        }
    }

    public final void LIZ() throws Throwable {
        AbstractDraweeController abstractDraweeControllerBuild;
        AbstractDraweeController abstractDraweeControllerBuild2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d4296, this, true);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pyv);
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pw5);
        BaseControllerListener baseControllerListener = new BaseControllerListener() { // from class: X.06mz
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                super.onFinalImageSet(str, obj, animatable);
                LoadingAnimView loadingAnimView = this.LIZ;
                loadingAnimView.d = animatable;
                if (animatable instanceof Drawable) {
                    loadingAnimView.j = (Drawable) animatable;
                }
                int i = loadingAnimView.l;
                Drawable drawable = loadingAnimView.j;
                if (drawable != null) {
                    drawable.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
                }
                Drawable drawable2 = loadingAnimView.k;
                if (drawable2 != null) {
                    drawable2.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
                }
                TextView textView = loadingAnimView.c;
                if (textView != null) {
                    textView.setTextColor(i);
                }
                if (loadingAnimView.f6352m) {
                    loadingAnimView.LIZIZ();
                } else {
                    loadingAnimView.LIZJ();
                }
            }
        };
        if (SlowFuncOpt.isEnableLoadingUi()) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(this.h);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
            abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        } else {
            Uri webpUri = OfflineImageUtils.getWebpUri(this.f);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setUri(webpUri);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(baseControllerListener);
            abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build();
        }
        this.a.setController(abstractDraweeControllerBuild);
        this.b = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pxw);
        BaseControllerListener baseControllerListener2 = new BaseControllerListener() { // from class: X.06n0
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                super.onFinalImageSet(str, obj, animatable);
                LoadingAnimView loadingAnimView = this.LIZ;
                loadingAnimView.e = animatable;
                if (animatable instanceof Drawable) {
                    loadingAnimView.k = (Drawable) animatable;
                }
                int i = loadingAnimView.l;
                Drawable drawable = loadingAnimView.j;
                if (drawable != null) {
                    drawable.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
                }
                Drawable drawable2 = loadingAnimView.k;
                if (drawable2 != null) {
                    drawable2.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
                }
                TextView textView = loadingAnimView.c;
                if (textView != null) {
                    textView.setTextColor(i);
                }
                if (loadingAnimView.f6352m) {
                    loadingAnimView.LIZIZ();
                } else {
                    loadingAnimView.LIZJ();
                }
            }
        };
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (SlowFuncOpt.isEnableLoadingUi()) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder3 = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder3.setUri(this.i);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder3.setControllerListener(baseControllerListener2);
            abstractDraweeControllerBuild2 = pipelineDraweeControllerBuilderNewDraweeControllerBuilder3.build();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("local time = ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            ALogger.i("LoadingAnimView", StringBuilderCache.release(sb));
        } else {
            Uri webpUri2 = OfflineImageUtils.getWebpUri(this.g);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder4 = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder4.setUri(webpUri2);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder4.setControllerListener(baseControllerListener2);
            abstractDraweeControllerBuild2 = pipelineDraweeControllerBuilderNewDraweeControllerBuilder4.build();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("remote time = ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            ALogger.i("LoadingAnimView", StringBuilderCache.release(sb2));
        }
        this.b.setController(abstractDraweeControllerBuild2);
    }

    public void setColor(int i) {
        if (i == 0) {
            return;
        }
        this.l = i;
        Drawable drawable = this.j;
        if (drawable != null) {
            drawable.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        }
        Drawable drawable2 = this.k;
        if (drawable2 != null) {
            drawable2.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    public LoadingAnimView(Context context) throws Throwable {
        super(context);
        this.f = "/common/ttlive_ic_loading_center.webp";
        this.g = "/common/ttlive_ic_loading_point.webp";
        this.h = "asset://com.ss.android.ies.live.sdk/ttlive_ic_loading_center.webp";
        this.i = "asset://com.ss.android.ies.live.sdk/ttlive_ic_loading_point.webp";
        this.l = -1;
        LIZ();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.LoadingAnimView", "com_bytedance_android_livesdk_chatroom_ui_LoadingAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LoadingAnimView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        this.f = "/common/ttlive_ic_loading_center.webp";
        this.g = "/common/ttlive_ic_loading_point.webp";
        this.h = "asset://com.ss.android.ies.live.sdk/ttlive_ic_loading_center.webp";
        this.i = "asset://com.ss.android.ies.live.sdk/ttlive_ic_loading_point.webp";
        this.l = -1;
        LIZ();
    }
}
