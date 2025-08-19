package com.alibaba.gaiax.render.view;

import X.C2296541Eo5;
import android.view.View;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.render.node.GXNode;
import com.alibaba.gaiax.render.node.GXTemplateNode;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public abstract class GXViewTreeMerger<T> {
    public final GXTemplateContext gxTemplateContext;
    public final GXNode rootNode;

    public abstract T withChildView$GaiaX(GXTemplateContext gXTemplateContext, T t2, String str, String str2, GXNode gXNode, C2296541Eo5 c2296541Eo5, float f, float f2);

    public abstract T withRootView$GaiaX(GXTemplateContext gXTemplateContext, GXNode gXNode, C2296541Eo5 c2296541Eo5);

    public final GXTemplateContext getGxTemplateContext() {
        return this.gxTemplateContext;
    }

    public final GXNode getRootNode() {
        return this.rootNode;
    }

    public final View build() {
        C2296541Eo5 layoutByBind = this.rootNode.getStretchNode().getLayoutByBind();
        if (layoutByBind == null && (layoutByBind = this.rootNode.getStretchNode().getLayoutByCreate()) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Stretch layout info is null gxTemplateContext = ");
            sb.append(this.gxTemplateContext);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        T tWithRootView$GaiaX = withRootView$GaiaX(this.gxTemplateContext, this.rootNode, layoutByBind);
        if (tWithRootView$GaiaX != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(layoutByBind);
            createMergedViewTree(this.gxTemplateContext, this.rootNode, tWithRootView$GaiaX, arrayList);
            View view = this.rootNode.getView();
            if (view != null) {
                return view;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Create root view error, not found root view gxTemplateContext = ");
            sb2.append(this.gxTemplateContext);
            throw new IllegalArgumentException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Create root view error gxTemplateContext = ");
        sb3.append(this.gxTemplateContext);
        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
    }

    public GXViewTreeMerger(GXTemplateContext gxTemplateContext, GXNode rootNode) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(rootNode, "rootNode");
        this.gxTemplateContext = gxTemplateContext;
        this.rootNode = rootNode;
    }

    private final void createMergedViewTree(GXTemplateContext gXTemplateContext, GXNode gXNode, T t2, List<C2296541Eo5> list) {
        List<GXNode> children = gXNode.getChildren();
        if (children != null) {
            for (GXNode gXNode2 : children) {
                GXTemplateNode templateNode = gXNode2.getTemplateNode();
                C2296541Eo5 layoutByBind = gXNode2.getStretchNode().getLayoutByBind();
                if (layoutByBind == null) {
                    layoutByBind = gXNode2.getStretchNode().getLayoutByCreate();
                }
                if (layoutByBind != null) {
                    String nodeType = templateNode.getLayer().getNodeType();
                    String customNodeClass = templateNode.getLayer().getCustomNodeClass();
                    boolean zIsCanBeMergedType = templateNode.isCanBeMergedType();
                    if (zIsCanBeMergedType && templateNode.getCss().getStyle().isEmptyStyle() && ((templateNode.getVisualTemplateNode() == null || templateNode.getVisualTemplateNode().getCss().getStyle().isEmptyStyle()) && templateNode.getAnimationBinding() == null && templateNode.getEventBinding() == null && templateNode.getDataBinding() == null && templateNode.getTrackBinding() == null)) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(list);
                        arrayList.add(layoutByBind);
                        createMergedViewTree(gXTemplateContext, gXNode2, t2, arrayList);
                    } else {
                        float f = 0.0f;
                        float f2 = 0.0f;
                        for (C2296541Eo5 c2296541Eo5 : list) {
                            f += c2296541Eo5.LIZ;
                            f2 += c2296541Eo5.LIZIZ;
                        }
                        T tWithChildView$GaiaX = withChildView$GaiaX(gXTemplateContext, t2, nodeType, customNodeClass, gXNode2, layoutByBind, f, f2);
                        if (tWithChildView$GaiaX != null) {
                            if (gXNode2.getChildren() != null && (!r1.isEmpty())) {
                                if (zIsCanBeMergedType) {
                                    ArrayList arrayList2 = new ArrayList();
                                    float f3 = layoutByBind.LIZ;
                                    float f4 = layoutByBind.LIZIZ;
                                    float f5 = layoutByBind.LIZJ;
                                    float f6 = layoutByBind.LIZLLL;
                                    List<C2296541Eo5> children2 = layoutByBind.LJ;
                                    String id = layoutByBind.LJFF;
                                    String idPath = layoutByBind.LJI;
                                    Intrinsics.checkNotNullParameter(children2, "children");
                                    Intrinsics.checkNotNullParameter(id, "id");
                                    Intrinsics.checkNotNullParameter(idPath, "idPath");
                                    C2296541Eo5 c2296541Eo52 = new C2296541Eo5(f3, f4, f5, f6, children2, id, idPath);
                                    c2296541Eo52.LIZ = 0.0f;
                                    c2296541Eo52.LIZIZ = 0.0f;
                                    arrayList2.add(c2296541Eo52);
                                    createMergedViewTree(gXTemplateContext, gXNode2, tWithChildView$GaiaX, arrayList2);
                                } else {
                                    ArrayList arrayList3 = new ArrayList();
                                    arrayList3.addAll(list);
                                    createMergedViewTree(gXTemplateContext, gXNode2, t2, arrayList3);
                                }
                            }
                        } else {
                            throw new IllegalArgumentException("Create child view error");
                        }
                    }
                } else {
                    throw new IllegalArgumentException("Stretch layout info is null");
                }
            }
        }
    }
}
