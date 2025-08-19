package com.alibaba.gaiax.render.node;

import X.C14PH;
import X.C20300214On;
import X.C2296541Eo5;
import X.C2296551Eo6;
import android.graphics.Rect;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.GXTemplateEngine;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.model.GXTemplateData;
import com.alibaba.gaiax.template.GXGridConfig;
import com.alibaba.gaiax.template.GXMeasureSize;
import com.alibaba.gaiax.template.GXScrollConfig;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.alibaba.gaiax.utils.GXExtJsonKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS33S0600000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXNodeUtils {
    public static final GXNodeUtils INSTANCE = new GXNodeUtils();

    public final void computeNodeTreeByBindData(GXNode gxNode, C2296551Eo6<Float> size) {
        Intrinsics.checkNotNullParameter(gxNode, "gxNode");
        Intrinsics.checkNotNullParameter(size, "size");
        composeStretchNodeByBindData(gxNode, gxNode.getStretchNode().getNode().computeLayout(size));
    }

    public final void computeNodeTreeByCreateView(GXNode gxNode, C2296551Eo6<Float> size) {
        Intrinsics.checkNotNullParameter(gxNode, "gxNode");
        Intrinsics.checkNotNullParameter(size, "size");
        composeStretchNodeByCreateView(gxNode, gxNode.getStretchNode().getNode().computeLayout(size));
    }

    private final void composeStretchNodeByBindData(GXNode gXNode, C2296541Eo5 c2296541Eo5) {
        String id = gXNode.getStretchNode().getNode().getId();
        c2296541Eo5.getClass();
        Intrinsics.checkNotNullParameter(id, "<set-?>");
        c2296541Eo5.LJFF = id;
        String idPath = gXNode.getStretchNode().getNode().getIdPath();
        Intrinsics.checkNotNullParameter(idPath, "<set-?>");
        c2296541Eo5.LJI = idPath;
        gXNode.getStretchNode().setLayoutByBind(c2296541Eo5);
        List<GXNode> children = gXNode.getChildren();
        if (children != null) {
            int i = 0;
            for (Object obj : children) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                INSTANCE.composeStretchNodeByBindData((GXNode) obj, c2296541Eo5.LJ.get(i));
                i = i2;
            }
        }
    }

    private final void composeStretchNodeByCreateView(GXNode gXNode, C2296541Eo5 c2296541Eo5) {
        String id = gXNode.getStretchNode().getNode().getId();
        c2296541Eo5.getClass();
        Intrinsics.checkNotNullParameter(id, "<set-?>");
        c2296541Eo5.LJFF = id;
        String idPath = gXNode.getStretchNode().getNode().getIdPath();
        Intrinsics.checkNotNullParameter(idPath, "<set-?>");
        c2296541Eo5.LJI = idPath;
        gXNode.getStretchNode().setLayoutByCreate(c2296541Eo5);
        List<GXNode> children = gXNode.getChildren();
        if (children != null) {
            int i = 0;
            for (Object obj : children) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                INSTANCE.composeStretchNodeByCreateView((GXNode) obj, c2296541Eo5.LJ.get(i));
                i = i2;
            }
        }
    }

    public final C2296551Eo6<Float> computeFooterItemViewPort(GXTemplateContext gxTemplateContext, GXNode gxNode) {
        Float fValueOf;
        Object objConvert;
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxNode, "gxNode");
        if (gxNode.isScrollType()) {
            GXScrollConfig finalScrollConfig = gxNode.getTemplateNode().getFinalScrollConfig();
            if (finalScrollConfig != null) {
                GXRegisterCenter.GXIExtensionScroll extensionScroll$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionScroll$GaiaX();
                if (extensionScroll$GaiaX != null && (objConvert = extensionScroll$GaiaX.convert("view-port-width", gxTemplateContext, finalScrollConfig)) != null) {
                    return new C2296551Eo6<>(objConvert, null);
                }
                float f = finalScrollConfig.getEdgeInsets().left;
                float f2 = finalScrollConfig.getEdgeInsets().right;
                Float width = gxTemplateContext.getSize().getWidth();
                if (width != null) {
                    return new C2296551Eo6<>(Float.valueOf((width.floatValue() - f) - f2), null);
                }
            } else {
                throw new IllegalArgumentException("Want to computeItemViewPort, but finalScrollConfig is null");
            }
        } else if (gxNode.isGridType()) {
            C2296541Eo5 layoutByBind = gxNode.getStretchNode().getLayoutByBind();
            if (layoutByBind != null) {
                fValueOf = Float.valueOf(layoutByBind.LIZJ);
            } else {
                C2296541Eo5 layoutByCreate = gxNode.getStretchNode().getLayoutByCreate();
                if (layoutByCreate != null) {
                    fValueOf = Float.valueOf(layoutByCreate.LIZJ);
                }
                throw new IllegalArgumentException("Want to computeFooterItemViewPort, but containerWith is null");
            }
            if (fValueOf != null) {
                float fFloatValue = fValueOf.floatValue();
                GXGridConfig finalGridConfig = gxNode.getTemplateNode().getFinalGridConfig();
                if (finalGridConfig != null) {
                    if (finalGridConfig.isVertical()) {
                        return new C2296551Eo6<>(Float.valueOf(fFloatValue - (finalGridConfig.getEdgeInsets().left + finalGridConfig.getEdgeInsets().right)), null);
                    }
                    if (finalGridConfig.isHorizontal()) {
                        return new C2296551Eo6<>(null, null);
                    }
                    return new C2296551Eo6<>(null, null);
                }
                throw new IllegalArgumentException("Want to computeFooterItemViewPort, but finalGridConfig is null");
            }
            throw new IllegalArgumentException("Want to computeFooterItemViewPort, but containerWith is null");
        }
        return new C2296551Eo6<>(null, null);
    }

    public final C2296551Eo6<Float> computeItemViewPort(GXTemplateContext gxTemplateContext, GXNode gxNode) {
        Float fValueOf;
        Object objConvert;
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxNode, "gxNode");
        if (gxNode.isScrollType()) {
            GXScrollConfig finalScrollConfig = gxNode.getTemplateNode().getFinalScrollConfig();
            if (finalScrollConfig != null) {
                GXRegisterCenter.GXIExtensionScroll extensionScroll$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionScroll$GaiaX();
                if (extensionScroll$GaiaX != null && (objConvert = extensionScroll$GaiaX.convert("view-port-width", gxTemplateContext, finalScrollConfig)) != null) {
                    return new C2296551Eo6<>(objConvert, null);
                }
                float f = finalScrollConfig.getEdgeInsets().left;
                float f2 = finalScrollConfig.getEdgeInsets().right;
                Float width = gxTemplateContext.getSize().getWidth();
                if (width != null) {
                    return new C2296551Eo6<>(Float.valueOf((width.floatValue() - f) - f2), null);
                }
            } else {
                throw new IllegalArgumentException("Want to computeItemViewPort, but finalScrollConfig is null");
            }
        } else if (gxNode.isGridType()) {
            C2296541Eo5 layoutByBind = gxNode.getStretchNode().getLayoutByBind();
            if (layoutByBind != null) {
                fValueOf = Float.valueOf(layoutByBind.LIZJ);
            } else {
                C2296541Eo5 layoutByCreate = gxNode.getStretchNode().getLayoutByCreate();
                if (layoutByCreate != null) {
                    fValueOf = Float.valueOf(layoutByCreate.LIZJ);
                }
                throw new IllegalArgumentException("Want to computeItemViewPort, but containerWith is null");
            }
            if (fValueOf != null) {
                float fFloatValue = fValueOf.floatValue();
                GXGridConfig finalGridConfig = gxNode.getTemplateNode().getFinalGridConfig();
                if (finalGridConfig != null) {
                    if (finalGridConfig.isVertical()) {
                        return new C2296551Eo6<>(Float.valueOf((((fFloatValue - (finalGridConfig.getItemSpacing() * (finalGridConfig.column(gxTemplateContext) - 1))) - (finalGridConfig.getEdgeInsets().left + finalGridConfig.getEdgeInsets().right)) * 1.0f) / finalGridConfig.column(gxTemplateContext)), null);
                    }
                    if (finalGridConfig.isHorizontal()) {
                        return new C2296551Eo6<>(null, null);
                    }
                    return new C2296551Eo6<>(null, null);
                }
                throw new IllegalArgumentException("Want to computeItemViewPort, but finalGridConfig is null");
            }
            throw new IllegalArgumentException("Want to computeItemViewPort, but containerWith is null");
        }
        return new C2296551Eo6<>(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v33, types: [T, java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.Map] */
    public final C2296551Eo6<C14PH> computeContainerSizeByItemTemplate(GXTemplateContext gxTemplateContext, GXNode gxNode, JSONArray containerData) {
        Float fValueOf;
        Float fValueOf2;
        Pair pair;
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxNode, "gxNode");
        Intrinsics.checkNotNullParameter(containerData, "containerData");
        List<Pair<GXTemplateItem, GXTemplateNode>> childTemplateItems = gxNode.getChildTemplateItems();
        C2296541Eo5 c2296541Eo5 = null;
        if (childTemplateItems != null && childTemplateItems.isEmpty()) {
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? multiTypeItemComputeCache = gxNode.getMultiTypeItemComputeCache();
        objectRef.element = multiTypeItemComputeCache;
        if (multiTypeItemComputeCache == 0) {
            ?? linkedHashMap = new LinkedHashMap();
            objectRef.element = linkedHashMap;
            gxNode.setMultiTypeItemComputeCache(linkedHashMap);
        }
        ((Map) objectRef.element).clear();
        C2296551Eo6<Float> c2296551Eo6ComputeItemViewPort = computeItemViewPort(gxTemplateContext, gxNode);
        List<Pair<GXTemplateItem, GXTemplateNode>> childTemplateItems2 = gxNode.getChildTemplateItems();
        if (childTemplateItems2 != null && childTemplateItems2.size() == 1) {
            List<Pair<GXTemplateItem, GXTemplateNode>> childTemplateItems3 = gxNode.getChildTemplateItems();
            if (childTemplateItems3 == null || (pair = (Pair) CollectionsKt___CollectionsKt.firstOrNull((List) childTemplateItems3)) == null) {
                return null;
            }
            GXTemplateItem gXTemplateItem = (GXTemplateItem) pair.getFirst();
            GXTemplateNode gXTemplateNode = (GXTemplateNode) pair.getSecond();
            if (!((Map) objectRef.element).containsKey(gXTemplateItem)) {
                Object objFirstOrNull = GXExtJsonKt.firstOrNull(containerData);
                if (!(objFirstOrNull instanceof JSONObject)) {
                    objFirstOrNull = null;
                }
                JSONObject jSONObject = (JSONObject) objFirstOrNull;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                C2296541Eo5 c2296541Eo5ComputeContainerItemLayout = computeContainerItemLayout(gxTemplateContext, gxNode, c2296551Eo6ComputeItemViewPort, gXTemplateItem, gXTemplateNode, jSONObject);
                if (c2296541Eo5ComputeContainerItemLayout != null) {
                    ((Map) objectRef.element).put(gXTemplateItem, c2296541Eo5ComputeContainerItemLayout);
                    c2296541Eo5 = c2296541Eo5ComputeContainerItemLayout;
                }
            } else {
                c2296541Eo5 = (C2296541Eo5) ((Map) objectRef.element).get(gXTemplateItem);
            }
            return computeContainerSize(gxTemplateContext, gxNode, c2296541Eo5, containerData);
        }
        ArrayList arrayList = new ArrayList();
        GXExtJsonKt.forEach(containerData, new ALambdaS33S0600000_49(gxNode, objectRef, gxTemplateContext, c2296551Eo6ComputeItemViewPort, containerData, arrayList, 0));
        Iterator it = arrayList.iterator();
        C2296551Eo6<C14PH> c2296551Eo6 = null;
        while (it.hasNext()) {
            C2296551Eo6<C14PH> c2296551Eo62 = (C2296551Eo6) it.next();
            if (c2296551Eo6 != null) {
                C14PH c14ph = c2296551Eo6.LIZIZ;
                if (c14ph != null) {
                    fValueOf = Float.valueOf(c14ph.LIZIZ());
                } else {
                    fValueOf = null;
                }
                C14PH c14ph2 = c2296551Eo62.LIZIZ;
                if (c14ph2 != null) {
                    fValueOf2 = Float.valueOf(c14ph2.LIZIZ());
                } else {
                    fValueOf2 = null;
                }
                if (fValueOf == null || fValueOf2 == null || fValueOf2.floatValue() <= fValueOf.floatValue()) {
                }
            }
            c2296551Eo6 = c2296551Eo62;
        }
        return c2296551Eo6;
    }

    public final C2296551Eo6<C14PH> computeContainerSize(GXTemplateContext gXTemplateContext, GXNode gXNode, C2296541Eo5 c2296541Eo5, JSONArray jSONArray) {
        if (c2296541Eo5 != null) {
            if (gXNode.isScrollType()) {
                GXScrollConfig finalScrollConfig = gXNode.getTemplateNode().getFinalScrollConfig();
                if (finalScrollConfig != null) {
                    if (finalScrollConfig.isHorizontal()) {
                        return new C2296551Eo6<>(new C20300214On(c2296541Eo5.LIZJ), new C20300214On(c2296541Eo5.LIZLLL));
                    }
                    if (finalScrollConfig.isVertical()) {
                        return new C2296551Eo6<>(new C20300214On(c2296541Eo5.LIZJ), new C20300214On((c2296541Eo5.LIZLLL * Math.max(1, (int) Math.ceil(jSONArray.length() * 1.0f))) + (finalScrollConfig.getItemSpacing() * (r1 - 1))));
                    }
                } else {
                    throw new IllegalArgumentException("Want to computeContainerHeight, but finalScrollConfig is null");
                }
            } else if (gXNode.isGridType()) {
                GXGridConfig finalGridConfig = gXNode.getTemplateNode().getFinalGridConfig();
                if (finalGridConfig != null) {
                    if (finalGridConfig.isVertical()) {
                        float fMax = (c2296541Eo5.LIZLLL * Math.max(1, (int) Math.ceil((jSONArray.length() * 1.0f) / finalGridConfig.column(gXTemplateContext)))) + (finalGridConfig.getRowSpacing() * (r1 - 1));
                        Rect edgeInsets = finalGridConfig.getEdgeInsets();
                        return new C2296551Eo6<>(new C20300214On((c2296541Eo5.LIZJ - edgeInsets.left) - edgeInsets.right), new C20300214On(fMax + edgeInsets.top + edgeInsets.bottom));
                    }
                    finalGridConfig.isHorizontal();
                    return null;
                }
                throw new IllegalArgumentException("Want to computeContainerHeight, but finalGridConfig is null");
            }
        }
        return null;
    }

    private final GXNode computeItemSizeByCreateAndBindNode(GXTemplateContext gXTemplateContext, GXTemplateItem gXTemplateItem, GXMeasureSize gXMeasureSize, GXTemplateData gXTemplateData, GXTemplateNode gXTemplateNode) {
        GXTemplateEngine.Companion companion = GXTemplateEngine.Companion;
        GXTemplateContext gXTemplateContextCreateContext = GXTemplateContext.Companion.createContext(gXTemplateItem, gXMeasureSize, companion.getInstance().getData$GaiaX().getTemplateInfo(gXTemplateItem), gXTemplateNode);
        GXNode gXNodeCreateNode = companion.getInstance().getRender$GaiaX().createNode(gXTemplateContextCreateContext);
        gXTemplateContextCreateContext.setTemplateData(gXTemplateData);
        companion.getInstance().getRender$GaiaX().bindNodeData(gXTemplateContextCreateContext);
        return gXNodeCreateNode;
    }

    public final C2296541Eo5 computeContainerFooterItemSize(GXTemplateContext gxTemplateContext, GXNode gxNode, C2296551Eo6<Float> itemViewPort, GXTemplateItem gxItemTemplateItem, GXTemplateNode gXTemplateNode, JSONArray containerData) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxNode, "gxNode");
        Intrinsics.checkNotNullParameter(itemViewPort, "itemViewPort");
        Intrinsics.checkNotNullParameter(gxItemTemplateItem, "gxItemTemplateItem");
        Intrinsics.checkNotNullParameter(containerData, "containerData");
        if (gxNode.isScrollType()) {
            return computeItemSizeByCreateAndBindNode(gxTemplateContext, gxItemTemplateItem, new GXMeasureSize(itemViewPort.LIZ, itemViewPort.LIZIZ), new GXTemplateData(new JSONObject()), gXTemplateNode).getStretchNode().getLayoutByBind();
        }
        if (gxNode.isGridType()) {
            return computeItemSizeByCreateAndBindNode(gxTemplateContext, gxItemTemplateItem, new GXMeasureSize(itemViewPort.LIZ, itemViewPort.LIZIZ), new GXTemplateData(new JSONObject()), gXTemplateNode).getStretchNode().getLayoutByBind();
        }
        return null;
    }

    public final C2296541Eo5 computeContainerItemLayout(GXTemplateContext gXTemplateContext, GXNode gXNode, C2296551Eo6<Float> c2296551Eo6, GXTemplateItem gXTemplateItem, GXTemplateNode gXTemplateNode, JSONObject jSONObject) {
        if (gXNode.isScrollType()) {
            return computeItemSizeByCreateAndBindNode(gXTemplateContext, gXTemplateItem, new GXMeasureSize(c2296551Eo6.LIZ, c2296551Eo6.LIZIZ), new GXTemplateData(jSONObject), gXTemplateNode).getStretchNode().getLayoutByBind();
        }
        if (gXNode.isGridType()) {
            return computeItemSizeByCreateAndBindNode(gXTemplateContext, gXTemplateItem, new GXMeasureSize(c2296551Eo6.LIZ, c2296551Eo6.LIZIZ), new GXTemplateData(jSONObject), gXTemplateNode).getStretchNode().getLayoutByBind();
        }
        return null;
    }
}
