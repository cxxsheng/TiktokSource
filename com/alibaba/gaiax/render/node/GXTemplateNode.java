package com.alibaba.gaiax.render.node;

import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.template.GXCss;
import com.alibaba.gaiax.template.GXDataBinding;
import com.alibaba.gaiax.template.GXEventBinding;
import com.alibaba.gaiax.template.GXGridConfig;
import com.alibaba.gaiax.template.GXLayer;
import com.alibaba.gaiax.template.GXProgressConfig;
import com.alibaba.gaiax.template.GXScrollConfig;
import com.alibaba.gaiax.template.GXSliderConfig;
import com.alibaba.gaiax.template.GXTemplateInfo;
import com.alibaba.gaiax.template.GXTrackBinding;
import com.alibaba.gaiax.template.animation.GXAnimationBinding;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXTemplateNode {
    public static final Companion Companion = new Companion();
    public final GXAnimationBinding animationBinding;
    public final GXCss css;
    public GXDataBinding dataBinding;
    public JSONObject dataCache;
    public JSONObject dataExtendCache;
    public Object dataValueCache;
    public final GXEventBinding eventBinding;
    public GXCss finalCss;
    public GXGridConfig finalGridConfig;
    public GXProgressConfig finalProgressConfig;
    public GXScrollConfig finalScrollConfig;
    public GXSliderConfig finalSliderConfig;
    public final GXLayer layer;
    public final GXTrackBinding trackBinding;
    public final GXTemplateNode visualTemplateNode;

    public final GXTemplateNode copy(GXLayer layer, GXCss css, GXDataBinding gXDataBinding, GXEventBinding gXEventBinding, GXTrackBinding gXTrackBinding, GXAnimationBinding gXAnimationBinding, GXTemplateNode gXTemplateNode) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(css, "css");
        return new GXTemplateNode(layer, css, gXDataBinding, gXEventBinding, gXTrackBinding, gXAnimationBinding, gXTemplateNode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GXTemplateNode)) {
            return false;
        }
        GXTemplateNode gXTemplateNode = (GXTemplateNode) obj;
        return Intrinsics.areEqual(this.layer, gXTemplateNode.layer) && Intrinsics.areEqual(this.css, gXTemplateNode.css) && Intrinsics.areEqual(this.dataBinding, gXTemplateNode.dataBinding) && Intrinsics.areEqual(this.eventBinding, gXTemplateNode.eventBinding) && Intrinsics.areEqual(this.trackBinding, gXTemplateNode.trackBinding) && Intrinsics.areEqual(this.animationBinding, gXTemplateNode.animationBinding) && Intrinsics.areEqual(this.visualTemplateNode, gXTemplateNode.visualTemplateNode);
    }

    public int hashCode() {
        GXLayer gXLayer = this.layer;
        int iHashCode = (gXLayer != null ? gXLayer.hashCode() : 0) * 31;
        GXCss gXCss = this.css;
        int iHashCode2 = (iHashCode + (gXCss != null ? gXCss.hashCode() : 0)) * 31;
        GXDataBinding gXDataBinding = this.dataBinding;
        int iHashCode3 = (iHashCode2 + (gXDataBinding != null ? gXDataBinding.hashCode() : 0)) * 31;
        GXEventBinding gXEventBinding = this.eventBinding;
        int iHashCode4 = (iHashCode3 + (gXEventBinding != null ? gXEventBinding.hashCode() : 0)) * 31;
        GXTrackBinding gXTrackBinding = this.trackBinding;
        int iHashCode5 = (iHashCode4 + (gXTrackBinding != null ? gXTrackBinding.hashCode() : 0)) * 31;
        GXAnimationBinding gXAnimationBinding = this.animationBinding;
        int iHashCode6 = (iHashCode5 + (gXAnimationBinding != null ? gXAnimationBinding.hashCode() : 0)) * 31;
        GXTemplateNode gXTemplateNode = this.visualTemplateNode;
        return iHashCode6 + (gXTemplateNode != null ? gXTemplateNode.hashCode() : 0);
    }

    public final GXAnimationBinding getAnimationBinding() {
        return this.animationBinding;
    }

    public final GXCss getCss() {
        return this.css;
    }

    public final GXDataBinding getDataBinding() {
        return this.dataBinding;
    }

    public final JSONObject getDataCache() {
        return this.dataCache;
    }

    public final JSONObject getDataExtendCache() {
        return this.dataExtendCache;
    }

    public final Object getDataValueCache() {
        return this.dataValueCache;
    }

    public final GXEventBinding getEventBinding() {
        return this.eventBinding;
    }

    public final GXCss getFinalCss() {
        return this.finalCss;
    }

    public final GXGridConfig getFinalGridConfig() {
        return this.finalGridConfig;
    }

    public final GXProgressConfig getFinalProgressConfig() {
        return this.finalProgressConfig;
    }

    public final GXScrollConfig getFinalScrollConfig() {
        return this.finalScrollConfig;
    }

    public final GXSliderConfig getFinalSliderConfig() {
        return this.finalSliderConfig;
    }

    public final GXLayer getLayer() {
        return this.layer;
    }

    public final GXTrackBinding getTrackBinding() {
        return this.trackBinding;
    }

    public final GXTemplateNode getVisualTemplateNode() {
        return this.visualTemplateNode;
    }

    public final String getCustomViewClass() {
        return this.layer.getCustomNodeClass();
    }

    public final String getNodeId() {
        return this.layer.getId();
    }

    public final String getNodeType() {
        return this.layer.getNodeType();
    }

    public final boolean isCanBeMergedType() {
        return this.layer.isCanMergeType();
    }

    public final boolean isContainerType() {
        return this.layer.isContainerType();
    }

    public final boolean isCustomType() {
        return this.layer.isCustomType();
    }

    public final boolean isGaiaTemplateType() {
        return this.layer.isGaiaTemplate();
    }

    public final boolean isGridType() {
        return this.layer.isGridType();
    }

    public final boolean isIconFontType() {
        return this.layer.isIconFontType();
    }

    public final boolean isImageType() {
        return this.layer.isImageType();
    }

    public final boolean isLottieType() {
        return this.layer.isLottieType();
    }

    public final boolean isNestChildTemplateType() {
        return this.layer.isNestChildTemplateType();
    }

    public final boolean isProgressType() {
        return this.layer.isProgressType();
    }

    public final boolean isRichTextType() {
        return this.layer.isRichTextType();
    }

    public final boolean isScrollType() {
        return this.layer.isScrollType();
    }

    public final boolean isSliderType() {
        return this.layer.isSliderType();
    }

    public final boolean isTextType() {
        return this.layer.isTextType();
    }

    public final boolean isViewType() {
        return this.layer.isViewType();
    }

    public final void resetData() {
        this.dataExtendCache = null;
        this.dataValueCache = null;
        this.dataCache = null;
    }

    private final void resetBasic() {
        this.finalCss = null;
        this.finalGridConfig = null;
        this.finalScrollConfig = null;
        this.finalSliderConfig = null;
    }

    public final void reset() {
        resetData();
        GXTemplateNode gXTemplateNode = this.visualTemplateNode;
        if (gXTemplateNode != null) {
            gXTemplateNode.reset();
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GXTemplateNode(layer=");
        sb.append(this.layer);
        sb.append(", css=");
        sb.append(this.css);
        sb.append(", dataBinding=");
        sb.append(this.dataBinding);
        sb.append(", eventBinding=");
        sb.append(this.eventBinding);
        sb.append(", animationBinding=");
        sb.append(this.animationBinding);
        sb.append(", visualTemplateNode=");
        sb.append(this.visualTemplateNode);
        sb.append(", finalCss=");
        sb.append(this.finalCss);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setDataBinding(GXDataBinding gXDataBinding) {
        this.dataBinding = gXDataBinding;
    }

    public final void setDataCache(JSONObject jSONObject) {
        this.dataCache = jSONObject;
    }

    public final void setDataExtendCache(JSONObject jSONObject) {
        this.dataExtendCache = jSONObject;
    }

    public final void setDataValueCache(Object obj) {
        this.dataValueCache = obj;
    }

    public final void setFinalCss(GXCss gXCss) {
        this.finalCss = gXCss;
    }

    public final void setFinalGridConfig(GXGridConfig gXGridConfig) {
        this.finalGridConfig = gXGridConfig;
    }

    public final void setFinalProgressConfig(GXProgressConfig gXProgressConfig) {
        this.finalProgressConfig = gXProgressConfig;
    }

    public final void setFinalScrollConfig(GXScrollConfig gXScrollConfig) {
        this.finalScrollConfig = gXScrollConfig;
    }

    public final void setFinalSliderConfig(GXSliderConfig gXSliderConfig) {
        this.finalSliderConfig = gXSliderConfig;
    }

    public final JSONObject getData(JSONObject templateData) throws JSONException {
        JSONObject data;
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        if (this.dataCache == null) {
            GXDataBinding gXDataBinding = this.dataBinding;
            if (gXDataBinding != null) {
                data = gXDataBinding.getData(templateData);
            } else {
                data = null;
            }
            this.dataCache = data;
        }
        return this.dataCache;
    }

    public final Object getDataValue(JSONObject templateData) {
        Object objOpt;
        JSONObject data;
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        if (this.dataValueCache == null) {
            GXDataBinding gXDataBinding = this.dataBinding;
            if (gXDataBinding != null && (data = gXDataBinding.getData(templateData)) != null) {
                objOpt = data.opt("value");
            } else {
                objOpt = null;
            }
            this.dataValueCache = objOpt;
        }
        return this.dataValueCache;
    }

    public final JSONObject getExtend(Object obj) throws JSONException {
        JSONObject extend;
        if (this.dataExtendCache == null) {
            GXDataBinding gXDataBinding = this.dataBinding;
            if (gXDataBinding != null) {
                extend = gXDataBinding.getExtend(obj);
            } else {
                extend = null;
            }
            this.dataExtendCache = extend;
        }
        return this.dataExtendCache;
    }

    public static final class Companion {
        public final GXTemplateNode createNode(String viewId, GXTemplateInfo template, GXTemplateNode gXTemplateNode) {
            Intrinsics.checkNotNullParameter(viewId, "viewId");
            Intrinsics.checkNotNullParameter(template, "template");
            GXLayer gXLayerFindLayer = template.findLayer(viewId);
            if (gXLayerFindLayer != null) {
                GXCss gXCssFindCss = template.findCss(viewId);
                if (gXCssFindCss == null) {
                    gXCssFindCss = GXCss.Companion.create(new JSONObject());
                }
                return new GXTemplateNode(gXLayerFindLayer, gXCssFindCss, template.findData(viewId), template.findEvent(viewId), template.findTrack(viewId), template.findAnimation(viewId), gXTemplateNode);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Not found layer by view id, viewId = ");
            sb.append(viewId);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }

    public final void initFinal(GXTemplateContext gxTemplateContext, JSONObject jSONObject, JSONObject jSONObject2) {
        GXCss gXCssCreate;
        JSONObject extend;
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        GXDataBinding gXDataBinding = this.dataBinding;
        GXCss gXCss = null;
        if (gXDataBinding != null && (extend = gXDataBinding.getExtend(jSONObject2)) != null) {
            GXCss.Companion companion = GXCss.Companion;
            GXCss gXCssCreateByExtend = companion.createByExtend(extend);
            GXGridConfig gridConfig = this.layer.getGridConfig();
            if (gridConfig != null) {
                this.finalGridConfig = GXGridConfig.Companion.create(gridConfig, extend);
            }
            GXScrollConfig scrollConfig = this.layer.getScrollConfig();
            if (scrollConfig != null) {
                this.finalScrollConfig = GXScrollConfig.Companion.create(scrollConfig, extend);
            }
            GXSliderConfig sliderConfig = this.layer.getSliderConfig();
            if (sliderConfig != null) {
                this.finalSliderConfig = GXSliderConfig.Companion.create(sliderConfig, extend);
            }
            GXProgressConfig progressConfig = this.layer.getProgressConfig();
            if (progressConfig != null) {
                this.finalProgressConfig = GXProgressConfig.Companion.create(progressConfig, extend);
            }
            gXCssCreate = companion.create(this.css, gXCssCreateByExtend);
        } else {
            GXGridConfig gridConfig2 = this.layer.getGridConfig();
            if (gridConfig2 != null) {
                this.finalGridConfig = gridConfig2;
            }
            GXScrollConfig scrollConfig2 = this.layer.getScrollConfig();
            if (scrollConfig2 != null) {
                this.finalScrollConfig = scrollConfig2;
            }
            GXSliderConfig sliderConfig2 = this.layer.getSliderConfig();
            if (sliderConfig2 != null) {
                this.finalSliderConfig = sliderConfig2;
            }
            GXProgressConfig progressConfig2 = this.layer.getProgressConfig();
            if (progressConfig2 != null) {
                this.finalProgressConfig = progressConfig2;
            }
            gXCssCreate = this.css;
        }
        GXTemplateNode gXTemplateNode = this.visualTemplateNode;
        if (gXTemplateNode != null) {
            gXTemplateNode.initFinal(gxTemplateContext, null, jSONObject);
        }
        GXCss.Companion companion2 = GXCss.Companion;
        GXTemplateNode gXTemplateNode2 = this.visualTemplateNode;
        if (gXTemplateNode2 != null) {
            gXCss = gXTemplateNode2.finalCss;
        }
        this.finalCss = companion2.create(gXCssCreate, gXCss);
    }

    public GXTemplateNode(GXLayer layer, GXCss css, GXDataBinding gXDataBinding, GXEventBinding gXEventBinding, GXTrackBinding gXTrackBinding, GXAnimationBinding gXAnimationBinding, GXTemplateNode gXTemplateNode) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(css, "css");
        this.layer = layer;
        this.css = css;
        this.dataBinding = gXDataBinding;
        this.eventBinding = gXEventBinding;
        this.trackBinding = gXTrackBinding;
        this.animationBinding = gXAnimationBinding;
        this.visualTemplateNode = gXTemplateNode;
    }
}
