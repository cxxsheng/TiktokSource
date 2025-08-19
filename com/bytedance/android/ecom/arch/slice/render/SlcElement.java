package com.bytedance.android.ecom.arch.slice.render;

import X.C0CQG;
import X.C1895850zKG;
import X.C321030CbS;
import X.C326580CkP;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfo;
import com.bytedance.android.ecom.arch.slice.render.elements.SlcTypeAdapterFactory;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;

@JsonAdapter(SlcTypeAdapterFactory.class)
/* loaded from: classes53.dex */
public final class SlcElement implements ISlcElement, Cloneable {
    public static final C0CQG Companion = new Object() { // from class: X.0CQG
    };

    @SerializedName("action")
    public final Map<String, IAction> action;

    @SerializedName("active_style")
    public final Map<String, Object> activeStyle;

    @SerializedName("animations")
    public final Map<String, List<C1895850zKG>> animations;

    @SerializedName("attr")
    public final Map<String, Object> attr;
    public transient SlcBindInfo bindInfo;
    public transient boolean childrenHasFor;
    public transient boolean childrenHasIfOrDisplay;

    @SerializedName("click_action")
    public final IAction clickAction;

    @SerializedName("config")
    public final SlcTemplateConfig config;

    @SerializedName("elements")
    public final List<SlcElement> elements;
    public transient C321030CbS forConfigValue;
    public transient long itemKey;

    @SerializedName("long_click_action")
    public final IAction longClickAction;

    @SerializedName(MetaBox.TYPE)
    public final SlcTemplateMeta meta;

    @SerializedName("props")
    public final Map<String, Object> props;

    @SerializedName("storage")
    public final Map<String, Object> storage;

    @SerializedName("style")
    public final Map<String, Object> style;
    public transient boolean textHasTail;

    @SerializedName("type")
    public final String type;

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcElement
    public Map<String, IAction> getAction() {
        return this.action;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcElement
    public Map<String, Object> getActiveStyle() {
        return this.activeStyle;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcElement
    public Map<String, List<C1895850zKG>> getAnimations() {
        return this.animations;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcElement
    public Map<String, Object> getAttr() {
        return this.attr;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcElement
    public IAction getClickAction() {
        return this.clickAction;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcElement
    public SlcTemplateConfig getConfig() {
        return this.config;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcElement
    public List<SlcElement> getElements() {
        return this.elements;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcElement
    public IAction getLongClickAction() {
        return this.longClickAction;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcElement
    public SlcTemplateMeta getMeta() {
        return this.meta;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcElement
    public Map<String, Object> getProps() {
        return this.props;
    }

    public final Map<String, Object> getStorage() {
        return this.storage;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcElement
    public Map<String, Object> getStyle() {
        return this.style;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcElement
    public String getType() {
        return this.type;
    }

    public Object clone() {
        return super.clone();
    }

    public String toString() {
        String type = getType();
        if (type == null) {
            return "";
        }
        return type;
    }

    public SlcElement() {
        this("", null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final SlcElement deepClone() {
        Object objClone = clone();
        if (objClone != null) {
            SlcElement slcElement = (SlcElement) objClone;
            slcElement.itemKey = C326580CkP.LIZ.addAndGet(1L);
            return slcElement;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ecom.arch.slice.render.SlcElement");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SlcElement(String str, SlcTemplateMeta slcTemplateMeta, SlcTemplateConfig slcTemplateConfig, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, List<SlcElement> list, Map<String, ? extends Object> map3, Map<String, ? extends Object> map4, Map<String, ? extends Object> map5, Map<String, ? extends List<C1895850zKG>> map6, IAction iAction, IAction iAction2, Map<String, ? extends IAction> map7, SlcBindInfo slcBindInfo) {
        this.type = str;
        this.meta = slcTemplateMeta;
        this.config = slcTemplateConfig;
        this.props = map;
        this.attr = map2;
        this.elements = list;
        this.style = map3;
        this.activeStyle = map4;
        this.storage = map5;
        this.animations = map6;
        this.clickAction = iAction;
        this.longClickAction = iAction2;
        this.action = map7;
        this.bindInfo = slcBindInfo;
        this.itemKey = C326580CkP.LIZ.addAndGet(1L);
    }
}
