package com.alibaba.gaiax.template;

import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.utils.GXExtJsonKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXLayer {
    public static final Companion Companion = new Companion();
    public final String css;
    public final String customNodeClass;
    public final GXGridConfig gridConfig;
    public final String id;
    public final List<GXLayer> layers;
    public final GXProgressConfig progressConfig;
    public final GXScrollConfig scrollConfig;
    public final GXSliderConfig sliderConfig;
    public final String subType;
    public final String type;

    public final GXLayer copy(String id, String css, String type, String str, String str2, GXScrollConfig gXScrollConfig, GXGridConfig gXGridConfig, GXSliderConfig gXSliderConfig, GXProgressConfig gXProgressConfig, List<GXLayer> layers) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(css, "css");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(layers, "layers");
        return new GXLayer(id, css, type, str, str2, gXScrollConfig, gXGridConfig, gXSliderConfig, gXProgressConfig, layers);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GXLayer)) {
            return false;
        }
        GXLayer gXLayer = (GXLayer) obj;
        return Intrinsics.areEqual(this.id, gXLayer.id) && Intrinsics.areEqual(this.css, gXLayer.css) && Intrinsics.areEqual(this.type, gXLayer.type) && Intrinsics.areEqual(this.subType, gXLayer.subType) && Intrinsics.areEqual(this.customNodeClass, gXLayer.customNodeClass) && Intrinsics.areEqual(this.scrollConfig, gXLayer.scrollConfig) && Intrinsics.areEqual(this.gridConfig, gXLayer.gridConfig) && Intrinsics.areEqual(this.sliderConfig, gXLayer.sliderConfig) && Intrinsics.areEqual(this.progressConfig, gXLayer.progressConfig) && Intrinsics.areEqual(this.layers, gXLayer.layers);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.css;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.type;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.subType;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.customNodeClass;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        GXScrollConfig gXScrollConfig = this.scrollConfig;
        int iHashCode6 = (iHashCode5 + (gXScrollConfig != null ? gXScrollConfig.hashCode() : 0)) * 31;
        GXGridConfig gXGridConfig = this.gridConfig;
        int iHashCode7 = (iHashCode6 + (gXGridConfig != null ? gXGridConfig.hashCode() : 0)) * 31;
        GXSliderConfig gXSliderConfig = this.sliderConfig;
        int iHashCode8 = (iHashCode7 + (gXSliderConfig != null ? gXSliderConfig.hashCode() : 0)) * 31;
        GXProgressConfig gXProgressConfig = this.progressConfig;
        int iHashCode9 = (iHashCode8 + (gXProgressConfig != null ? gXProgressConfig.hashCode() : 0)) * 31;
        List<GXLayer> list = this.layers;
        return iHashCode9 + (list != null ? list.hashCode() : 0);
    }

    public final String getCss() {
        return this.css;
    }

    public final String getCustomNodeClass() {
        return this.customNodeClass;
    }

    public final GXGridConfig getGridConfig() {
        return this.gridConfig;
    }

    public final String getId() {
        return this.id;
    }

    public final List<GXLayer> getLayers() {
        return this.layers;
    }

    public final GXProgressConfig getProgressConfig() {
        return this.progressConfig;
    }

    public final GXScrollConfig getScrollConfig() {
        return this.scrollConfig;
    }

    public final GXSliderConfig getSliderConfig() {
        return this.sliderConfig;
    }

    public final String getSubType() {
        return this.subType;
    }

    public final String getType() {
        return this.type;
    }

    public final String getNodeType() {
        String str = this.subType;
        if (str != null) {
            return str;
        }
        return this.type;
    }

    public final boolean isGaiaTemplate() {
        return Intrinsics.areEqual("gaia-template", this.type);
    }

    public final boolean isIconFontType() {
        return Intrinsics.areEqual("iconfont", this.type);
    }

    public final boolean isImageType() {
        return Intrinsics.areEqual("image", this.type);
    }

    public final boolean isLottieType() {
        return Intrinsics.areEqual("lottie", this.type);
    }

    public final boolean isProgressType() {
        return Intrinsics.areEqual("progress", this.type);
    }

    public final boolean isRichTextType() {
        return Intrinsics.areEqual("richtext", this.type);
    }

    public final boolean isTextType() {
        return Intrinsics.areEqual("text", this.type);
    }

    public final boolean isCanMergeType() {
        if (!isContainerType()) {
            if (Intrinsics.areEqual("view", this.type) || Intrinsics.areEqual(this.type, "gaia-template")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean isContainerType() {
        if (!isScrollType() && !isGridType() && !isSliderType()) {
            return false;
        }
        return true;
    }

    public final boolean isCustomType() {
        if (Intrinsics.areEqual(this.type, "custom") && this.customNodeClass != null) {
            return true;
        }
        return false;
    }

    public final boolean isGridType() {
        if (Intrinsics.areEqual(this.type, "gaia-template") && Intrinsics.areEqual(this.subType, "grid")) {
            return true;
        }
        return false;
    }

    public final boolean isScrollType() {
        if (Intrinsics.areEqual(this.type, "gaia-template") && Intrinsics.areEqual(this.subType, "scroll")) {
            return true;
        }
        return false;
    }

    public final boolean isSliderType() {
        if (Intrinsics.areEqual(this.type, "gaia-template") && Intrinsics.areEqual(this.subType, "slider")) {
            return true;
        }
        return false;
    }

    public final boolean isViewType() {
        if (!Intrinsics.areEqual("view", this.type)) {
            if (Intrinsics.areEqual("gaia-template", this.type) && this.subType == null) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean isNestChildTemplateType() {
        GXRegisterCenter.GXIExtensionCompatibility extensionCompatibility$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionCompatibility$GaiaX();
        if (extensionCompatibility$GaiaX != null && extensionCompatibility$GaiaX.isCompatibilityContainerNestTemplateJudgementCondition()) {
            if ((!Intrinsics.areEqual(this.type, "gaia-template") || !Intrinsics.areEqual(this.subType, "custom") || this.customNodeClass != null) && (!Intrinsics.areEqual(this.type, "gaia-template") || this.subType != null || this.customNodeClass != null)) {
                return false;
            }
            return true;
        }
        if (!Intrinsics.areEqual(this.type, "gaia-template") || !Intrinsics.areEqual(this.subType, "custom") || this.customNodeClass != null) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GXLayer(id='");
        sb.append(this.id);
        sb.append("', css='");
        sb.append(this.css);
        sb.append("', type='");
        sb.append(this.type);
        sb.append("', subType=");
        sb.append(this.subType);
        sb.append(", customNodeClass=");
        sb.append(this.customNodeClass);
        sb.append(", scrollConfig=");
        sb.append(this.scrollConfig);
        sb.append(", gridConfig=");
        sb.append(this.gridConfig);
        sb.append(", sliderConfig=");
        sb.append(this.sliderConfig);
        sb.append(", layers=");
        sb.append(this.layers);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        private final boolean isProgressType(String str) {
            return Intrinsics.areEqual(str, "progress");
        }

        public final GXLayer create(JSONObject data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return createLayer(data);
        }

        public final GXLayer createLayer(JSONObject jSONObject) {
            GXRegisterCenterApi.GXIExtensionViewClass extensionViewClass$GaiaX;
            String strConvert = null;
            String strOptString = jSONObject.optString("id", null);
            if (strOptString != null) {
                String strOptString2 = jSONObject.optString("type", null);
                if (strOptString2 != null) {
                    String strOptString3 = jSONObject.optString("class", null);
                    String strOptString4 = jSONObject.optString("sub-type", null);
                    String strOptString5 = jSONObject.optString("view-class-android", null);
                    if (strOptString5 != null && (extensionViewClass$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionViewClass$GaiaX()) != null) {
                        strConvert = extensionViewClass$GaiaX.convert(strOptString5);
                    }
                    GXLayer gXLayerInitLayer = initLayer(strOptString, strOptString3, strOptString2, strOptString4, strConvert, jSONObject);
                    initChildrenLayer(jSONObject, gXLayerInitLayer);
                    return gXLayerInitLayer;
                }
                throw new IllegalArgumentException("Layer must have type property");
            }
            throw new IllegalArgumentException("Layer must have id property");
        }

        private final void initChildrenLayer(JSONObject jSONObject, GXLayer gXLayer) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("layers");
            if (jSONArrayOptJSONArray != null) {
                GXExtJsonKt.forEach(jSONArrayOptJSONArray, new ALambdaS933S0100000_49(gXLayer, 0));
            }
        }

        private final boolean isGridType(String str, String str2) {
            if (Intrinsics.areEqual(str, "gaia-template") && Intrinsics.areEqual(str2, "grid")) {
                return true;
            }
            return false;
        }

        private final boolean isScrollType(String str, String str2) {
            if (Intrinsics.areEqual(str, "gaia-template") && Intrinsics.areEqual(str2, "scroll")) {
                return true;
            }
            return false;
        }

        private final boolean isSliderType(String str, String str2) {
            if (Intrinsics.areEqual(str, "gaia-template") && Intrinsics.areEqual(str2, "slider")) {
                return true;
            }
            return false;
        }

        private final GXLayer initLayer(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject) {
            int iOptInt;
            String str6 = str2;
            Integer num = null;
            String strOptString = jSONObject.optString("direction", null);
            String strOptString2 = jSONObject.optString("edge-insets", null);
            String strOptString3 = jSONObject.optString("item-spacing", null);
            if (strOptString3 == null) {
                strOptString3 = jSONObject.optString("line-spacing", null);
            }
            String strOptString4 = jSONObject.optString("row-spacing", null);
            if (strOptString4 == null) {
                strOptString4 = jSONObject.optString("interitem-spacing", null);
            }
            try {
                iOptInt = jSONObject.optInt("column");
            } catch (Exception unused) {
                iOptInt = 1;
            }
            boolean zOptBoolean = jSONObject.optBoolean("scroll-enable");
            String strOptString5 = jSONObject.optString("gravity", null);
            if (strOptString5 != null) {
                int iHashCode = strOptString5.hashCode();
                if (iHashCode != -1383228885) {
                    if (iHashCode != -1364013995) {
                        if (iHashCode == 115029 && strOptString5.equals("top")) {
                            num = 48;
                        }
                    } else if (strOptString5.equals("center")) {
                        num = 17;
                    }
                } else if (strOptString5.equals("bottom")) {
                    num = 80;
                }
            }
            if (isScrollType(str3, str4)) {
                if (str6 == null) {
                    str6 = str;
                }
                return new GXLayer(str, str6, str3, str4, str5, GXScrollConfig.Companion.create(jSONObject, strOptString, strOptString2, strOptString3, num), null, null, null, new ArrayList());
            }
            if (isGridType(str3, str4)) {
                if (str6 == null) {
                    str6 = str;
                }
                return new GXLayer(str, str6, str3, str4, str5, null, GXGridConfig.Companion.create(jSONObject, strOptString, strOptString2, strOptString3, strOptString4, iOptInt, zOptBoolean), null, null, new ArrayList());
            }
            if (isSliderType(str3, str4)) {
                if (str6 == null) {
                    str6 = str;
                }
                return new GXLayer(str, str6, str3, str4, str5, null, null, GXSliderConfig.Companion.create(jSONObject), null, new ArrayList());
            }
            if (isProgressType(str3)) {
                if (str6 == null) {
                    str6 = str;
                }
                return new GXLayer(str, str6, str3, str4, str5, null, null, null, GXProgressConfig.Companion.create(jSONObject), new ArrayList());
            }
            if (str6 == null) {
                str6 = str;
            }
            return new GXLayer(str, str6, str3, str4, str5, null, null, null, null, new ArrayList());
        }
    }

    public GXLayer(String id, String css, String type, String str, String str2, GXScrollConfig gXScrollConfig, GXGridConfig gXGridConfig, GXSliderConfig gXSliderConfig, GXProgressConfig gXProgressConfig, List<GXLayer> layers) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(css, "css");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(layers, "layers");
        this.id = id;
        this.css = css;
        this.type = type;
        this.subType = str;
        this.customNodeClass = str2;
        this.scrollConfig = gXScrollConfig;
        this.gridConfig = gXGridConfig;
        this.sliderConfig = gXSliderConfig;
        this.progressConfig = gXProgressConfig;
        this.layers = layers;
    }
}
