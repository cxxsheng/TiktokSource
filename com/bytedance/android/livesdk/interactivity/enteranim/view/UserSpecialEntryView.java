package com.bytedance.android.livesdk.interactivity.enteranim.view;

import X.C0XNL;
import X.C1147740frd;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class UserSpecialEntryView extends FrameLayout {
    public static final /* synthetic */ int h = 0;
    public final SimpleDraweeView a;
    public final TextView b;
    public final View c;
    public final View d;
    public final HSImageView e;
    public int f;
    public final C1147740frd g;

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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.ent10.v.UserSpecialEntryView", "com_bytedance_android_livesdk_interactivity_enteranim_view_UserSpecialEntryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0frd] */
    public UserSpecialEntryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4323, this);
        this.a = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bm__res_0x7f0a0ef9);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bom);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bn0);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bo2);
        this.e = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bo6);
        this.g = new ControllerListener<ImageInfo>() { // from class: X.0frd
            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageFailed(String str, Throwable th) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String str) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onSubmit(String str, Object obj) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final /* bridge */ /* synthetic */ void onIntermediateImageSet(String str, ImageInfo imageInfo) {
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0049  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // com.facebook.drawee.controller.ControllerListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onFinalImageSet(java.lang.String r5, com.facebook.imagepipeline.image.ImageInfo r6, android.graphics.drawable.Animatable r7) {
                /*
                    r4 = this;
                    com.facebook.imagepipeline.image.ImageInfo r6 = (com.facebook.imagepipeline.image.ImageInfo) r6
                    if (r6 == 0) goto L55
                    int r3 = r6.getWidth()
                    int r2 = r6.getHeight()
                    if (r3 <= 0) goto L10
                    if (r2 > 0) goto L36
                L10:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "Invalid image info received: (w="
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = ",h="
                    r1.append(r0)
                    r1.append(r2)
                    r0 = 41
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "UserSpecialEntryView"
                    com.bytedance.android.live.core.log.ALogger.e(r0, r1)
                    r3 = 540(0x21c, float:7.57E-43)
                    r2 = 32
                L36:
                    r0 = 1107296256(0x42000000, float:32.0)
                    int r0 = X.C1621630sBy.LIZJ(r0)
                    float r1 = (float) r0
                    float r0 = (float) r2
                    float r1 = r1 / r0
                    com.bytedance.android.livesdk.interactivity.enteranim.view.UserSpecialEntryView r2 = r4.LIZ
                    float r0 = (float) r3
                    float r0 = r0 * r1
                    int r1 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
                    if (r2 == 0) goto L54
                    android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
                    if (r0 == 0) goto L51
                    r0.width = r1
                L51:
                    r2.requestLayout()
                L54:
                    return
                L55:
                    r3 = 0
                    r2 = 0
                    goto L10
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1147740frd.onFinalImageSet(java.lang.String, java.lang.Object, android.graphics.drawable.Animatable):void");
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa A[EDGE_INSN: B:60:0x00aa->B:44:0x00aa BREAK  A[LOOP:0: B:37:0x008a->B:63:0x008a], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage r8, X.C1587540rIz r9) {
        /*
            r7 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "colorConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.bytedance.android.livesdk.message.model.IMemberMessage$IEffectConfigBean r0 = r8.LJIIJ
            r3 = 1
            if (r0 == 0) goto Lcb
            int r1 = r0.getType()
            r0 = 3
            if (r1 != r0) goto Lcb
            com.bytedance.android.livesdk.message.model.IMemberMessage$IEffectConfigBean r0 = r8.LJIIJ
            r6 = 0
            if (r0 == 0) goto Lca
            com.bytedance.android.live.api.IImageModel r0 = r0.getTextIcon()
            if (r0 == 0) goto Lca
            com.bytedance.android.livesdk.message.model.IMemberMessage$IEffectConfigBean r0 = r8.LJIIJ
            if (r0 == 0) goto Lc9
            com.bytedance.android.live.api.IImageModel r0 = r0.getTextIcon()
            if (r0 == 0) goto Lc9
            java.lang.String r2 = X.C0L55.LIZ(r0)
            if (r2 == 0) goto Lc9
            int r0 = r2.length()
            if (r0 == 0) goto Lc9
            com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r1 = com.facebook.drawee.backends.pipeline.Fresco.newDraweeControllerBuilder()
            r1.setUri(r2)
            r1.setAutoPlayAnimations(r3)
            X.0frd r0 = r7.g
            r1.setControllerListener(r0)
            com.facebook.drawee.controller.AbstractDraweeController r1 = r1.build()
            com.facebook.drawee.view.SimpleDraweeView r0 = r7.a
            if (r0 == 0) goto L51
            r0.setController(r1)
        L51:
            com.bytedance.android.livesdk.message.model.IMemberMessage$IEffectConfigBean r0 = r8.LJIIJ
            if (r0 == 0) goto Lc6
            com.bytedance.android.live.base.model.message.IText r2 = r0.getText()
            if (r2 == 0) goto Lc7
            java.lang.String r0 = r2.getDefaultPattern()
            X.0rKC r0 = X.C1596160rWt.LJI(r0, r2, r9)
            android.text.Spannable r1 = r0.LIZ
        L65:
            android.widget.TextView r0 = r7.b
            if (r0 == 0) goto L6c
            r0.setText(r1)
        L6c:
            com.bytedance.android.livesdk.message.model.IMemberMessage$IEffectConfigBean r0 = r8.LJIIJ
            if (r0 == 0) goto Lc4
            int r0 = r0.getStayTime()
        L74:
            r7.f = r0
            r0 = 269(0x10d, float:3.77E-43)
            kotlin.jvm.internal.AFLambdaS390S0000000_32 r5 = kotlin.jvm.internal.AFLambdaS390S0000000_32.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS390S0000000_32 r5 = (kotlin.jvm.internal.AFLambdaS390S0000000_32) r5
            if (r2 == 0) goto Laa
            java.util.List r0 = r2.getPieces()
            if (r0 == 0) goto Laa
            java.util.Iterator r4 = r0.iterator()
        L8a:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Laa
            java.lang.Object r3 = r4.next()
            r2 = r3
            com.bytedance.android.live.base.model.message.ITextPiece r2 = (com.bytedance.android.live.base.model.message.ITextPiece) r2
            int r1 = r2.getType()
            com.bytedance.android.live.base.model.message.PieceType r0 = com.bytedance.android.live.base.model.message.PieceType.USER
            int r0 = r0.getPieceType()
            if (r1 != r0) goto L8a
            java.lang.Object r0 = r5.invoke(r2)
            if (r0 == 0) goto L8a
            r6 = r3
        Laa:
            java.lang.Object r1 = r5.invoke(r6)
            com.bytedance.android.live.api.IImageModel r1 = (com.bytedance.android.live.api.IImageModel) r1
            if (r1 == 0) goto Lba
            com.bytedance.android.live.core.widget.HSImageView r0 = r7.e
            if (r0 == 0) goto Lb9
            com.bytedance.android.live.core.utils.ImageLoader.LJFF(r0, r1)
        Lb9:
            return
        Lba:
            com.bytedance.android.live.core.widget.HSImageView r1 = r7.e
            if (r1 == 0) goto Lb9
            r0 = 8
            r1.setVisibility(r0)
            return
        Lc4:
            r0 = 0
            goto L74
        Lc6:
            r2 = r6
        Lc7:
            r1 = r6
            goto L65
        Lc9:
            return
        Lca:
            return
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.enteranim.view.UserSpecialEntryView.LIZ(com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage, X.0rIz):void");
    }
}
