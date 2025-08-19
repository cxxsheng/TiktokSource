package com.alibaba.gaiax;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.api.IGXRegisterCenter;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.render.node.GXINodeEvent;
import com.alibaba.gaiax.render.node.GXTemplateNode;
import com.alibaba.gaiax.render.view.GXViewFactory;
import com.alibaba.gaiax.render.view.container.GXContainer;
import com.alibaba.gaiax.render.view.container.GXContainerViewAdapter;
import com.alibaba.gaiax.template.GXFlexBox;
import com.alibaba.gaiax.template.GXGridConfig;
import com.alibaba.gaiax.template.GXMeasureSize;
import com.alibaba.gaiax.template.GXScrollConfig;
import com.alibaba.gaiax.template.GXStyle;
import com.alibaba.gaiax.template.GXTemplateInfo;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.alibaba.gaiax.template.animation.GXLottieAnimation;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXRegisterCenter implements IGXRegisterCenter {
    public static final Companion Companion = new Companion();
    public static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(0));
    public GXRegisterCenterApi.GXIExtensionBizMap extensionBizMap;
    public GXRegisterCenterApi.GXIExtensionColor extensionColor;
    public GXIExtensionCompatibility extensionCompatibility;
    public GXIExtensionContainerDataUpdate extensionContainerDataUpdate;
    public GXIExtensionContainerItemBind extensionContainerItemBind;
    public GXRegisterCenterApi.GXIExtensionDataBinding extensionDataBinding;
    public GXIExtensionDynamicProperty extensionDynamicProperty;
    public GXRegisterCenterApi.GXIExtensionException extensionException;
    public GXRegisterCenterApi.GXIExtensionExpression extensionExpression;
    public GXIExtensionGrid extensionGrid;
    public GXIExtensionLottieAnimation extensionLottieAnimation;
    public GXIExtensionNodeEvent extensionNodeEvent;
    public GXIExtensionScroll extensionScroll;
    public GXRegisterCenterApi.GXIExtensionSize extensionSize;
    public GXRegisterCenterApi.GXIExtensionStaticProperty extensionStaticProperty;
    public GXRegisterCenterApi.GXIExtensionViewClass extensionViewClass;
    public GXRegisterCenterApi.GXImageLoader imageLoader;
    public GXRegisterCenterApi.GXMonitor monitor;
    public final GXRegisterCenter$defaultImageLoader$1 defaultImageLoader = new GXRegisterCenterApi.GXImageLoader() { // from class: com.alibaba.gaiax.GXRegisterCenter$defaultImageLoader$1
        @Override // com.alibaba.gaiax.api.GXRegisterCenterApi.GXImageLoader
        public void loadImage(String imageUrl, GXRegisterCenterApi.GXImageDownloadCallback callback) {
            Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
            Intrinsics.checkNotNullParameter(callback, "callback");
            callback.onError();
        }
    };
    public final GXRegisterCenter$defaultExtensionViewClass$1 defaultExtensionViewClass = new GXRegisterCenterApi.GXIExtensionViewClass() { // from class: com.alibaba.gaiax.GXRegisterCenter$defaultExtensionViewClass$1
        @Override // com.alibaba.gaiax.api.GXRegisterCenterApi.GXIExtensionViewClass
        public String convert(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return value;
        }
    };

    /* loaded from: classes44.dex */
    public static final class Companion {
        public final GXRegisterCenter getInstance() {
            return (GXRegisterCenter) GXRegisterCenter.instance$delegate.getValue();
        }
    }

    public interface GXIExtensionCompatibility {

        public static final class DefaultImpls {
            public static boolean isCompatibilityContainerDataPassSequence(GXIExtensionCompatibility gXIExtensionCompatibility) {
                return false;
            }

            public static boolean isCompatibilityContainerNestTemplateJudgementCondition(GXIExtensionCompatibility gXIExtensionCompatibility) {
                return false;
            }

            public static boolean isCompatibilityDataBindingFitContent(GXIExtensionCompatibility gXIExtensionCompatibility) {
                return false;
            }

            public static boolean isPreventAccessibilityThrowException(GXIExtensionCompatibility gXIExtensionCompatibility) {
                return false;
            }

            public static boolean isPreventContainerDataSourceThrowException(GXIExtensionCompatibility gXIExtensionCompatibility) {
                return false;
            }

            public static boolean isPreventFitContentThrowException(GXIExtensionCompatibility gXIExtensionCompatibility) {
                return false;
            }

            public static boolean isPreventIconFontTypefaceThrowException(GXIExtensionCompatibility gXIExtensionCompatibility) {
                return false;
            }
        }

        boolean isCompatibilityContainerDataPassSequence();

        boolean isCompatibilityContainerNestTemplateJudgementCondition();

        boolean isCompatibilityDataBindingFitContent();

        boolean isPreventAccessibilityThrowException();

        boolean isPreventContainerDataSourceThrowException();

        boolean isPreventFitContentThrowException();

        boolean isPreventIconFontTypefaceThrowException();
    }

    public interface GXIExtensionContainerDataUpdate {
        void update(GXTemplateContext gXTemplateContext, GXContainerViewAdapter gXContainerViewAdapter, JSONArray jSONArray, JSONArray jSONArray2);
    }

    public interface GXIExtensionContainerItemBind {
        Object bindViewHolder(Object obj, ViewGroup viewGroup, GXMeasureSize gXMeasureSize, GXTemplateItem gXTemplateItem, int i, GXTemplateNode gXTemplateNode, JSONObject jSONObject);
    }

    public interface GXIExtensionDynamicProperty {
        Object convert(GXParams gXParams);

        public static final class GXParams {
            public GXStyle cssStyle;
            public GXFlexBox flexBox;
            public GXGridConfig gridConfig;
            public final String propertyName;
            public final Object value;

            private Object[] getObjects() {
                return new Object[]{this.propertyName, this.value};
            }

            public final GXParams copy(String propertyName, Object value) {
                Intrinsics.checkNotNullParameter(propertyName, "propertyName");
                Intrinsics.checkNotNullParameter(value, "value");
                return new GXParams(propertyName, value);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof GXParams) {
                    return CheckNpe.checkEqual(((GXParams) obj).getObjects(), getObjects());
                }
                return false;
            }

            public int hashCode() {
                return Objects.hash(getObjects());
            }

            public String toString() {
                return CheckNpe.toStringFormat("GXRegisterCenter$GXIExtensionDynamicProperty$GXParams:%s,%s", getObjects());
            }

            public final GXStyle getCssStyle() {
                return this.cssStyle;
            }

            public final GXFlexBox getFlexBox() {
                return this.flexBox;
            }

            public final GXGridConfig getGridConfig() {
                return this.gridConfig;
            }

            public final String getPropertyName() {
                return this.propertyName;
            }

            public final Object getValue() {
                return this.value;
            }

            public final void setCssStyle(GXStyle gXStyle) {
                this.cssStyle = gXStyle;
            }

            public final void setFlexBox(GXFlexBox gXFlexBox) {
                this.flexBox = gXFlexBox;
            }

            public final void setGridConfig(GXGridConfig gXGridConfig) {
                this.gridConfig = gXGridConfig;
            }

            public GXParams(String propertyName, Object value) {
                Intrinsics.checkNotNullParameter(propertyName, "propertyName");
                Intrinsics.checkNotNullParameter(value, "value");
                this.propertyName = propertyName;
                this.value = value;
            }
        }
    }

    public interface GXIExtensionGrid {
        Object convert(String str, GXTemplateContext gXTemplateContext, GXGridConfig gXGridConfig);
    }

    public interface GXIExtensionLottieAnimation {
        GXLottieAnimation create();
    }

    public interface GXIExtensionNodeEvent {
        GXINodeEvent create();
    }

    public interface GXIExtensionScroll {

        public static final class DefaultImpls {
            public static Object convert(GXIExtensionScroll gXIExtensionScroll, String propertyName, GXTemplateContext gxTemplateContext, GXScrollConfig scrollConfig) {
                Intrinsics.checkNotNullParameter(propertyName, "propertyName");
                Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
                Intrinsics.checkNotNullParameter(scrollConfig, "scrollConfig");
                return null;
            }

            public static void scrollIndex(GXIExtensionScroll gXIExtensionScroll, GXTemplateContext gxTemplateContext, GXContainer container, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
                Intrinsics.checkNotNullParameter(container, "container");
            }
        }

        Object convert(String str, GXTemplateContext gXTemplateContext, GXScrollConfig gXScrollConfig);

        void scrollIndex(GXTemplateContext gXTemplateContext, GXContainer gXContainer, JSONObject jSONObject);
    }

    public interface GXIExtensionTemplateInfoSource {
        GXTemplateInfo getTemplateInfo(GXTemplateItem gXTemplateItem);
    }

    public final GXRegisterCenterApi.GXIExtensionBizMap getExtensionBizMap$GaiaX() {
        return this.extensionBizMap;
    }

    public final GXRegisterCenterApi.GXIExtensionColor getExtensionColor$GaiaX() {
        return this.extensionColor;
    }

    public final GXIExtensionCompatibility getExtensionCompatibility$GaiaX() {
        return this.extensionCompatibility;
    }

    public final GXIExtensionContainerDataUpdate getExtensionContainerDataUpdate$GaiaX() {
        return this.extensionContainerDataUpdate;
    }

    public final GXIExtensionContainerItemBind getExtensionContainerItemBind$GaiaX() {
        return this.extensionContainerItemBind;
    }

    public final GXRegisterCenterApi.GXIExtensionDataBinding getExtensionDataBinding$GaiaX() {
        return this.extensionDataBinding;
    }

    public final GXIExtensionDynamicProperty getExtensionDynamicProperty$GaiaX() {
        return this.extensionDynamicProperty;
    }

    public final GXRegisterCenterApi.GXIExtensionException getExtensionException$GaiaX() {
        return this.extensionException;
    }

    public final GXRegisterCenterApi.GXIExtensionExpression getExtensionExpression$GaiaX() {
        return this.extensionExpression;
    }

    public final GXIExtensionGrid getExtensionGrid$GaiaX() {
        return this.extensionGrid;
    }

    public final GXIExtensionLottieAnimation getExtensionLottieAnimation$GaiaX() {
        return this.extensionLottieAnimation;
    }

    public final GXIExtensionNodeEvent getExtensionNodeEvent$GaiaX() {
        return this.extensionNodeEvent;
    }

    public final GXIExtensionScroll getExtensionScroll$GaiaX() {
        return this.extensionScroll;
    }

    public final GXRegisterCenterApi.GXIExtensionSize getExtensionSize$GaiaX() {
        return this.extensionSize;
    }

    public final GXRegisterCenterApi.GXIExtensionStaticProperty getExtensionStaticProperty$GaiaX() {
        return this.extensionStaticProperty;
    }

    public final GXRegisterCenterApi.GXMonitor getMonitor() {
        return this.monitor;
    }

    public final GXRegisterCenterApi.GXIExtensionViewClass getExtensionViewClass$GaiaX() {
        GXRegisterCenterApi.GXIExtensionViewClass gXIExtensionViewClass = this.extensionViewClass;
        if (gXIExtensionViewClass == null) {
            return this.defaultExtensionViewClass;
        }
        return gXIExtensionViewClass;
    }

    public final GXRegisterCenterApi.GXImageLoader getImageLoader$GaiaX() {
        GXRegisterCenterApi.GXImageLoader gXImageLoader = this.imageLoader;
        if (gXImageLoader == null) {
            return this.defaultImageLoader;
        }
        return gXImageLoader;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public void reset() {
        this.extensionBizMap = null;
        this.extensionDataBinding = null;
        this.extensionColor = null;
        this.extensionSize = null;
        this.extensionDynamicProperty = null;
        this.extensionStaticProperty = null;
        this.extensionScroll = null;
        this.extensionGrid = null;
        this.extensionNodeEvent = null;
        this.extensionCompatibility = null;
        this.extensionExpression = null;
        this.extensionContainerDataUpdate = null;
        this.extensionContainerItemBind = null;
        this.extensionException = null;
    }

    public final void setExtensionBizMap$GaiaX(GXRegisterCenterApi.GXIExtensionBizMap gXIExtensionBizMap) {
        this.extensionBizMap = gXIExtensionBizMap;
    }

    public final void setExtensionColor$GaiaX(GXRegisterCenterApi.GXIExtensionColor gXIExtensionColor) {
        this.extensionColor = gXIExtensionColor;
    }

    public final void setExtensionCompatibility$GaiaX(GXIExtensionCompatibility gXIExtensionCompatibility) {
        this.extensionCompatibility = gXIExtensionCompatibility;
    }

    public final void setExtensionContainerDataUpdate$GaiaX(GXIExtensionContainerDataUpdate gXIExtensionContainerDataUpdate) {
        this.extensionContainerDataUpdate = gXIExtensionContainerDataUpdate;
    }

    public final void setExtensionContainerItemBind$GaiaX(GXIExtensionContainerItemBind gXIExtensionContainerItemBind) {
        this.extensionContainerItemBind = gXIExtensionContainerItemBind;
    }

    public final void setExtensionDataBinding$GaiaX(GXRegisterCenterApi.GXIExtensionDataBinding gXIExtensionDataBinding) {
        this.extensionDataBinding = gXIExtensionDataBinding;
    }

    public final void setExtensionDynamicProperty$GaiaX(GXIExtensionDynamicProperty gXIExtensionDynamicProperty) {
        this.extensionDynamicProperty = gXIExtensionDynamicProperty;
    }

    public final void setExtensionException$GaiaX(GXRegisterCenterApi.GXIExtensionException gXIExtensionException) {
        this.extensionException = gXIExtensionException;
    }

    public final void setExtensionExpression$GaiaX(GXRegisterCenterApi.GXIExtensionExpression gXIExtensionExpression) {
        this.extensionExpression = gXIExtensionExpression;
    }

    public final void setExtensionGrid$GaiaX(GXIExtensionGrid gXIExtensionGrid) {
        this.extensionGrid = gXIExtensionGrid;
    }

    public final void setExtensionLottieAnimation$GaiaX(GXIExtensionLottieAnimation gXIExtensionLottieAnimation) {
        this.extensionLottieAnimation = gXIExtensionLottieAnimation;
    }

    public final void setExtensionNodeEvent$GaiaX(GXIExtensionNodeEvent gXIExtensionNodeEvent) {
        this.extensionNodeEvent = gXIExtensionNodeEvent;
    }

    public final void setExtensionScroll$GaiaX(GXIExtensionScroll gXIExtensionScroll) {
        this.extensionScroll = gXIExtensionScroll;
    }

    public final void setExtensionSize$GaiaX(GXRegisterCenterApi.GXIExtensionSize gXIExtensionSize) {
        this.extensionSize = gXIExtensionSize;
    }

    public final void setExtensionStaticProperty$GaiaX(GXRegisterCenterApi.GXIExtensionStaticProperty gXIExtensionStaticProperty) {
        this.extensionStaticProperty = gXIExtensionStaticProperty;
    }

    public final void setExtensionViewClass$GaiaX(GXRegisterCenterApi.GXIExtensionViewClass gXIExtensionViewClass) {
        this.extensionViewClass = gXIExtensionViewClass;
    }

    public final void setImageLoader$GaiaX(GXRegisterCenterApi.GXImageLoader gXImageLoader) {
        this.imageLoader = gXImageLoader;
    }

    public final void setMonitor(GXRegisterCenterApi.GXMonitor gXMonitor) {
        this.monitor = gXMonitor;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public /* bridge */ /* synthetic */ IGXRegisterCenter registerExtensionBizMapRelation(GXRegisterCenterApi.GXIExtensionBizMap gXIExtensionBizMap) {
        registerExtensionBizMapRelation(gXIExtensionBizMap);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public /* bridge */ /* synthetic */ IGXRegisterCenter registerExtensionColor(GXRegisterCenterApi.GXIExtensionColor gXIExtensionColor) {
        registerExtensionColor(gXIExtensionColor);
        return this;
    }

    public final GXRegisterCenter registerExtensionCompatibility(GXIExtensionCompatibility extensionCompatibility) {
        Intrinsics.checkNotNullParameter(extensionCompatibility, "extensionCompatibility");
        this.extensionCompatibility = extensionCompatibility;
        return this;
    }

    public final GXRegisterCenter registerExtensionContainerDataUpdate(GXIExtensionContainerDataUpdate extensionContainerDataUpdate) {
        Intrinsics.checkNotNullParameter(extensionContainerDataUpdate, "extensionContainerDataUpdate");
        this.extensionContainerDataUpdate = extensionContainerDataUpdate;
        return this;
    }

    public final GXRegisterCenter registerExtensionContainerItemBind(GXIExtensionContainerItemBind extensionContainerItemBind) {
        Intrinsics.checkNotNullParameter(extensionContainerItemBind, "extensionContainerItemBind");
        this.extensionContainerItemBind = extensionContainerItemBind;
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public /* bridge */ /* synthetic */ IGXRegisterCenter registerExtensionDataBinding(GXRegisterCenterApi.GXIExtensionDataBinding gXIExtensionDataBinding) {
        registerExtensionDataBinding(gXIExtensionDataBinding);
        return this;
    }

    public final GXRegisterCenter registerExtensionDynamicProperty(GXIExtensionDynamicProperty extensionDynamicProperty) {
        Intrinsics.checkNotNullParameter(extensionDynamicProperty, "extensionDynamicProperty");
        this.extensionDynamicProperty = extensionDynamicProperty;
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public /* bridge */ /* synthetic */ IGXRegisterCenter registerExtensionException(GXRegisterCenterApi.GXIExtensionException gXIExtensionException) {
        registerExtensionException(gXIExtensionException);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public /* bridge */ /* synthetic */ IGXRegisterCenter registerExtensionExpression(GXRegisterCenterApi.GXIExtensionExpression gXIExtensionExpression) {
        registerExtensionExpression(gXIExtensionExpression);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public /* bridge */ /* synthetic */ IGXRegisterCenter registerExtensionFontFamily(GXRegisterCenterApi.GXIExtensionFontFamily gXIExtensionFontFamily) {
        registerExtensionFontFamily(gXIExtensionFontFamily);
        return this;
    }

    public final GXRegisterCenter registerExtensionGrid(GXIExtensionGrid extensionGrid) {
        Intrinsics.checkNotNullParameter(extensionGrid, "extensionGrid");
        this.extensionGrid = extensionGrid;
        return this;
    }

    public final GXRegisterCenter registerExtensionLottieAnimation(GXIExtensionLottieAnimation extensionLottieAnimation) {
        Intrinsics.checkNotNullParameter(extensionLottieAnimation, "extensionLottieAnimation");
        this.extensionLottieAnimation = extensionLottieAnimation;
        return this;
    }

    public final GXRegisterCenter registerExtensionNodeEvent(GXIExtensionNodeEvent extensionNodeEvent) {
        Intrinsics.checkNotNullParameter(extensionNodeEvent, "extensionNodeEvent");
        this.extensionNodeEvent = extensionNodeEvent;
        return this;
    }

    public final GXRegisterCenter registerExtensionScroll(GXIExtensionScroll extensionScroll) {
        Intrinsics.checkNotNullParameter(extensionScroll, "extensionScroll");
        this.extensionScroll = extensionScroll;
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public /* bridge */ /* synthetic */ IGXRegisterCenter registerExtensionSize(GXRegisterCenterApi.GXIExtensionSize gXIExtensionSize) {
        registerExtensionSize(gXIExtensionSize);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public /* bridge */ /* synthetic */ IGXRegisterCenter registerExtensionStaticProperty(GXRegisterCenterApi.GXIExtensionStaticProperty gXIExtensionStaticProperty) {
        registerExtensionStaticProperty(gXIExtensionStaticProperty);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public /* bridge */ /* synthetic */ IGXRegisterCenter registerExtensionViewClass(GXRegisterCenterApi.GXIExtensionViewClass gXIExtensionViewClass) {
        registerExtensionViewClass(gXIExtensionViewClass);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public /* bridge */ /* synthetic */ IGXRegisterCenter registerGXMonitor(GXRegisterCenterApi.GXMonitor gXMonitor) {
        registerGXMonitor(gXMonitor);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public /* bridge */ /* synthetic */ IGXRegisterCenter registerImageLoader(GXRegisterCenterApi.GXImageLoader gXImageLoader) {
        registerImageLoader(gXImageLoader);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public GXRegisterCenter registerExtensionBizMapRelation(GXRegisterCenterApi.GXIExtensionBizMap extensionBizMap) {
        Intrinsics.checkNotNullParameter(extensionBizMap, "extensionBizMap");
        this.extensionBizMap = extensionBizMap;
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public GXRegisterCenter registerExtensionColor(GXRegisterCenterApi.GXIExtensionColor extensionColor) {
        Intrinsics.checkNotNullParameter(extensionColor, "extensionColor");
        this.extensionColor = extensionColor;
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public GXRegisterCenter registerExtensionDataBinding(GXRegisterCenterApi.GXIExtensionDataBinding databindingExtensionDataBinding) {
        Intrinsics.checkNotNullParameter(databindingExtensionDataBinding, "databindingExtensionDataBinding");
        this.extensionDataBinding = databindingExtensionDataBinding;
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public GXRegisterCenter registerExtensionException(GXRegisterCenterApi.GXIExtensionException extensionException) {
        Intrinsics.checkNotNullParameter(extensionException, "extensionException");
        this.extensionException = extensionException;
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public GXRegisterCenter registerExtensionExpression(GXRegisterCenterApi.GXIExtensionExpression extensionExpression) {
        Intrinsics.checkNotNullParameter(extensionExpression, "extensionExpression");
        this.extensionExpression = extensionExpression;
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public GXRegisterCenter registerExtensionFontFamily(final GXRegisterCenterApi.GXIExtensionFontFamily extensionFontFamily) {
        Intrinsics.checkNotNullParameter(extensionFontFamily, "extensionFontFamily");
        this.extensionStaticProperty = new GXRegisterCenterApi.GXIExtensionStaticProperty() { // from class: com.alibaba.gaiax.GXRegisterCenter.registerExtensionFontFamily.1
            @Override // com.alibaba.gaiax.api.GXRegisterCenterApi.GXIExtensionStaticProperty
            public Object convert(GXRegisterCenterApi.GXIExtensionStaticProperty.GXParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (Intrinsics.areEqual(params.getPropertyName(), "font-family")) {
                    GXRegisterCenterApi.GXIExtensionFontFamily gXIExtensionFontFamily = extensionFontFamily;
                    Object value = params.getValue();
                    if (value != null) {
                        return gXIExtensionFontFamily.fontFamily((String) value);
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                return null;
            }
        };
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public GXRegisterCenter registerExtensionSize(GXRegisterCenterApi.GXIExtensionSize extensionSize) {
        Intrinsics.checkNotNullParameter(extensionSize, "extensionSize");
        this.extensionSize = extensionSize;
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public GXRegisterCenter registerExtensionStaticProperty(GXRegisterCenterApi.GXIExtensionStaticProperty extensionStaticProperty) {
        Intrinsics.checkNotNullParameter(extensionStaticProperty, "extensionStaticProperty");
        this.extensionStaticProperty = extensionStaticProperty;
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public GXRegisterCenter registerExtensionViewClass(GXRegisterCenterApi.GXIExtensionViewClass viewClassConvertor) {
        Intrinsics.checkNotNullParameter(viewClassConvertor, "viewClassConvertor");
        this.extensionViewClass = viewClassConvertor;
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public GXRegisterCenter registerGXMonitor(GXRegisterCenterApi.GXMonitor monitor) {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.monitor = monitor;
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public GXRegisterCenter registerImageLoader(GXRegisterCenterApi.GXImageLoader imageLoader) {
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        this.imageLoader = imageLoader;
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public /* bridge */ /* synthetic */ IGXRegisterCenter registerExtensionTemplateSource(GXRegisterCenterApi.GXIExtensionTemplateSource gXIExtensionTemplateSource, int i) {
        registerExtensionTemplateSource(gXIExtensionTemplateSource, i);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public /* bridge */ /* synthetic */ IGXRegisterCenter registerExtensionViewSupport(String str, Class cls) {
        registerExtensionViewSupport(str, (Class<?>) cls);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public /* bridge */ /* synthetic */ IGXRegisterCenter registerExtensionViewSupport(String str, Function1 function1) {
        registerExtensionViewSupport(str, (Function1<? super Context, ? extends View>) function1);
        return this;
    }

    public final GXRegisterCenter registerExtensionTemplateInfoSource(GXIExtensionTemplateInfoSource source, int i) {
        Intrinsics.checkNotNullParameter(source, "source");
        GXTemplateEngine.Companion.getInstance().getData$GaiaX().getTemplateInfoSource().registerByPriority(source, i);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public GXRegisterCenter registerExtensionTemplateSource(GXRegisterCenterApi.GXIExtensionTemplateSource source, int i) {
        Intrinsics.checkNotNullParameter(source, "source");
        GXTemplateEngine.Companion.getInstance().getData$GaiaX().getTemplateSource().registerByPriority(source, i);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public GXRegisterCenter registerExtensionViewSupport(String viewType, Class<?> clazz) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        GXViewFactory.INSTANCE.getViewSupport$GaiaX().put(viewType, clazz);
        return this;
    }

    @Override // com.alibaba.gaiax.api.IGXRegisterCenter
    public GXRegisterCenter registerExtensionViewSupport(String viewType, Function1<? super Context, ? extends View> viewCreator) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(viewCreator, "viewCreator");
        GXViewFactory.INSTANCE.getViewCreatorSupport$GaiaX().put(viewType, viewCreator);
        return this;
    }
}
