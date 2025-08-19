package com.alibaba.gaiax.adapter;

import android.animation.Animator;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.alibaba.gaiax.api.GXIEventListener;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.model.GXAnimation;
import com.alibaba.gaiax.model.GXTemplateData;
import com.alibaba.gaiax.render.node.GXNode;
import com.alibaba.gaiax.template.GXIExpression;
import com.alibaba.gaiax.template.animation.GXDefaultAnimatorListener;
import com.alibaba.gaiax.template.animation.GXLottieAnimation;
import com.alibaba.gaiax.template.factory.GXExpressionFactory;
import com.alibaba.gaiax.utils.JsonExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXAdapterLottieAnimation extends GXLottieAnimation {
    private final String localAppendJson(String str) {
        if (str != null && !StringsKt__StringsJVMKt.endsWith$default(str, ".json", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(".json");
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    /* renamed from: com.alibaba.gaiax.adapter.GXAdapterLottieAnimation$remotePlay$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2427401 implements LottieListener<LottieComposition> {
        public final /* synthetic */ LottieTask $downloadTask;
        public final /* synthetic */ JSONObject $gxAnimationData;
        public final /* synthetic */ GXNode $gxNode;
        public final /* synthetic */ GXIExpression $gxState;
        public final /* synthetic */ GXTemplateContext $gxTemplateContext;
        public final /* synthetic */ JSONObject $gxTemplateData;
        public final /* synthetic */ int $loopCount;
        public final /* synthetic */ LottieAnimationView $lottieView;

        @Override // com.airbnb.lottie.LottieListener
        public void onResult(LottieComposition lottieComposition) {
            boolean z;
            this.$downloadTask.removeListener(this);
            GXNode gXNode = this.$gxNode;
            if (lottieComposition != null) {
                z = true;
            } else {
                z = false;
            }
            gXNode.setAnimating(z);
            if (lottieComposition != null) {
                this.$lottieView.setComposition(lottieComposition);
                this.$lottieView.setRepeatCount(this.$loopCount);
                this.$lottieView.addAnimatorListener(new GXDefaultAnimatorListener() { // from class: com.alibaba.gaiax.adapter.GXAdapterLottieAnimation$remotePlay$1$onResult$$inlined$let$lambda$1
                    public DelegateAnimatorListener _d_p;

                    @Override // com.alibaba.gaiax.template.animation.GXDefaultAnimatorListener, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        GXIEventListener eventListener;
                        this.this$0.$gxNode.setAnimating(true);
                        GXTemplateData templateData = this.this$0.$gxTemplateContext.getTemplateData();
                        if (templateData != null && (eventListener = templateData.getEventListener()) != null) {
                            GXAnimation gXAnimation = new GXAnimation();
                            gXAnimation.setState("START");
                            gXAnimation.setNodeId(this.this$0.$gxNode.getId());
                            gXAnimation.setView(this.this$0.$lottieView);
                            gXAnimation.setAnimationParams(this.this$0.$gxAnimationData);
                            eventListener.onAnimationEvent(gXAnimation);
                        }
                    }

                    @Override // com.alibaba.gaiax.template.animation.GXDefaultAnimatorListener, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) throws JSONException {
                        Object objExpression;
                        GXIEventListener eventListener;
                        this.this$0.$gxNode.setAnimating(false);
                        this.this$0.$lottieView.removeAllAnimatorListeners();
                        this.this$0.$lottieView.removeAllUpdateListeners();
                        this.this$0.$lottieView.removeAllLottieOnCompositionLoadedListener();
                        this.this$0.$lottieView.setProgress(1.0f);
                        GXExpressionFactory gXExpressionFactory = GXExpressionFactory.INSTANCE;
                        GXIExpression gXIExpression = this.this$0.$gxState;
                        if (gXIExpression != null) {
                            objExpression = gXIExpression.expression();
                        } else {
                            objExpression = null;
                        }
                        String strValuePath = gXExpressionFactory.valuePath(objExpression);
                        if (strValuePath != null) {
                            JsonExt.INSTANCE.setValueExt(this.this$0.$gxTemplateData, strValuePath, Boolean.FALSE);
                        }
                        GXTemplateData templateData = this.this$0.$gxTemplateContext.getTemplateData();
                        if (templateData != null && (eventListener = templateData.getEventListener()) != null) {
                            GXAnimation gXAnimation = new GXAnimation();
                            gXAnimation.setState("END");
                            gXAnimation.setNodeId(this.this$0.$gxNode.getId());
                            gXAnimation.setView(this.this$0.$lottieView);
                            gXAnimation.setAnimationParams(this.this$0.$gxAnimationData);
                            eventListener.onAnimationEvent(gXAnimation);
                        }
                    }
                });
                this.$lottieView.setClickable(false);
                this.$lottieView.playAnimation();
            }
        }

        public C2427401(LottieTask lottieTask, GXNode gXNode, LottieAnimationView lottieAnimationView, int i, GXIExpression gXIExpression, JSONObject jSONObject, GXTemplateContext gXTemplateContext, JSONObject jSONObject2) {
            this.$downloadTask = lottieTask;
            this.$gxNode = gXNode;
            this.$lottieView = lottieAnimationView;
            this.$loopCount = i;
            this.$gxState = gXIExpression;
            this.$gxTemplateData = jSONObject;
            this.$gxTemplateContext = gXTemplateContext;
            this.$gxAnimationData = jSONObject2;
        }
    }

    private final void localInitLottieLocalResourceDir(String str, LottieAnimationView lottieAnimationView) {
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null);
        if (iIndexOf$default > 0) {
            if (str != null) {
                String strSubstring = str.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                if (strSubstring.length() > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strSubstring);
                    sb.append("/images/");
                    lottieAnimationView.setImageAssetsFolder(StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
    }

    @Override // com.alibaba.gaiax.template.animation.GXLottieAnimation, com.alibaba.gaiax.template.animation.GXIAnimation
    public void executeAnimation(GXIExpression gXIExpression, GXIExpression gXIExpression2, GXTemplateContext gxTemplateContext, GXNode gxNode, JSONObject gxTemplateData) {
        Object objValue;
        Object objValue2;
        Object objValue3;
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxNode, "gxNode");
        Intrinsics.checkNotNullParameter(gxTemplateData, "gxTemplateData");
        Object obj = null;
        if (gXIExpression2 != null) {
            objValue = gXIExpression2.value(gxTemplateData);
        } else {
            objValue = null;
        }
        if (!(objValue instanceof JSONObject)) {
            objValue = null;
        }
        JSONObject jSONObject = (JSONObject) objValue;
        GXIExpression gxRemoteUri = getGxRemoteUri();
        if (gxRemoteUri != null) {
            objValue2 = gxRemoteUri.value(gxTemplateData);
        } else {
            objValue2 = null;
        }
        if (!(objValue2 instanceof String)) {
            objValue2 = null;
        }
        String str = (String) objValue2;
        if (str != null) {
            remotePlay(gxTemplateContext, gxNode, gxTemplateData, gXIExpression, jSONObject, str, getLoopCount());
            return;
        }
        GXIExpression gxLocalUri = getGxLocalUri();
        if (gxLocalUri != null) {
            objValue3 = gxLocalUri.value(gxTemplateData);
        } else {
            objValue3 = null;
        }
        if (objValue3 instanceof String) {
            obj = objValue3;
        }
        String str2 = (String) obj;
        if (str2 != null) {
            localPlay(gxTemplateContext, gxNode, gxTemplateData, gXIExpression, jSONObject, str2, getLoopCount());
        }
    }

    private final void localPlay(final GXTemplateContext gXTemplateContext, final GXNode gXNode, final JSONObject jSONObject, final GXIExpression gXIExpression, final JSONObject jSONObject2, String str, int i) {
        View view;
        View lottieView = gXNode.getLottieView();
        if (!(lottieView instanceof LottieAnimationView)) {
            lottieView = null;
        }
        final LottieAnimationView lottieAnimationView = (LottieAnimationView) lottieView;
        if ((lottieAnimationView == null || !lottieAnimationView.isAnimating()) && !gXNode.isAnimating() && lottieAnimationView != null && lottieAnimationView.getVisibility() == 0 && (view = gXNode.getView()) != null && view.getVisibility() == 0) {
            localInitLottieLocalResourceDir(str, lottieAnimationView);
            lottieAnimationView.removeAllAnimatorListeners();
            lottieAnimationView.removeAllUpdateListeners();
            lottieAnimationView.removeAllLottieOnCompositionLoadedListener();
            lottieAnimationView.setAnimation(localAppendJson(str));
            lottieAnimationView.setRepeatCount(i);
            lottieAnimationView.addAnimatorListener(new GXDefaultAnimatorListener() { // from class: com.alibaba.gaiax.adapter.GXAdapterLottieAnimation.localPlay.1
                public DelegateAnimatorListener _d_p;

                @Override // com.alibaba.gaiax.template.animation.GXDefaultAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    GXIEventListener eventListener;
                    GXTemplateData templateData = gXTemplateContext.getTemplateData();
                    if (templateData != null && (eventListener = templateData.getEventListener()) != null) {
                        GXAnimation gXAnimation = new GXAnimation();
                        gXAnimation.setState("START");
                        gXAnimation.setNodeId(gXNode.getId());
                        gXAnimation.setView(lottieAnimationView);
                        gXAnimation.setAnimationParams(jSONObject2);
                        eventListener.onAnimationEvent(gXAnimation);
                    }
                }

                @Override // com.alibaba.gaiax.template.animation.GXDefaultAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) throws JSONException {
                    Object objExpression;
                    GXIEventListener eventListener;
                    gXNode.setAnimating(false);
                    lottieAnimationView.removeAllAnimatorListeners();
                    lottieAnimationView.removeAllUpdateListeners();
                    lottieAnimationView.removeAllLottieOnCompositionLoadedListener();
                    lottieAnimationView.setProgress(1.0f);
                    GXExpressionFactory gXExpressionFactory = GXExpressionFactory.INSTANCE;
                    GXIExpression gXIExpression2 = gXIExpression;
                    if (gXIExpression2 != null) {
                        objExpression = gXIExpression2.expression();
                    } else {
                        objExpression = null;
                    }
                    String strValuePath = gXExpressionFactory.valuePath(objExpression);
                    if (strValuePath != null) {
                        JsonExt.INSTANCE.setValueExt(jSONObject, strValuePath, Boolean.FALSE);
                    }
                    GXTemplateData templateData = gXTemplateContext.getTemplateData();
                    if (templateData != null && (eventListener = templateData.getEventListener()) != null) {
                        GXAnimation gXAnimation = new GXAnimation();
                        gXAnimation.setState("END");
                        gXAnimation.setNodeId(gXNode.getId());
                        gXAnimation.setView(lottieAnimationView);
                        gXAnimation.setAnimationParams(jSONObject2);
                        eventListener.onAnimationEvent(gXAnimation);
                    }
                }
            });
            lottieAnimationView.setClickable(false);
            lottieAnimationView.playAnimation();
        }
    }

    private final void remotePlay(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject, GXIExpression gXIExpression, JSONObject jSONObject2, String str, int i) {
        View lottieView = gXNode.getLottieView();
        if (!(lottieView instanceof LottieAnimationView)) {
            lottieView = null;
        }
        LottieAnimationView lottieAnimationView = (LottieAnimationView) lottieView;
        if ((lottieAnimationView != null && lottieAnimationView.isAnimating()) || gXNode.isAnimating() || lottieAnimationView == null) {
            return;
        }
        lottieAnimationView.removeAllAnimatorListeners();
        lottieAnimationView.removeAllUpdateListeners();
        lottieAnimationView.removeAllLottieOnCompositionLoadedListener();
        gXNode.setAnimating(true);
        LottieTask<LottieComposition> lottieTaskFromUrl = LottieCompositionFactory.fromUrl(lottieAnimationView.getContext(), str);
        lottieTaskFromUrl.addListener(new C2427401(lottieTaskFromUrl, gXNode, lottieAnimationView, i, gXIExpression, jSONObject, gXTemplateContext, jSONObject2));
    }
}
