package X;

import Y.ACListenerS86S0100000_50;
import Y.ARunnableS181S0200000_50;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.panel.guide.ExtraParams;
import com.ss.android.ugc.aweme.sticker.panel.guide.IStickerGuideMob;
import t.TimonTransmit;

/* renamed from: X.1FXe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2312551FXe extends BaseControllerListener<ImageInfo> {
    public final /* synthetic */ FrameLayout LIZ;
    public final /* synthetic */ C2312531FXc LIZIZ;

    public C2312551FXe(C2312531FXc c2312531FXc, FrameLayout frameLayout) {
        this.LIZIZ = c2312531FXc;
        this.LIZ = frameLayout;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        ConstraintLayout constraintLayout;
        C2312531FXc c2312531FXc = this.LIZIZ;
        IStickerGuideMob iStickerGuideMob = c2312531FXc.g;
        if (iStickerGuideMob != null) {
            iStickerGuideMob.LIZ(IStickerGuideMob.StickerGuideType.GIF, c2312531FXc.a, false);
        }
        C2312531FXc c2312531FXc2 = this.LIZIZ;
        if (c2312531FXc2.h && (constraintLayout = c2312531FXc2.e) != null) {
            TimonTransmit.android_view_View_postDelayed(constraintLayout, c2312531FXc2.k, 5000L);
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        View view;
        this.LIZ.setBackgroundResource(R.drawable.__res_0x7f080d93);
        C2312531FXc c2312531FXc = this.LIZIZ;
        ExtraParams extraParams = c2312531FXc.b;
        View view2 = c2312531FXc.c;
        if (view2 != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.y3__res_0x7f0aa38d);
            if (1 == extraParams.manualClose) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS86S0100000_50(c2312531FXc, 1));
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        }
        if (animatable instanceof AnimatedDrawable2) {
            ((AnimatedDrawable2) animatable).setLoopCount(2);
            animatable.start();
            long loopDurationMs = ((AnimatedDrawable2) animatable).getLoopDurationMs();
            if (loopDurationMs > 0 && (view = this.LIZIZ.c) != null) {
                TimonTransmit.android_view_View_postDelayed(view, new ARunnableS181S0200000_50(this, animatable, 3), loopDurationMs * 2);
            }
        }
        C2312531FXc c2312531FXc2 = this.LIZIZ;
        IStickerGuideMob iStickerGuideMob = c2312531FXc2.g;
        if (iStickerGuideMob != null) {
            iStickerGuideMob.LIZ(IStickerGuideMob.StickerGuideType.GIF, c2312531FXc2.a, true);
        }
    }
}
