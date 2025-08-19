package com.alibaba.gaiax.render.node;

import X.C2296541Eo5;
import android.animation.AnimatorSet;
import android.view.KeyEvent;
import android.view.View;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.render.view.GXIRelease;
import com.alibaba.gaiax.template.GXLayer;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.alibaba.gaiax.template.animation.GXAnimationBinding;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes46.dex */
public final class GXNode {
    public View boxLayoutView;
    public List<Pair<GXTemplateItem, GXTemplateNode>> childTemplateItems;
    public List<GXNode> children;
    public GXINodeEvent event;
    public String id = "";
    public String idPath = "";
    public boolean isAnimating;
    public boolean isNestRoot;
    public boolean isRoot;
    public View lottieView;
    public Map<GXTemplateItem, C2296541Eo5> multiTypeItemComputeCache;
    public GXNode parentNode;
    public AnimatorSet propAnimatorSet;
    public GXStretchNode stretchNode;
    public GXTemplateNode templateNode;
    public View view;

    public final View getBoxLayoutView() {
        return this.boxLayoutView;
    }

    public final List<Pair<GXTemplateItem, GXTemplateNode>> getChildTemplateItems() {
        return this.childTemplateItems;
    }

    public final List<GXNode> getChildren() {
        return this.children;
    }

    public final GXINodeEvent getEvent() {
        return this.event;
    }

    public final String getId() {
        return this.id;
    }

    public final String getIdPath() {
        return this.idPath;
    }

    public final View getLottieView() {
        return this.lottieView;
    }

    public final Map<GXTemplateItem, C2296541Eo5> getMultiTypeItemComputeCache() {
        return this.multiTypeItemComputeCache;
    }

    public final GXNode getParentNode() {
        return this.parentNode;
    }

    public final AnimatorSet getPropAnimatorSet() {
        return this.propAnimatorSet;
    }

    public final View getView() {
        return this.view;
    }

    public final boolean isAnimating() {
        return this.isAnimating;
    }

    public final boolean isNestRoot() {
        return this.isNestRoot;
    }

    public final boolean isRoot() {
        return this.isRoot;
    }

    public final String getCustomViewClass() {
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        return gXTemplateNode.getCustomViewClass();
    }

    public final GXStretchNode getStretchNode() {
        GXStretchNode gXStretchNode = this.stretchNode;
        if (gXStretchNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stretchNode");
        }
        return gXStretchNode;
    }

    public final GXTemplateNode getTemplateNode() {
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        return gXTemplateNode;
    }

    public final String getType() {
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        return gXTemplateNode.getNodeType();
    }

    public final boolean isContainerType() {
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        return gXTemplateNode.isContainerType();
    }

    public final boolean isCustomViewType() {
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        return gXTemplateNode.isCustomType();
    }

    public final boolean isGaiaTemplateType() {
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        return gXTemplateNode.isGaiaTemplateType();
    }

    public final boolean isGridType() {
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        return gXTemplateNode.isGridType();
    }

    public final boolean isIconFontType() {
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        return gXTemplateNode.isIconFontType();
    }

    public final boolean isImageType() {
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        return gXTemplateNode.isImageType();
    }

    public final boolean isProgressType() {
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        return gXTemplateNode.isProgressType();
    }

    public final boolean isRichTextType() {
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        return gXTemplateNode.isRichTextType();
    }

    public final boolean isScrollType() {
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        return gXTemplateNode.isScrollType();
    }

    public final boolean isSliderType() {
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        return gXTemplateNode.isSliderType();
    }

    public final boolean isTextType() {
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        return gXTemplateNode.isTextType();
    }

    public final boolean isViewType() {
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        return gXTemplateNode.isViewType();
    }

    public final void initEventByRegisterCenter() {
        GXINodeEvent gXINodeEventCreate;
        if (this.event == null) {
            GXRegisterCenter.GXIExtensionNodeEvent extensionNodeEvent$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionNodeEvent$GaiaX();
            if (extensionNodeEvent$GaiaX != null) {
                gXINodeEventCreate = extensionNodeEvent$GaiaX.create();
            } else {
                gXINodeEventCreate = null;
            }
            this.event = gXINodeEventCreate;
        }
    }

    public final boolean isNeedLottie() {
        String type;
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        GXAnimationBinding animationBinding = gXTemplateNode.getAnimationBinding();
        if (animationBinding != null && (type = animationBinding.getType()) != null && StringsKt__StringsJVMKt.equals(type, "'LOTTIE'", true)) {
            return true;
        }
        return false;
    }

