package com.bytedance.android.livesdk.interactivity.common.enterAnim;

import X.AbstractC1599830rco;
import X.C0XNL;
import X.C1599290rbw;
import X.C1599560rcN;
import X.C1599650rcW;
import X.C1599860rcr;
import X.C1604330rk4;
import X.C1604370rk8;
import X.C1621630sBy;
import X.C18D6;
import X.InterfaceC1599790rck;
import X.InterfaceC1599800rcl;
import X.InterfaceC1599890rcu;
import X.InterfaceC1599930rcy;
import X.InterfaceC1606730rnw;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.CombinedText;
import com.bytedance.android.live.base.model.message.ComboInfo;
import com.bytedance.android.live.base.model.message.DisplayItem;
import com.bytedance.android.live.base.model.message.IBackground;
import com.bytedance.android.live.base.model.message.INotifyEffectMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.TextItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.fresco.FrescoHackExtKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader;
import com.bytedance.android.livesdk.interactivity.common.combinedtext.CombinedTextRenderView;
import com.bytedance.android.livesdk.interactivity.common.enterAnim.WindScreenCombinedAnimTrayView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class WindScreenCombinedAnimTrayView extends AbstractC1599830rco {
    public final ViewGroup b;
    public final ViewGroup c;
    public final CombinedTextRenderView d;
    public final RadiusHSImageView e;
    public InterfaceC1599890rcu f;
    public InterfaceC1599930rcy g;
    public final CompositeDisposable h;
    public final C1599290rbw i;

    public final InterfaceC1599890rcu getConfigSceneInterceptor() {
        return this.f;
    }

    public final InterfaceC1599930rcy getOnSchemaHandleListener() {
        return this.g;
    }

    @Override // X.AbstractC1599830rco
    public ComboInfo getComboInfo() {
        return this.d.getComboInfo();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h.clear();
    }

    public final void setConfigSceneInterceptor(InterfaceC1599890rcu interfaceC1599890rcu) {
        this.f = interfaceC1599890rcu;
    }

    public final void setOnSchemaHandleListener(InterfaceC1599930rcy interfaceC1599930rcy) {
        this.g = interfaceC1599930rcy;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WindScreenCombinedAnimTrayView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1599830rco
    public final void D1(C1599860rcr c1599860rcr) {
        if (c1599860rcr == null) {
            return;
        }
        setCombineText(c1599860rcr);
        setBackground(c1599860rcr);
    }

    @Override // X.AbstractC1599830rco
    public void setTextSize(float f) {
        C1599290rbw c1599290rbw = this.i;
        C1599560rcN c1599560rcN = new C1599560rcN(f, false, false, 2046);
        c1599290rbw.getClass();
        c1599290rbw.LIZ = c1599560rcN;
    }

    @Override // X.AbstractC1599830rco, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com.enterAnim.WindScreenCombinedAnimTrayView", "com_bytedance_android_livesdk_interactivity_common_enterAnim_WindScreenCombinedAnimTrayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setCombineText(X.C1599860rcr r6) {
        /*
            r5 = this;
            com.bytedance.android.live.base.model.message.INotifyEffectMessage r0 = r6.LJIJ
            if (r0 == 0) goto L61
            com.bytedance.android.live.base.model.message.CombinedText r4 = r0.getCombinedText()
            if (r4 == 0) goto L61
            X.0rcw r3 = r5.a
            if (r3 == 0) goto L1a
            com.bytedance.android.livesdk.interactivity.common.combinedtext.CombinedTextRenderView r2 = r5.d
            kotlin.jvm.internal.ALambdaS863S0100000_32 r1 = new kotlin.jvm.internal.ALambdaS863S0100000_32
            r0 = 257(0x101, float:3.6E-43)
            r1.<init>(r3, r0)
            r2.setOnImageRenderEndCallback(r1)
        L1a:
            com.bytedance.android.live.base.model.message.INotifyEffectMessage r0 = r6.LJIJ
            if (r0 == 0) goto L40
            com.bytedance.android.live.base.model.message.ISceneConfig r0 = r0.getSceneConfig()
            if (r0 == 0) goto L40
            boolean r1 = X.C1599690rca.LIZ(r0)
            r0 = 1
            if (r1 != r0) goto L40
            com.bytedance.android.livesdk.interactivity.common.combinedtext.CombinedTextRenderView r0 = r5.d
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            if (r1 == 0) goto L40
            r0 = 1103626240(0x41c80000, float:25.0)
            int r0 = X.C1621630sBy.LIZJ(r0)
            r1.height = r0
            com.bytedance.android.livesdk.interactivity.common.combinedtext.CombinedTextRenderView r0 = r5.d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
        L40:
            com.bytedance.android.livesdk.interactivity.common.combinedtext.CombinedTextRenderView r1 = r5.d
            X.0rcy r0 = r5.g
            r1.setOnSchemaHandleListener(r0)
            com.bytedance.android.livesdk.interactivity.common.combinedtext.CombinedTextRenderView r3 = r5.d
            X.0rcu r2 = r5.f
            if (r2 == 0) goto L5c
            X.0rbw r1 = r5.i
            com.bytedance.android.live.base.model.message.INotifyEffectMessage r0 = r6.LJIJ
            if (r0 == 0) goto L62
            com.bytedance.android.live.base.model.message.ISceneConfig r0 = r0.getSceneConfig()
        L57:
            r2.LIZ(r1, r0)
            if (r1 != 0) goto L5e
        L5c:
            X.0rbw r1 = r5.i
        L5e:
            r3.LIZ(r4, r1)
        L61:
            return
        L62:
            r0 = 0
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.common.enterAnim.WindScreenCombinedAnimTrayView.setCombineText(X.0rcr):void");
    }

    @Override // X.AbstractC1599830rco
    public final boolean H1(C1604370rk8 onComboListener) {
        List<ITextPiece> pieces;
        TextItem textItem;
        IText text;
        Intrinsics.checkNotNullParameter(onComboListener, "onComboListener");
        CombinedTextRenderView combinedTextRenderView = this.d;
        combinedTextRenderView.getClass();
        Iterator it = ((ArrayList) combinedTextRenderView.b).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) next;
            DisplayItem displayItem = (DisplayItem) pair.getFirst();
            if (displayItem != null && (textItem = displayItem.getTextItem()) != null && (text = textItem.getText()) != null) {
                pieces = text.getPieces();
            } else {
                pieces = null;
            }
            DisplayItem displayItem2 = (DisplayItem) pair.getFirst();
            if (displayItem2 != null && displayItem2.d && pieces != null && pieces.size() == 1) {
                ((InterfaceC1599800rcl) pair.getSecond()).LIZLLL((DisplayItem) pair.getFirst(), onComboListener);
                return true;
            }
            i = i2;
        }
        return false;
    }

    public final void setBackground(final C1599860rcr msg) {
        IBackground background;
        String backgroundColor;
        IBackground background2;
        IImageModel background3;
        Intrinsics.checkNotNullParameter(msg, "msg");
        INotifyEffectMessage iNotifyEffectMessage = msg.LJIJ;
        if (iNotifyEffectMessage != null && (background2 = iNotifyEffectMessage.getBackground()) != null && (background3 = background2.getBackground()) != null) {
            this.c.setBackground(null);
            ResizableImageLoader.Companion companion = ResizableImageLoader.LIZLLL;
            ViewGroup viewGroup = this.c;
            InterfaceC1606730rnw interfaceC1606730rnw = new InterfaceC1606730rnw() { // from class: X.0rcn
                @Override // X.InterfaceC1606730rnw
                public final void onFail() {
                    ALogger.d("WindScreenCombinedAnimTrayView", "error load nine patch");
                    InterfaceC1599910rcw interfaceC1599910rcw = this.LIZ.a;
                    if (interfaceC1599910rcw != null) {
                        interfaceC1599910rcw.LIZ();
                    }
                }

                @Override // X.InterfaceC1606730rnw
                public final void LIZ(NinePatchDrawable ninePatchDrawable) {
                    IBackground background4;
                    IImageModel backgroundEffect;
                    String str;
                    Intrinsics.checkNotNullParameter(ninePatchDrawable, "ninePatchDrawable");
                    InterfaceC1599910rcw interfaceC1599910rcw = this.LIZ.a;
                    if (interfaceC1599910rcw != null) {
                        interfaceC1599910rcw.LIZ();
                    }
                    INotifyEffectMessage iNotifyEffectMessage2 = msg.LJIJ;
                    if (iNotifyEffectMessage2 != null && (background4 = iNotifyEffectMessage2.getBackground()) != null && (backgroundEffect = background4.getBackgroundEffect()) != null) {
                        WindScreenCombinedAnimTrayView windScreenCombinedAnimTrayView = this.LIZ;
                        windScreenCombinedAnimTrayView.getClass();
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        List<String> urls = backgroundEffect.getUrls();
                        if (urls == null || (str = urls.get(0)) == null) {
                            str = "";
                        }
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(str));
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0rd1
                            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                            public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                                AnimatedDrawable2 animatedDrawable2;
                                if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                                    FrescoHackExtKt.setDropFramesFrameScheduler(animatedDrawable2);
                                }
                            }
                        });
                        RxUtilKt.LIZIZ(Single.timer(50L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(windScreenCombinedAnimTrayView, pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build(), 206), 329)), windScreenCombinedAnimTrayView.h);
                    }
                    if (C1414520mnv.LIZ.getValue().booleanValue()) {
                        Rect rect = new Rect();
                        ninePatchDrawable.getPadding(rect);
                        if (this.LIZ.d.getPaddingLeft() == 0 && rect.left < UtilityKotlinExtentionsKt.LJIIJ(4)) {
                            this.LIZ.c.setPadding(UtilityKotlinExtentionsKt.LJIIJ(4), rect.top, rect.right, rect.bottom);
                        }
                    }
                }
            };
            companion.getClass();
            ResizableImageLoader.Companion.LIZ(viewGroup, background3, interfaceC1606730rnw, 0.0f);
            return;
        }
        Drawable background4 = this.c.getBackground();
        Intrinsics.checkNotNullExpressionValue(background4, "getBackground(...)");
        INotifyEffectMessage iNotifyEffectMessage2 = msg.LJIJ;
        if (iNotifyEffectMessage2 != null && (background = iNotifyEffectMessage2.getBackground()) != null && (backgroundColor = background.getBackgroundColor()) != null) {
            ((GradientDrawable) background4).setColor(C18D6.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FAA14F"), backgroundColor));
        }
    }

    @Override // X.AbstractC1599830rco
    public final void I1(int i, int i2) {
        C1599290rbw c1599290rbw = this.i;
        C1599650rcW c1599650rcW = new C1599650rcW(i, i2);
        c1599290rbw.getClass();
        c1599290rbw.LIZIZ = c1599650rcW;
    }

    @Override // X.AbstractC1599830rco
    public final void E1(CombinedText nextCombo, final C1604330rk4 onComboListener) {
        ComboInfo comboInfo;
        ComboInfo comboInfo2;
        Intrinsics.checkNotNullParameter(nextCombo, "nextCombo");
        Intrinsics.checkNotNullParameter(onComboListener, "onComboListener");
        CombinedTextRenderView combinedTextRenderView = this.d;
        combinedTextRenderView.getClass();
        CombinedText combinedText = combinedTextRenderView.a;
        if (combinedText != null && (comboInfo = combinedText.getComboInfo()) != null && (comboInfo2 = nextCombo.getComboInfo()) != null) {
            if (!Intrinsics.areEqual(comboInfo2.getComboSeq(), comboInfo.getComboSeq())) {
                onComboListener.LIZIZ();
                return;
            }
            if (comboInfo2.getComboOrder() <= comboInfo.getComboOrder()) {
                onComboListener.LIZIZ();
                return;
            }
            List<DisplayItem> displayItems = nextCombo.getDisplayItems();
            if (displayItems == null) {
                return;
            }
            if (((ArrayList) combinedTextRenderView.b).size() != displayItems.size()) {
                onComboListener.LIZIZ();
                return;
            }
            combinedTextRenderView.a = nextCombo;
            if (!(displayItems instanceof Collection) || !displayItems.isEmpty()) {
                Iterator<T> it = displayItems.iterator();
                while (it.hasNext()) {
                    if (((DisplayItem) it.next()).isComboFresh()) {
                        Iterator it2 = ((ArrayList) combinedTextRenderView.b).iterator();
                        int i = 0;
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            Pair pair = (Pair) next;
                            if (i < displayItems.size()) {
                                DisplayItem displayItem = displayItems.get(i);
                                if (((DisplayItem) pair.getFirst()).isEqualTypeItem(displayItem) && displayItem.isComboFresh()) {
                                    ((InterfaceC1599800rcl) pair.getSecond()).LJIIZILJ(displayItem, new InterfaceC1599790rck(onComboListener) { // from class: X.0rch
                                        public final InterfaceC1599790rck LIZ;
                                        public boolean LIZIZ;
                                        public boolean LIZJ;

                                        @Override // X.InterfaceC1599790rck
                                        public final void LIZ() {
                                            if (!this.LIZIZ) {
                                                this.LIZ.LIZ();
                                                this.LIZIZ = true;
                                            }
                                        }

                                        @Override // X.InterfaceC1599790rck
                                        public final void LIZIZ() {
                                            if (!this.LIZJ && this.LIZIZ) {
                                                this.LIZ.LIZIZ();
                                                this.LIZJ = true;
                                            }
                                        }

                                        {
                                            Intrinsics.checkNotNullParameter(onComboListener, "actual");
                                            this.LIZ = onComboListener;
                                        }
                                    }, false);
                                }
                            }
                            i = i2;
                        }
                        return;
                    }
                }
            }
            onComboListener.LIZIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindScreenCombinedAnimTrayView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = new CompositeDisposable();
        this.i = new C1599290rbw(new C1599560rcN(UtilityKotlinExtentionsKt.getSp(14), true, false, 1918), new C1599650rcW(UtilityKotlinExtentionsKt.LJIIJ(18), UtilityKotlinExtentionsKt.LJIIJ(18)));
        ViewGroup.inflate(context, R.layout.__res_0x7f0d43b6, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.awx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d8t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d8s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (CombinedTextRenderView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.blg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (RadiusHSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        setMaxWidth(C1621630sBy.LJJI() - C1621630sBy.LIZJ(12.0f));
    }
}
