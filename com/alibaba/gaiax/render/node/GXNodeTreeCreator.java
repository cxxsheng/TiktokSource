package com.alibaba.gaiax.render.node;

import X.C2296551Eo6;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.template.GXLayer;
import com.alibaba.gaiax.template.GXTemplateInfo;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXNodeTreeCreator {
    public static final GXNodeTreeCreator INSTANCE = new GXNodeTreeCreator();

    public final GXNode create(GXTemplateContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GXNode gXNodeCreateNode = createNode(context, null, context.getTemplateInfo().getLayer(), context.getVisualTemplateNode(), context.getTemplateInfo());
        gXNodeCreateNode.setRoot(true);
        GXNodeUtils.INSTANCE.computeNodeTreeByCreateView(gXNodeCreateNode, new C2296551Eo6<>(context.getSize().getWidth(), context.getSize().getHeight()));
        return gXNodeCreateNode;
    }

    private final GXNode createNode(GXTemplateContext gXTemplateContext, GXNode gXNode, GXLayer gXLayer, GXTemplateNode gXTemplateNode, GXTemplateInfo gXTemplateInfo) {
        GXNode gXNode2 = new GXNode();
        gXNode2.setParentNode(gXNode);
        gXNode2.setIdPath(gXNode, gXLayer);
        gXNode2.setTemplateNode(GXTemplateNode.Companion.createNode(gXLayer.getId(), gXTemplateInfo, gXTemplateNode));
        gXNode2.setStretchNode(GXStretchNode.Companion.createNode(gXTemplateContext, gXNode2.getTemplateNode(), gXNode2.getId(), gXNode2.getIdPath()));
        for (GXLayer gXLayer2 : gXLayer.getLayers()) {
            if (gXLayer2.isNestChildTemplateType()) {
                GXTemplateInfo childTemplateInfo = gXTemplateInfo.getChildTemplateInfo(gXLayer2.getId());
                if (childTemplateInfo != null) {
                    GXTemplateNode gXTemplateNodeCreateNode = GXTemplateNode.Companion.createNode(gXLayer2.getId(), gXTemplateInfo, null);
                    GXLayer layer = childTemplateInfo.getLayer();
                    if (gXNode2.isContainerType() && childTemplateInfo.isTemplate()) {
                        gXNode2.addChildTemplateItems(new GXTemplateItem(gXTemplateContext.getContext(), gXTemplateContext.getTemplateItem().getBizId(), layer.getId()), gXTemplateNodeCreateNode);
                    } else {
                        GXNode gXNodeCreateNode = INSTANCE.createNode(gXTemplateContext, gXNode2, layer, gXTemplateNodeCreateNode, childTemplateInfo);
                        gXNodeCreateNode.setNestRoot(true);
                        if (gXNode2.getChildren() == null) {
                            gXNode2.setChildren(new ArrayList());
                        }
                        List<GXNode> children = gXNode2.getChildren();
                        if (children != null) {
                            children.add(gXNodeCreateNode);
                        }
                        gXNode2.getStretchNode().getNode().addChild(gXNodeCreateNode.getStretchNode().getNode());
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Child template not found, id = ");
                    sb.append(gXLayer2.getId());
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            } else {
                GXNode gXNodeCreateNode2 = INSTANCE.createNode(gXTemplateContext, gXNode2, gXLayer2, null, gXTemplateInfo);
                if (gXNode2.getChildren() == null) {
                    gXNode2.setChildren(new ArrayList());
                }
                List<GXNode> children2 = gXNode2.getChildren();
                if (children2 != null) {
                    children2.add(gXNodeCreateNode2);
                }
                gXNode2.getStretchNode().getNode().addChild(gXNodeCreateNode2.getStretchNode().getNode());
            }
        }
        return gXNode2;
    }
}
