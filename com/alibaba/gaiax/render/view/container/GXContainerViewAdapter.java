package com.alibaba.gaiax.render.view.container;

import X.C2296541Eo5;
import X.C2296551Eo6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.GXTemplateEngine;
import com.alibaba.gaiax.api.GXIDataListener;
import com.alibaba.gaiax.api.GXIEventListener;
import com.alibaba.gaiax.api.GXITrackListener;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.api.IGXTemplateEngine;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.model.GXAnimation;
import com.alibaba.gaiax.model.GXGesture;
import com.alibaba.gaiax.model.GXScroll;
import com.alibaba.gaiax.model.GXTemplateData;
import com.alibaba.gaiax.model.GXTextData;
import com.alibaba.gaiax.model.GXTrack;
import com.alibaba.gaiax.render.node.GXNode;
import com.alibaba.gaiax.render.node.GXNodeUtils;
import com.alibaba.gaiax.render.node.GXTemplateNode;
import com.alibaba.gaiax.render.view.basic.GXItemContainer;
import com.alibaba.gaiax.template.GXMeasureSize;
import com.alibaba.gaiax.template.GXScrollConfig;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.alibaba.gaiax.utils.JsonExt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXContainerViewAdapter extends RecyclerView.Adapter<GXViewHolder> {
    public JSONArray containerData;
    public GXTemplateItem footerTemplateItem;
    public boolean footerTypeHasMore;
    public final GXContainer gxContainer;
    public GXNode gxNode;
    public final GXTemplateContext gxTemplateContext;
    public final Map<Integer, GXTemplateItem> positionMap;
    public final Map<Integer, GXTemplateItem> viewTypeMap;

    public final GXContainer getGxContainer() {
        return this.gxContainer;
    }

    public final GXTemplateContext getGxTemplateContext() {
        return this.gxTemplateContext;
    }

    public final GXNode getGxNode() {
        GXNode gXNode = this.gxNode;
        if (gXNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gxNode");
        }
        return gXNode;
    }

    public final boolean hasFooter() {
        if (this.footerTemplateItem != null && this.footerTypeHasMore) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (hasFooter()) {
            return this.containerData.length() + 1;
        }
        return this.containerData.length();
    }

    public final void initFooter() throws JSONException {
        JSONObject data;
        JSONObject jSONObjectOptJSONObject;
        GXTemplateData templateData = this.gxTemplateContext.getTemplateData();
        if (templateData != null && (data = templateData.getData()) != null) {
            GXNode gXNode = this.gxNode;
            if (gXNode == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gxNode");
            }
            JSONObject extend = gXNode.getTemplateNode().getExtend(data);
            if (extend != null && (jSONObjectOptJSONObject = extend.optJSONObject("item-footer-type")) != null) {
                String templateId = jSONObjectOptJSONObject.optString("id", null);
                Context context = this.gxTemplateContext.getContext();
                String bizId = this.gxTemplateContext.getTemplateItem().getBizId();
                Intrinsics.checkNotNullExpressionValue(templateId, "templateId");
                this.footerTemplateItem = new GXTemplateItem(context, bizId, templateId);
                this.footerTypeHasMore = jSONObjectOptJSONObject.optBoolean("hasMore");
            }
        }
    }

    public final void setGxNode(GXNode gXNode) {
        Intrinsics.checkNotNullParameter(gXNode, "<set-?>");
        this.gxNode = gXNode;
    }

    private final GXMeasureSize getMeasureSize(C2296551Eo6<Float> c2296551Eo6) {
        return new GXMeasureSize(c2296551Eo6.LIZ, c2296551Eo6.LIZIZ);
    }

    public final boolean isNeedForceRefresh(float f) {
        GXNode gXNode = this.gxNode;
        if (gXNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gxNode");
        }
        C2296541Eo5 layoutByBind = gXNode.getStretchNode().getLayoutByBind();
        if (layoutByBind != null && layoutByBind.LIZJ == f) {
            return false;
        }
        return true;
    }

    private final FrameLayout.LayoutParams getChildItemContainerSize(C2296541Eo5 c2296541Eo5) {
        int i;
        float f;
        int i2 = -2;
        if (c2296541Eo5 != null) {
            i = (int) c2296541Eo5.LIZJ;
        } else {
            i = -2;
        }
        GXNode gXNode = this.gxNode;
        if (gXNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gxNode");
        }
        GXScrollConfig finalScrollConfig = gXNode.getTemplateNode().getFinalScrollConfig();
        if (finalScrollConfig != null) {
            if (finalScrollConfig.isHorizontal()) {
                i2 = this.gxContainer.getLayoutParams().height;
            } else if (c2296541Eo5 != null) {
                f = c2296541Eo5.LIZLLL;
                i2 = (int) f;
            }
        } else if (c2296541Eo5 != null) {
            f = c2296541Eo5.LIZLLL;
            i2 = (int) f;
        }
        return new FrameLayout.LayoutParams(i, i2);
    }

    private final C2296551Eo6<Float> getChildItemViewPort(boolean z) {
        if (z) {
            GXNodeUtils gXNodeUtils = GXNodeUtils.INSTANCE;
            GXTemplateContext gXTemplateContext = this.gxTemplateContext;
            GXNode gXNode = this.gxNode;
            if (gXNode == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gxNode");
            }
            return gXNodeUtils.computeFooterItemViewPort(gXTemplateContext, gXNode);
        }
        GXNodeUtils gXNodeUtils2 = GXNodeUtils.INSTANCE;
        GXTemplateContext gXTemplateContext2 = this.gxTemplateContext;
        GXNode gXNode2 = this.gxNode;
        if (gXNode2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gxNode");
        }
        return gXNodeUtils2.computeItemViewPort(gXTemplateContext2, gXNode2);
    }

    private final GXTemplateNode getVisualNestTemplateNode(GXTemplateItem gXTemplateItem) {
        GXNode gXNode = this.gxNode;
        if (gXNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gxNode");
        }
        List<Pair<GXTemplateItem, GXTemplateNode>> childTemplateItems = gXNode.getChildTemplateItems();
        if (childTemplateItems != null) {
            Iterator<T> it = childTemplateItems.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                if (Intrinsics.areEqual(((GXTemplateItem) pair.getFirst()).getTemplateId(), gXTemplateItem.getTemplateId())) {
                    return (GXTemplateNode) pair.getSecond();
                }
            }
            return null;
        }
        return null;
    }

    public final void setContainerData(JSONArray data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.viewTypeMap.clear();
        this.positionMap.clear();
        GXRegisterCenter.GXIExtensionContainerDataUpdate extensionContainerDataUpdate$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionContainerDataUpdate$GaiaX();
        if (extensionContainerDataUpdate$GaiaX != null) {
            JSONArray jSONArray = this.containerData;
            this.containerData = data;
            extensionContainerDataUpdate$GaiaX.update(this.gxTemplateContext, this, jSONArray, data);
        } else {
            this.containerData = data;
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) throws JSONException {
        GXTemplateItem gXTemplateItem = this.footerTemplateItem;
        if (this.footerTypeHasMore && gXTemplateItem != null && i == this.containerData.length()) {
            int iHashCode = gXTemplateItem.hashCode();
            this.viewTypeMap.put(Integer.valueOf(iHashCode), gXTemplateItem);
            this.positionMap.put(Integer.valueOf(i), gXTemplateItem);
            return iHashCode;
        }
        GXTemplateItem currentPositionTemplateItem = getCurrentPositionTemplateItem(i);
        if (currentPositionTemplateItem != null) {
            int iHashCode2 = currentPositionTemplateItem.getTemplateId().hashCode();
            this.viewTypeMap.put(Integer.valueOf(iHashCode2), currentPositionTemplateItem);
            this.positionMap.put(Integer.valueOf(i), currentPositionTemplateItem);
            return iHashCode2;
        }
        return super.getItemViewType(i);
    }

    private final void bindGXViewHolder(GXViewHolder gXViewHolder) throws Exception {
        JSONObject jSONObject;
        View viewCreateView;
        Object tag;
        GXTemplateItem childTemplateItem = gXViewHolder.getChildTemplateItem();
        if (childTemplateItem != null) {
            boolean zAreEqual = Intrinsics.areEqual(childTemplateItem, this.footerTemplateItem);
            GXTemplateNode visualNestTemplateNode = getVisualNestTemplateNode(childTemplateItem);
            C2296551Eo6<Float> childItemViewPort = getChildItemViewPort(zAreEqual);
            GXMeasureSize measureSize = getMeasureSize(childItemViewPort);
            FrameLayout.LayoutParams childItemContainerSize = getChildItemContainerSize(getChildContainerSize(zAreEqual, childTemplateItem, measureSize, visualNestTemplateNode, childItemViewPort));
            View view = gXViewHolder.itemView;
            if (view != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                GXNode gXNode = this.gxNode;
                if (gXNode == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("gxNode");
                }
                GXScrollConfig finalScrollConfig = gXNode.getTemplateNode().getFinalScrollConfig();
                if (finalScrollConfig != null && finalScrollConfig.isHorizontal()) {
                    linearLayout.setGravity(finalScrollConfig.getGravity());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, childItemContainerSize);
                final int adapterPosition = gXViewHolder.getAdapterPosition();
                if (adapterPosition >= this.containerData.length() || (jSONObject = this.containerData.optJSONObject(adapterPosition)) == null) {
                    jSONObject = new JSONObject();
                }
                GXRegisterCenter.GXIExtensionContainerItemBind extensionContainerItemBind$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionContainerItemBind$GaiaX();
                if (extensionContainerItemBind$GaiaX != null) {
                    GXTemplateData templateData = this.gxTemplateContext.getTemplateData();
                    if (templateData != null) {
                        tag = templateData.getTag();
                    } else {
                        tag = null;
                    }
                    gXViewHolder.setChildTag(extensionContainerItemBind$GaiaX.bindViewHolder(tag, linearLayout, measureSize, childTemplateItem, adapterPosition, visualNestTemplateNode, jSONObject));
                    return;
                }
                if (linearLayout.getChildCount() != 0) {
                    viewCreateView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 0);
                } else {
                    viewCreateView = GXTemplateEngine.Companion.getInstance().createView(childTemplateItem, measureSize, visualNestTemplateNode);
                    linearLayout.addView(viewCreateView);
                }
                GXTemplateData gXTemplateData = new GXTemplateData(jSONObject);
                gXTemplateData.setEventListener(new GXIEventListener() { // from class: com.alibaba.gaiax.render.view.container.GXContainerViewAdapter$bindGXViewHolder$$inlined$apply$lambda$1
                    @Override // com.alibaba.gaiax.api.GXIEventListener
                    public void onAnimationEvent(GXAnimation gxAnimation) {
                        GXIEventListener eventListener;
                        Intrinsics.checkNotNullParameter(gxAnimation, "gxAnimation");
                        GXIEventListener.DefaultImpls.onAnimationEvent(this, gxAnimation);
                        GXTemplateData templateData2 = this.this$0.getGxTemplateContext().getTemplateData();
                        if (templateData2 != null && (eventListener = templateData2.getEventListener()) != null) {
                            eventListener.onAnimationEvent(gxAnimation);
                        }
                    }

                    @Override // com.alibaba.gaiax.api.GXIEventListener
                    public void onScrollEvent(GXScroll gxScroll) {
                        GXIEventListener eventListener;
                        Intrinsics.checkNotNullParameter(gxScroll, "gxScroll");
                        GXIEventListener.DefaultImpls.onScrollEvent(this, gxScroll);
                        GXTemplateData templateData2 = this.this$0.getGxTemplateContext().getTemplateData();
                        if (templateData2 != null && (eventListener = templateData2.getEventListener()) != null) {
                            eventListener.onScrollEvent(gxScroll);
                        }
                    }

                    @Override // com.alibaba.gaiax.api.GXIEventListener
                    public void onGestureEvent(GXGesture gxGesture) {
                        GXIEventListener eventListener;
                        Intrinsics.checkNotNullParameter(gxGesture, "gxGesture");
                        GXIEventListener.DefaultImpls.onGestureEvent(this, gxGesture);
                        gxGesture.setIndex(Integer.valueOf(adapterPosition));
                        GXTemplateData templateData2 = this.this$0.getGxTemplateContext().getTemplateData();
                        if (templateData2 != null && (eventListener = templateData2.getEventListener()) != null) {
                            eventListener.onGestureEvent(gxGesture);
                        }
                    }
                });
                gXTemplateData.setTrackListener(new GXITrackListener() { // from class: com.alibaba.gaiax.render.view.container.GXContainerViewAdapter$bindGXViewHolder$$inlined$apply$lambda$2
                    @Override // com.alibaba.gaiax.api.GXITrackListener
                    public void onManualClickTrackEvent(GXTrack gxTrack) {
                        GXITrackListener trackListener;
                        Intrinsics.checkNotNullParameter(gxTrack, "gxTrack");
                        gxTrack.setIndex(Integer.valueOf(adapterPosition));
                        GXTemplateData templateData2 = this.this$0.getGxTemplateContext().getTemplateData();
                        if (templateData2 != null && (trackListener = templateData2.getTrackListener()) != null) {
                            trackListener.onManualClickTrackEvent(gxTrack);
                        }
                    }

                    @Override // com.alibaba.gaiax.api.GXITrackListener
                    public void onManualExposureTrackEvent(GXTrack gxTrack) {
                        GXITrackListener trackListener;
                        Intrinsics.checkNotNullParameter(gxTrack, "gxTrack");
                        gxTrack.setIndex(Integer.valueOf(adapterPosition));
                        GXTemplateData templateData2 = this.this$0.getGxTemplateContext().getTemplateData();
                        if (templateData2 != null && (trackListener = templateData2.getTrackListener()) != null) {
                            trackListener.onManualExposureTrackEvent(gxTrack);
                        }
                    }

                    @Override // com.alibaba.gaiax.api.GXITrackListener
                    public void onTrackEvent(GXTrack gxTrack) {
                        GXITrackListener trackListener;
                        Intrinsics.checkNotNullParameter(gxTrack, "gxTrack");
                        gxTrack.setIndex(Integer.valueOf(adapterPosition));
                        GXTemplateData templateData2 = this.this$0.getGxTemplateContext().getTemplateData();
                        if (templateData2 != null && (trackListener = templateData2.getTrackListener()) != null) {
                            trackListener.onTrackEvent(gxTrack);
                        }
                    }
                });
                gXTemplateData.setDataListener(new GXIDataListener() { // from class: com.alibaba.gaiax.render.view.container.GXContainerViewAdapter$bindGXViewHolder$$inlined$apply$lambda$3
                    @Override // com.alibaba.gaiax.api.GXIDataListener
                    public CharSequence onTextProcess(GXTextData gxTextData) {
                        GXIDataListener dataListener;
                        Intrinsics.checkNotNullParameter(gxTextData, "gxTextData");
                        GXTemplateData templateData2 = this.this$0.getGxTemplateContext().getTemplateData();
                        if (templateData2 != null && (dataListener = templateData2.getDataListener()) != null) {
                            return dataListener.onTextProcess(gxTextData);
                        }
                        return null;
                    }
                });
                if (viewCreateView == null) {
                    return;
                }
                IGXTemplateEngine.DefaultImpls.bindData$default(GXTemplateEngine.Companion.getInstance(), viewCreateView, gXTemplateData, measureSize, false, null, 24, null);
                linearLayout.getLayoutParams().width = viewCreateView.getLayoutParams().width;
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.alibaba.gaiax.render.view.basic.GXItemContainer");
        }
        throw new IllegalArgumentException("childTemplateItem is null");
    }

    private final GXTemplateItem getCurrentPositionTemplateItem(int i) throws JSONException {
        Object next;
        GXNode gXNode = this.gxNode;
        if (gXNode == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gxNode");
        }
        List<Pair<GXTemplateItem, GXTemplateNode>> childTemplateItems = gXNode.getChildTemplateItems();
        if (childTemplateItems == null) {
            return null;
        }
        if (childTemplateItems.size() > 1) {
            JSONObject jSONObjectOptJSONObject = this.containerData.optJSONObject(i);
            GXNode gXNode2 = this.gxNode;
            if (gXNode2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gxNode");
            }
            gXNode2.getTemplateNode().resetData();
            GXNode gXNode3 = this.gxNode;
            if (gXNode3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gxNode");
            }
            JSONObject extend = gXNode3.getTemplateNode().getExtend(jSONObjectOptJSONObject);
            if (extend == null) {
                return null;
            }
            JsonExt jsonExt = JsonExt.INSTANCE;
            String stringExt = jsonExt.getStringExt(extend, "item-type.path");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("item-type.config.");
            sb.append(stringExt);
            String stringExtCanNull = jsonExt.getStringExtCanNull(extend, StringBuilderCache.release(sb));
            if (stringExtCanNull == null) {
                return null;
            }
            Iterator<T> it = childTemplateItems.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((GXTemplateItem) ((Pair) next).getFirst()).getTemplateId(), stringExtCanNull)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Pair pair = (Pair) next;
            if (pair == null) {
                return null;
            }
            return (GXTemplateItem) pair.getFirst();
        }
        Pair pair2 = (Pair) CollectionsKt___CollectionsKt.firstOrNull((List) childTemplateItems);
        if (pair2 == null) {
            return null;
        }
        return (GXTemplateItem) pair2.getFirst();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(GXViewHolder holder, int i) throws Exception {
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            bindGXViewHolder(holder);
        } catch (Exception e) {
            GXRegisterCenterApi.GXIExtensionException extensionException$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionException$GaiaX();
            if (extensionException$GaiaX != null) {
                extensionException$GaiaX.exception(e);
                return;
            }
            throw e;
        }
    }

    public GXContainerViewAdapter(GXTemplateContext gxTemplateContext, GXContainer gxContainer) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxContainer, "gxContainer");
        this.gxTemplateContext = gxTemplateContext;
        this.gxContainer = gxContainer;
        this.containerData = new JSONArray();
        this.viewTypeMap = new LinkedHashMap();
        this.positionMap = new LinkedHashMap();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public GXViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Exception {
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            return createGXViewHolder(i, parent);
        } catch (Exception e) {
            GXRegisterCenterApi.GXIExtensionException extensionException$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionException$GaiaX();
            if (extensionException$GaiaX != null) {
                extensionException$GaiaX.exception(e);
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "parent.context");
                return new GXViewHolder(new GXItemContainer(context));
            }
            throw e;
        }
    }

    private final GXViewHolder createGXViewHolder(int i, ViewGroup viewGroup) {
        GXTemplateItem gXTemplateItem = this.viewTypeMap.get(Integer.valueOf(i));
        if (gXTemplateItem != null) {
            boolean zAreEqual = Intrinsics.areEqual(gXTemplateItem, this.footerTemplateItem);
            GXTemplateNode visualNestTemplateNode = getVisualNestTemplateNode(gXTemplateItem);
            C2296551Eo6<Float> childItemViewPort = getChildItemViewPort(zAreEqual);
            FrameLayout.LayoutParams childItemContainerSize = getChildItemContainerSize(getChildContainerSize(zAreEqual, gXTemplateItem, getMeasureSize(childItemViewPort), visualNestTemplateNode, childItemViewPort));
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "parent.context");
            GXItemContainer gXItemContainer = new GXItemContainer(context);
            GXNode gXNode = this.gxNode;
            if (gXNode == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gxNode");
            }
            GXScrollConfig finalScrollConfig = gXNode.getTemplateNode().getFinalScrollConfig();
            if (finalScrollConfig != null && finalScrollConfig.isHorizontal()) {
                gXItemContainer.setGravity(finalScrollConfig.getGravity());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gXItemContainer, childItemContainerSize);
            GXViewHolder gXViewHolder = new GXViewHolder(gXItemContainer);
            gXViewHolder.setChildTemplateItem(gXTemplateItem);
            return gXViewHolder;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GXTemplateItem not exist, viewType = ");
        sb.append(i);
        sb.append(", viewTypeMap = ");
        sb.append(this.viewTypeMap);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    private final C2296541Eo5 getChildContainerSize(boolean z, GXTemplateItem gXTemplateItem, GXMeasureSize gXMeasureSize, GXTemplateNode gXTemplateNode, C2296551Eo6<Float> c2296551Eo6) {
        C2296541Eo5 c2296541Eo5;
        if (z) {
            GXTemplateContext gXTemplateContextCreateTemplateContext$GaiaX = GXTemplateEngine.Companion.getInstance().createTemplateContext$GaiaX(gXTemplateItem, gXMeasureSize, gXTemplateNode);
            GXNodeUtils gXNodeUtils = GXNodeUtils.INSTANCE;
            GXNode gXNode = this.gxNode;
            if (gXNode == null) {
                Intrinsics.throwUninitializedPropertyAccessException("gxNode");
            }
            return gXNodeUtils.computeContainerFooterItemSize(gXTemplateContextCreateTemplateContext$GaiaX, gXNode, c2296551Eo6, gXTemplateItem, gXTemplateNode, this.containerData);
        }
        GXNode gXNode2 = this.gxNode;
        if (gXNode2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gxNode");
        }
        Map<GXTemplateItem, C2296541Eo5> multiTypeItemComputeCache = gXNode2.getMultiTypeItemComputeCache();
        if (multiTypeItemComputeCache != null && (c2296541Eo5 = multiTypeItemComputeCache.get(gXTemplateItem)) != null) {
            return c2296541Eo5;
        }
        GXNodeUtils gXNodeUtils2 = GXNodeUtils.INSTANCE;
        GXTemplateContext gXTemplateContext = this.gxTemplateContext;
        GXNode gXNode3 = this.gxNode;
        if (gXNode3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gxNode");
        }
        gXNodeUtils2.computeContainerSizeByItemTemplate(gXTemplateContext, gXNode3, this.containerData);
        GXNode gXNode4 = this.gxNode;
        if (gXNode4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gxNode");
        }
        Map<GXTemplateItem, C2296541Eo5> multiTypeItemComputeCache2 = gXNode4.getMultiTypeItemComputeCache();
        if (multiTypeItemComputeCache2 != null) {
            return multiTypeItemComputeCache2.get(gXTemplateItem);
        }
        return null;
    }
}
