package com.bytedance.android.livesdk.chatroom.ui;

import X.C917450ZsC;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.config.PrivilegeResolutionAnimConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;

/* loaded from: classes16.dex */
public final class LiveResolutionChangeAnimHolder {
    public final ViewGroup LIZ;
    public final DataCenter LIZIZ;
    public HSImageView LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(461));

    public final void LIZ() {
        HSImageView hSImageView = this.LIZJ;
        if (hSImageView != null) {
            ALambdaS906S0100000_22 aLambdaS906S0100000_22 = new ALambdaS906S0100000_22((View) hSImageView, 181);
            ViewParent parent = hSImageView.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                aLambdaS906S0100000_22.invoke(parent);
            }
        }
    }

    public final void LIZIZ() {
        VideoViewParams videoViewParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        String urlPortrait;
        DataCenter dataCenter = this.LIZIZ;
        Context context = null;
        if (dataCenter != null && (videoViewParams = (VideoViewParams) dataCenter.get("live_render_view_params", (String) null)) != null) {
            HSImageView hSImageView = this.LIZJ;
            if (hSImageView == null) {
                ViewGroup viewGroup = this.LIZ;
                if (viewGroup != null) {
                    context = viewGroup.getContext();
                }
                HSImageView hSImageView2 = new HSImageView(context);
                this.LIZJ = hSImageView2;
                ViewGroup viewGroup2 = this.LIZ;
                if (viewGroup2 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(videoViewParams.a, videoViewParams.b);
                    marginLayoutParams2.topMargin = videoViewParams.c;
                    viewGroup2.addView(hSImageView2, marginLayoutParams2);
                }
            } else {
                ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.width = videoViewParams.a;
                    marginLayoutParams.height = videoViewParams.b;
                    marginLayoutParams.topMargin = videoViewParams.c;
                    HSImageView hSImageView3 = this.LIZJ;
                    if (hSImageView3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView3, marginLayoutParams);
                    }
                } else {
                    return;
                }
            }
            HSImageView hSImageView4 = this.LIZJ;
            if (hSImageView4 != null) {
                UtilityKotlinExtentionsKt.LJIL(hSImageView4);
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                if (videoViewParams.a <= videoViewParams.b ? (urlPortrait = ((PrivilegeResolutionAnimConfig) this.LIZLLL.getValue()).getUrlPortrait()) == null : (urlPortrait = ((PrivilegeResolutionAnimConfig) this.LIZLLL.getValue()).getUrlLandscape()) == null) {
                    urlPortrait = "";
                }
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(urlPortrait);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C917450ZsC(false, AFLambdaS320S0000000_22.get$arr$(462), new ALambdaS853S0100000_22(hSImageView4, 367)));
                hSImageView4.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            }
        }
    }

    public LiveResolutionChangeAnimHolder(ViewGroup viewGroup, DataCenter dataCenter) {
        this.LIZ = viewGroup;
        this.LIZIZ = dataCenter;
    }
}