    public final boolean isNeedShadow() {
        if (isViewType() || isImageType()) {
            GXTemplateNode gXTemplateNode = this.templateNode;
            if (gXTemplateNode == null) {
                Intrinsics.throwUninitializedPropertyAccessException("templateNode");
            }
            if (gXTemplateNode.getCss().getStyle().getBoxShadow() != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void release() {
        this.isAnimating = false;
        this.idPath = "";
        KeyEvent.Callback callback = this.view;
        if (callback instanceof GXIRelease) {
            if (callback != null) {
                ((GXIRelease) callback).release();
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.alibaba.gaiax.render.view.GXIRelease");
            }
        }
        this.view = null;
        this.boxLayoutView = null;
        GXStretchNode gXStretchNode = this.stretchNode;
        if (gXStretchNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stretchNode");
        }
        gXStretchNode.free();
        List<GXNode> list = this.children;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((GXNode) it.next()).release();
            }
        }
        List<GXNode> list2 = this.children;
        if (list2 != null) {
            list2.clear();
        }
        this.parentNode = null;
    }

    public String toString() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GXNode(id='");
        sb.append(this.id);
        sb.append("', idPath='");
        sb.append(this.idPath);
        sb.append("', isRoot=");
        sb.append(this.isRoot);
        sb.append(", isNestRoot=");
        sb.append(this.isNestRoot);
        sb.append(", templateNode=");
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        sb.append(gXTemplateNode);
        sb.append(", stretchNode=");
        GXStretchNode gXStretchNode = this.stretchNode;
        if (gXStretchNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stretchNode");
        }
        sb.append(gXStretchNode);
        sb.append(", children=");
        List<GXNode> list = this.children;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setAnimating(boolean z) {
        this.isAnimating = z;
    }

    public final void setBoxLayoutView(View view) {
        this.boxLayoutView = view;
    }

    public final void setChildTemplateItems(List<Pair<GXTemplateItem, GXTemplateNode>> list) {
        this.childTemplateItems = list;
    }

    public final void setChildren(List<GXNode> list) {
        this.children = list;
    }

    public final void setEvent(GXINodeEvent gXINodeEvent) {
        this.event = gXINodeEvent;
    }

    public final void setLottieView(View view) {
        this.lottieView = view;
    }

    public final void setMultiTypeItemComputeCache(Map<GXTemplateItem, C2296541Eo5> map) {
        this.multiTypeItemComputeCache = map;
    }

    public final void setNestRoot(boolean z) {
        this.isNestRoot = z;
    }

    public final void setParentNode(GXNode gXNode) {
        this.parentNode = gXNode;
    }

    public final void setPropAnimatorSet(AnimatorSet animatorSet) {
        this.propAnimatorSet = animatorSet;
    }

    public final void setRoot(boolean z) {
        this.isRoot = z;
    }

    public final void setView(View view) {
        this.view = view;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setIdPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.idPath = str;
    }

    public final void setStretchNode(GXStretchNode gXStretchNode) {
        Intrinsics.checkNotNullParameter(gXStretchNode, "<set-?>");
        this.stretchNode = gXStretchNode;
    }

    public final void setTemplateNode(GXTemplateNode gXTemplateNode) {
        Intrinsics.checkNotNullParameter(gXTemplateNode, "<set-?>");
        this.templateNode = gXTemplateNode;
    }

    public final void resetTree(GXTemplateContext gxTemplateContext) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        GXTemplateNode gXTemplateNode = this.templateNode;
        if (gXTemplateNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        gXTemplateNode.reset();
        GXStretchNode gXStretchNode = this.stretchNode;
        if (gXStretchNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stretchNode");
        }
        GXTemplateNode gXTemplateNode2 = this.templateNode;
        if (gXTemplateNode2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("templateNode");
        }
        gXStretchNode.reset(gxTemplateContext, gXTemplateNode2);
        List<GXNode> list = this.children;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((GXNode) it.next()).resetTree(gxTemplateContext);
            }
        }
    }

    public final void addChildTemplateItems(GXTemplateItem templateItem, GXTemplateNode visualTemplateNode) {
        Intrinsics.checkNotNullParameter(templateItem, "templateItem");
        Intrinsics.checkNotNullParameter(visualTemplateNode, "visualTemplateNode");
        if (this.childTemplateItems == null) {
            this.childTemplateItems = new ArrayList();
        }
        List<Pair<GXTemplateItem, GXTemplateNode>> list = this.childTemplateItems;
        if (list != null) {
            list.add(new Pair<>(templateItem, visualTemplateNode));
        }
    }

    public final void setIdPath(GXNode gXNode, GXLayer layer) {
        String id;
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.id = layer.getId();
        if (gXNode != null) {
            if (this.idPath.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(gXNode.idPath);
                sb.append('@');
                sb.append(this.idPath);
                sb.append('@');
                sb.append(layer.getId());
                id = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(gXNode.idPath);
                sb2.append('@');
                sb2.append(layer.getId());
                id = StringBuilderCache.release(sb2);
            }
        } else if (this.idPath.length() > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.idPath);
            sb3.append('@');
            sb3.append(layer.getId());
            id = StringBuilderCache.release(sb3);
        } else {
            id = layer.getId();
        }
        this.idPath = id;
    }
}
