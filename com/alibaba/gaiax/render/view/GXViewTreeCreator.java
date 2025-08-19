package com.alibaba.gaiax.render.view;

import X.C2296541Eo5;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.render.node.GXNode;
import com.alibaba.gaiax.render.view.basic.GXShadowLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXViewTreeCreator extends GXViewTreeMerger<View> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXViewTreeCreator(GXTemplateContext gxTemplateContext, GXNode rootNode) {
        super(gxTemplateContext, rootNode);
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(rootNode, "rootNode");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.alibaba.gaiax.render.view.GXViewTreeMerger
    public View withRootView$GaiaX(GXTemplateContext context, GXNode node, C2296541Eo5 layout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(layout, "layout");
        View viewCreateView = GXViewFactory.INSTANCE.createView(context.getContext(), getRootNode().getType(), getRootNode().getCustomViewClass());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCreateView, GXViewLayoutParamsUtils.INSTANCE.createLayoutParams(getRootNode(), layout, 0.0f, 0.0f));
        getRootNode().setView(viewCreateView);
        return viewCreateView;
    }

    @Override // com.alibaba.gaiax.render.view.GXViewTreeMerger
    public View withChildView$GaiaX(GXTemplateContext context, View parentMergeView, String childType, String str, GXNode childNode, C2296541Eo5 childLayout, float f, float f2) {
        View viewCreateView;
        View view;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentMergeView, "parentMergeView");
        Intrinsics.checkNotNullParameter(childType, "childType");
        Intrinsics.checkNotNullParameter(childNode, "childNode");
        Intrinsics.checkNotNullParameter(childLayout, "childLayout");
        if (childNode.isNeedShadow()) {
            View viewCreateView2 = GXViewFactory.INSTANCE.createView(context.getContext(), "shadow", null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCreateView2, GXViewLayoutParamsUtils.INSTANCE.createLayoutParams(childNode, childLayout, f, f2));
            childNode.setBoxLayoutView(viewCreateView2);
            if (!(viewCreateView2 instanceof GXShadowLayout)) {
                view = null;
            } else {
                view = viewCreateView2;
            }
            GXShadowLayout gXShadowLayout = (GXShadowLayout) view;
            if (gXShadowLayout != null) {
                gXShadowLayout.setStyle(childNode.getTemplateNode().getCss().getStyle());
            }
            if (parentMergeView instanceof ViewGroup) {
                ((ViewGroup) parentMergeView).addView(viewCreateView2);
            }
        }
        GXViewFactory gXViewFactory = GXViewFactory.INSTANCE;
        View viewCreateView3 = gXViewFactory.createView(context.getContext(), childType, str);
        GXViewLayoutParamsUtils gXViewLayoutParamsUtils = GXViewLayoutParamsUtils.INSTANCE;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCreateView3, gXViewLayoutParamsUtils.createLayoutParams(childNode, childLayout, f, f2));
        childNode.setView(viewCreateView3);
        boolean z = parentMergeView instanceof ViewGroup;
        if (z) {
            ((ViewGroup) parentMergeView).addView(viewCreateView3);
        }
        if (childNode.isNeedLottie() && (viewCreateView = gXViewFactory.createView(context.getContext(), "lottie", null)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCreateView, gXViewLayoutParamsUtils.createLayoutParams(childNode, childLayout, f, f2));
            childNode.setLottieView(viewCreateView);
            if (z) {
                ((ViewGroup) parentMergeView).addView(viewCreateView);
            }
        }
        return viewCreateView3;
    }
}
