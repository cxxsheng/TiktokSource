package com.bytedance.android.live.broadcastgame.opengame.view;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ProjectionScreenDialog extends CommonBottomDialog {
    public HSImageView anchorImg;
    public HSImageView audienceImg;
    public Function0<Unit> castGameToAudience;
    public TextView castScreenButton;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a4d;
    }

    public final Function0<Unit> getCastGameToAudience() {
        return this.castGameToAudience;
    }

    private final void addCastScreenButtonClickListener() {
        TextView textView = this.castScreenButton;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 287));
        }
    }

    private final void configView() {
        this.castScreenButton = (TextView) findViewById(R.id.c7l);
        this.anchorImg = (HSImageView) findViewById(R.id.am3);
        this.audienceImg = (HSImageView) findViewById(R.id.a63);
        HSImageView hSImageView = this.anchorImg;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/cast_screen_anchor_view.png");
        setImage(hSImageView, StringBuilderCache.release(sb));
        HSImageView hSImageView2 = this.audienceImg;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb2.append("/obj/live-android/cast_screen_audience_view.png");
        setImage(hSImageView2, StringBuilderCache.release(sb2));
        addCastScreenButtonClickListener();
    }

    public final void setCastGameToAudience(Function0<Unit> function0) {
        this.castGameToAudience = function0;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        configView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProjectionScreenDialog(Context context, Function0<Unit> function0) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.castGameToAudience = function0;
    }

    private final void setImage(HSImageView hSImageView, String str) {
        if (hSImageView != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setUri(Uri.parse(str));
            hSImageView.setController(pipelineDraweeControllerBuilder.build());
            GenericDraweeHierarchy hierarchy = hSImageView.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setFailureImage(R.drawable.__res_0x7f086f9e);
            }
        }
    }
}
