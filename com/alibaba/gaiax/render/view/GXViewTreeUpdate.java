package com.alibaba.gaiax.render.view;

import X.C2296541Eo5;
import android.view.View;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.render.node.GXNode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class GXViewTreeUpdate extends GXViewTreeMerger<View> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXViewTreeUpdate(GXTemplateContext context, GXNode rootNode) {
        super(context, rootNode);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootNode, "rootNode");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.alibaba.gaiax.render.view.GXViewTreeMerger
    public View withRootView$GaiaX(GXTemplateContext context, GXNode node, C2296541Eo5 layout) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(layout, "layout");
        View view = node.getView();
        if (view != null) {
            GXViewLayoutParamsUtils.INSTANCE.updateLayoutParams(view, layout, 0.0f, 0.0f);
            return view;
        }
        return null;
    }

    @Override // com.alibaba.gaiax.render.view.GXViewTreeMerger
    public View withChildView$GaiaX(GXTemplateContext context, View parentMergeView, String childType, String str, GXNode childNode, C2296541Eo5 childLayout, float f, float f2) {
        View lottieView;
        View boxLayoutView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentMergeView, "parentMergeView");
        Intrinsics.checkNotNullParameter(childType, "childType");
        Intrinsics.checkNotNullParameter(childNode, "childNode");
        Intrinsics.checkNotNullParameter(childLayout, "childLayout");
        View view = childNode.getView();
        if (view != null) {
            if (childNode.isNeedShadow() && (boxLayoutView = childNode.getBoxLayoutView()) != null) {
                GXViewLayoutParamsUtils.INSTANCE.updateLayoutParams(boxLayoutView, childLayout, f, f2);
            }
            if (childNode.isNeedLottie() && (lottieView = childNode.getLottieView()) != null) {
                GXViewLayoutParamsUtils.INSTANCE.updateLayoutParams(lottieView, childLayout, f, f2);
            }
            GXViewLayoutParamsUtils.INSTANCE.updateLayoutParams(view, childLayout, f, f2);
            return view;
        }
        return null;
    }
}
