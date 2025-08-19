package com.alibaba.gaiax.template;

import com.alibaba.gaiax.GXTemplateEngine;
import com.alibaba.gaiax.template.animation.GXAnimationBinding;
import com.alibaba.gaiax.template.factory.GXDataBindingFactory;
import com.alibaba.gaiax.template.factory.GXExpressionFactory;
import com.alibaba.gaiax.template.utils.GXCssFileParserUtils;
import com.alibaba.gaiax.utils.GXExtJsonKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXTemplateInfo {
    public static final Companion Companion = new Companion();
    public final Map<String, GXAnimationBinding> animation;
    public List<GXTemplateInfo> children;
    public final Map<String, GXIExpression> config;
    public final Map<String, GXCss> css;
    public final Map<String, GXDataBinding> data;
    public final Map<String, GXEventBinding> event;
    public String expVersion;
    public final Lazy isJsExist$delegate;
    public final String js;
    public final GXLayer layer;
    public JSONObject rawConfigJson;
    public JSONObject rawCssJson;
    public JSONObject rawDataBindingJson;
    public JSONObject rawLayerJson;
    public GXTemplate template;
    public final Map<String, GXTrackBinding> track;

    private Object[] getObjects() {
        return new Object[]{this.layer, this.css, this.data, this.event, this.track, this.animation, this.config, this.js};
    }

    public final GXTemplateInfo copy(GXLayer layer, Map<String, GXCss> css, Map<String, GXDataBinding> map, Map<String, GXEventBinding> map2, Map<String, GXTrackBinding> map3, Map<String, GXAnimationBinding> map4, Map<String, GXIExpression> map5, String str) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(css, "css");
        return new GXTemplateInfo(layer, css, map, map2, map3, map4, map5, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GXTemplateInfo) {
            return CheckNpe.checkEqual(((GXTemplateInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public final boolean isJsExist() {
        return ((Boolean) this.isJsExist$delegate.getValue()).booleanValue();
    }

    public String toString() {
        return CheckNpe.toStringFormat("GXTemplateInfo:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final Map<String, GXAnimationBinding> getAnimation() {
        return this.animation;
    }

    public final List<GXTemplateInfo> getChildren() {
        return this.children;
    }

    public final Map<String, GXIExpression> getConfig() {
        return this.config;
    }

    public final Map<String, GXCss> getCss() {
        return this.css;
    }

    public final Map<String, GXDataBinding> getData() {
        return this.data;
    }

    public final Map<String, GXEventBinding> getEvent() {
        return this.event;
    }

    public final String getExpVersion() {
        return this.expVersion;
    }

    public final String getJs() {
        return this.js;
    }

    public final GXLayer getLayer() {
        return this.layer;
    }

    public final Map<String, GXTrackBinding> getTrack() {
        return this.track;
    }

    public final JSONObject getRawConfigJson() {
        JSONObject jSONObject = this.rawConfigJson;
        if (jSONObject == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rawConfigJson");
        }
        return jSONObject;
    }

    public final JSONObject getRawCssJson() {
        JSONObject jSONObject = this.rawCssJson;
        if (jSONObject == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rawCssJson");
        }
        return jSONObject;
    }

    public final JSONObject getRawDataBindingJson() {
        JSONObject jSONObject = this.rawDataBindingJson;
        if (jSONObject == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rawDataBindingJson");
        }
        return jSONObject;
    }

    public final JSONObject getRawLayerJson() {
        JSONObject jSONObject = this.rawLayerJson;
        if (jSONObject == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rawLayerJson");
        }
        return jSONObject;
    }

    public final GXTemplate getTemplate() {
        GXTemplate gXTemplate = this.template;
        if (gXTemplate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("template");
        }
        return gXTemplate;
    }

    public final boolean isTemplate() {
        return Intrinsics.areEqual(this.layer.getType(), "gaia-template");
    }

    public final boolean checkJS() {
        Boolean boolValueOf;
        boolean z;
        String str = this.js;
        if (str != null) {
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return true;
        }
        List<GXTemplateInfo> list = this.children;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((GXTemplateInfo) it.next()).checkJS()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void setChildren(List<GXTemplateInfo> list) {
        this.children = list;
    }

    public final void setExpVersion(String str) {
        this.expVersion = str;
    }

    public final void setRawConfigJson(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        this.rawConfigJson = jSONObject;
    }

    public final void setRawCssJson(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        this.rawCssJson = jSONObject;
    }

    public final void setRawDataBindingJson(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        this.rawDataBindingJson = jSONObject;
    }

    public final void setRawLayerJson(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        this.rawLayerJson = jSONObject;
    }

    public final void setTemplate(GXTemplate gXTemplate) {
        Intrinsics.checkNotNullParameter(gXTemplate, "<set-?>");
        this.template = gXTemplate;
    }

    public static final class Companion {
        public final JSONObject parseCss(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return GXCssFileParserUtils.Companion.getInstance().parseToJson(value);
        }

        public final JSONObject parseDataBinding(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return GXExtJsonKt.safeParseToJson(value);
        }

        public final JSONObject parseLayer(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return GXExtJsonKt.safeParseToJson(value);
        }

        public final GXTemplateInfo createTemplate(GXTemplateItem templateItem) {
            Intrinsics.checkNotNullParameter(templateItem, "templateItem");
            GXTemplateInfo gXTemplateInfoCreateTemplate = createTemplate(GXTemplateEngine.Companion.getInstance().getData$GaiaX().getTemplateSource().getTemplate(templateItem));
            GXTemplateInfo.Companion.initChildren(gXTemplateInfoCreateTemplate, templateItem);
            return gXTemplateInfoCreateTemplate;
        }

        private final GXTemplateInfo createTemplate(GXTemplate gXTemplate) throws JSONException {
            JSONObject jSONObjectSafeParseToJson = GXExtJsonKt.safeParseToJson(gXTemplate.getLayer());
            if (jSONObjectSafeParseToJson.length() > 0) {
                JSONObject toJson = GXCssFileParserUtils.Companion.getInstance().parseToJson(gXTemplate.getCss());
                JSONObject jSONObjectSafeParseToJson2 = GXExtJsonKt.safeParseToJson(gXTemplate.getDataBind());
                String js = gXTemplate.getJs();
                JSONObject jSONObjectOptJSONObject = jSONObjectSafeParseToJson2.optJSONObject("data");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectSafeParseToJson2.optJSONObject("event");
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectSafeParseToJson2.optJSONObject("track");
                if (jSONObjectOptJSONObject3 == null) {
                    jSONObjectOptJSONObject3 = new JSONObject();
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObjectSafeParseToJson2.optJSONObject("config");
                if (jSONObjectOptJSONObject4 == null) {
                    jSONObjectOptJSONObject4 = new JSONObject();
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObjectSafeParseToJson2.optJSONObject("animation");
                if (jSONObjectOptJSONObject5 == null) {
                    jSONObjectOptJSONObject5 = new JSONObject();
                }
                String str = null;
                String strOptString = jSONObjectSafeParseToJson.optString("exp-version", null);
                GXLayer gXLayerCreate = GXLayer.Companion.create(jSONObjectSafeParseToJson);
                Map<String, GXCss> mapCreateCss = createCss(gXLayerCreate, toJson);
                Map<String, GXDataBinding> mapCreateData = createData(strOptString, jSONObjectOptJSONObject);
                Map<String, GXEventBinding> mapCreateEvent = createEvent(strOptString, jSONObjectOptJSONObject2);
                Map<String, GXTrackBinding> mapCreateTrack = createTrack(strOptString, jSONObjectOptJSONObject3);
                Map<String, GXIExpression> mapCreateConfig = createConfig(strOptString, jSONObjectOptJSONObject4);
                Map<String, GXAnimationBinding> mapCreateAnimation = createAnimation(strOptString, jSONObjectOptJSONObject5);
                if (js.length() != 0) {
                    str = js;
                }
                GXTemplateInfo gXTemplateInfo = new GXTemplateInfo(gXLayerCreate, mapCreateCss, mapCreateData, mapCreateEvent, mapCreateTrack, mapCreateAnimation, mapCreateConfig, str);
                gXTemplateInfo.setTemplate(gXTemplate);
                gXTemplateInfo.setRawCssJson(toJson);
                gXTemplateInfo.setRawDataBindingJson(jSONObjectSafeParseToJson2);
                gXTemplateInfo.setRawLayerJson(jSONObjectSafeParseToJson);
                gXTemplateInfo.setRawConfigJson(jSONObjectOptJSONObject4);
                gXTemplateInfo.setExpVersion(strOptString);
                return gXTemplateInfo;
            }
            throw new IllegalArgumentException("Template layer mustn't empty");
        }

        private final Map<String, GXCss> createCss(GXLayer gXLayer, JSONObject jSONObject) throws JSONException {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            createCss(linkedHashMap, jSONObject, gXLayer);
            return linkedHashMap;
        }

        private final void initChildren(GXTemplateInfo gXTemplateInfo, GXTemplateItem gXTemplateItem) {
            forChildrenTemplate(gXTemplateInfo.getLayer(), new ALambdaS521S0200000_49(gXTemplateItem, gXTemplateInfo, 0));
        }

        private final Map<String, GXIExpression> createConfig(String str, JSONObject jSONObject) {
            GXIExpression gXIExpressionCreate;
            if (jSONObject.length() <= 0) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "configJson.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject.optString(next, null);
                if (next != null && strOptString != null && next.length() > 0 && (gXIExpressionCreate = GXExpressionFactory.INSTANCE.create(str, strOptString)) != null) {
                    linkedHashMap.put(next, gXIExpressionCreate);
                }
            }
            return linkedHashMap;
        }

        private final Map<String, GXDataBinding> createData(String str, JSONObject jSONObject) {
            GXDataBinding gXDataBindingCreate;
            if (jSONObject.length() > 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "dataJson.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (next != null && objOpt != null && (gXDataBindingCreate = GXDataBindingFactory.INSTANCE.create(str, objOpt)) != null) {
                        linkedHashMap.put(next, gXDataBindingCreate);
                    }
                }
                return linkedHashMap;
            }
            return null;
        }

        private final void forChildrenTemplate(GXLayer gXLayer, Function1<? super GXLayer, Unit> function1) {
            for (GXLayer gXLayer2 : gXLayer.getLayers()) {
                if (gXLayer2.isNestChildTemplateType()) {
                    function1.invoke(gXLayer2);
                }
                GXTemplateInfo.Companion.forChildrenTemplate(gXLayer2, function1);
            }
        }

        private final Map<String, GXAnimationBinding> createAnimation(String str, JSONObject jSONObject) {
            GXAnimationBinding gXAnimationBindingCreate;
            if (jSONObject.length() > 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "animationJson.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (next != null && objOpt != null && next.length() > 0 && (objOpt instanceof JSONObject) && (gXAnimationBindingCreate = GXAnimationBinding.Companion.create(str, (JSONObject) objOpt)) != null) {
                        linkedHashMap.put(next, gXAnimationBindingCreate);
                    }
                }
                return linkedHashMap;
            }
            return null;
        }

        private final Map<String, GXEventBinding> createEvent(String str, JSONObject jSONObject) {
            GXIExpression gXIExpressionCreate;
            if (jSONObject.length() > 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "eventJson.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (next != null && objOpt != null && next.length() > 0 && (gXIExpressionCreate = GXExpressionFactory.INSTANCE.create(str, objOpt)) != null) {
                        linkedHashMap.put(next, new GXEventBinding(gXIExpressionCreate));
                    }
                }
                return linkedHashMap;
            }
            return null;
        }

        private final Map<String, GXTrackBinding> createTrack(String str, JSONObject jSONObject) {
            GXIExpression gXIExpressionCreate;
            if (jSONObject.length() > 0) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "eventJson.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (next != null && objOpt != null && next.length() > 0 && (gXIExpressionCreate = GXExpressionFactory.INSTANCE.create(str, objOpt)) != null) {
                        linkedHashMap.put(next, new GXTrackBinding(gXIExpressionCreate));
                    }
                }
                return linkedHashMap;
            }
            return null;
        }

        private final Map<String, GXCss> createCss(Map<String, GXCss> map, JSONObject jSONObject, GXLayer gXLayer) throws JSONException {
            String id = gXLayer.getId();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(gXLayer.getCss());
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(id);
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = new JSONObject();
            }
            if (jSONObjectOptJSONObject.length() > 0 || jSONObjectOptJSONObject2.length() > 0) {
                JSONObject jSONObject2 = new JSONObject();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "cssByCssId.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObjectOptJSONObject.opt(next));
                }
                Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "cssByLayerId.keys()");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject2.put(next2, jSONObjectOptJSONObject2.opt(next2));
                }
                map.put(id, GXCss.Companion.create(jSONObject2));
            }
            Iterator<T> it = gXLayer.getLayers().iterator();
            while (it.hasNext()) {
                GXTemplateInfo.Companion.createCss(map, jSONObject, (GXLayer) it.next());
            }
            return map;
        }
    }

    public final GXCss findCss(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.css.get(id);
    }

    public final GXLayer findLayer(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return findLayer(id, this.layer);
    }

    public final GXAnimationBinding findAnimation(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Map<String, GXAnimationBinding> map = this.animation;
        if (map != null) {
            return map.get(id);
        }
        return null;
    }

    public final GXDataBinding findData(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Map<String, GXDataBinding> map = this.data;
        if (map != null) {
            return map.get(id);
        }
        return null;
    }

    public final GXEventBinding findEvent(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Map<String, GXEventBinding> map = this.event;
        if (map != null) {
            return map.get(id);
        }
        return null;
    }

    public final GXTrackBinding findTrack(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Map<String, GXTrackBinding> map = this.track;
        if (map != null) {
            return map.get(id);
        }
        return null;
    }

    public final GXTemplateInfo getChildTemplateInfo(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        List<GXTemplateInfo> list = this.children;
        if (list != null) {
            for (GXTemplateInfo gXTemplateInfo : list) {
                if (Intrinsics.areEqual(gXTemplateInfo.layer.getId(), id)) {
                    return gXTemplateInfo;
                }
            }
            return null;
        }
        return null;
    }

    public final JSONObject getConfig(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        Map<String, GXIExpression> map = this.config;
        if (map != null) {
            for (Map.Entry<String, GXIExpression> entry : map.entrySet()) {
                String key = entry.getKey();
                Object objValue = entry.getValue().value(jSONObject);
                if (objValue == null) {
                    objValue = "";
                }
                jSONObject2.put(key, objValue);
            }
        }
        return jSONObject2;
    }

    private final GXLayer findLayer(String str, GXLayer gXLayer) {
        if (Intrinsics.areEqual(str, gXLayer.getId())) {
            return gXLayer;
        }
        Iterator<T> it = gXLayer.getLayers().iterator();
        while (it.hasNext()) {
            GXLayer gXLayerFindLayer = findLayer(str, (GXLayer) it.next());
            if (gXLayerFindLayer != null) {
                return gXLayerFindLayer;
            }
        }
        return null;
    }

    public GXTemplateInfo(GXLayer layer, Map<String, GXCss> css, Map<String, GXDataBinding> map, Map<String, GXEventBinding> map2, Map<String, GXTrackBinding> map3, Map<String, GXAnimationBinding> map4, Map<String, GXIExpression> map5, String str) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(css, "css");
        this.layer = layer;
        this.css = css;
        this.data = map;
        this.event = map2;
        this.track = map3;
        this.animation = map4;
        this.config = map5;
        this.js = str;
        this.isJsExist$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 3));
    }
}
