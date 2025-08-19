package com.alibaba.gaiax.render.node;

import X.C14PH;
import X.C14PI;
import X.C14PJ;
import X.C2283341EIv;
import X.C2296551Eo6;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import app.visly.stretch.AlignContent;
import app.visly.stretch.AlignItems;
import app.visly.stretch.AlignSelf;
import app.visly.stretch.Direction;
import app.visly.stretch.Display;
import app.visly.stretch.FlexDirection;
import app.visly.stretch.FlexWrap;
import app.visly.stretch.JustifyContent;
import app.visly.stretch.Node;
import app.visly.stretch.Overflow;
import app.visly.stretch.PositionType;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.api.GXIDataListener;
import com.alibaba.gaiax.api.GXIEventListener;
import com.alibaba.gaiax.api.GXITrackListener;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.model.GXScroll;
import com.alibaba.gaiax.model.GXTemplateData;
import com.alibaba.gaiax.model.GXTextData;
import com.alibaba.gaiax.model.GXTrack;
import com.alibaba.gaiax.render.node.text.GXDirtyText;
import com.alibaba.gaiax.render.node.text.GXFitContentUtils;
import com.alibaba.gaiax.render.node.text.GXHighLightUtil;
import com.alibaba.gaiax.render.view.GXIViewBindData;
import com.alibaba.gaiax.render.view.GXViewExtKt;
import com.alibaba.gaiax.render.view.basic.GXIImageView;
import com.alibaba.gaiax.render.view.basic.GXProgressView;
import com.alibaba.gaiax.render.view.basic.GXText;
import com.alibaba.gaiax.render.view.basic.GXView;
import com.alibaba.gaiax.render.view.container.GXContainer;
import com.alibaba.gaiax.render.view.container.GXContainerViewAdapter;
import com.alibaba.gaiax.render.view.container.slider.GXSliderView;
import com.alibaba.gaiax.render.view.container.slider.GXSliderViewAdapter;
import com.alibaba.gaiax.template.GXCss;
import com.alibaba.gaiax.template.GXDataBinding;
import com.alibaba.gaiax.template.GXEventBinding;
import com.alibaba.gaiax.template.GXFlexBox;
import com.alibaba.gaiax.template.GXGridConfig;
import com.alibaba.gaiax.template.GXLayer;
import com.alibaba.gaiax.template.GXScrollConfig;
import com.alibaba.gaiax.template.GXStyle;
import com.alibaba.gaiax.template.GXTrackBinding;
import com.alibaba.gaiax.template.animation.GXAnimationBinding;
import com.alibaba.gaiax.template.utils.GXTemplateUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXNodeTreeUpdate {
    public final GXTemplateContext gxTemplateContext;

    public final GXTemplateContext getGxTemplateContext() {
        return this.gxTemplateContext;
    }

    public final void buildViewStyleAndData() throws JSONException, Resources.NotFoundException {
        JSONObject data;
        GXNode rootNode = this.gxTemplateContext.getRootNode();
        if (rootNode != null) {
            GXTemplateData templateData = this.gxTemplateContext.getTemplateData();
            if (templateData != null && (data = templateData.getData()) != null) {
                Style.INSTANCE.updateNodeTreeStyleAndData$GaiaX(this.gxTemplateContext, rootNode, data);
                return;
            }
            throw new IllegalArgumentException("Data is null");
        }
        throw new IllegalArgumentException("RootNode is null(buildViewStyle)");
    }

    public final void buildLayoutAndStyle() {
        JSONObject data;
        GXNode rootNode = this.gxTemplateContext.getRootNode();
        if (rootNode != null) {
            GXTemplateData templateData = this.gxTemplateContext.getTemplateData();
            if (templateData != null && (data = templateData.getData()) != null) {
                C2296551Eo6<Float> c2296551Eo6 = new C2296551Eo6<>(this.gxTemplateContext.getSize().getWidth(), this.gxTemplateContext.getSize().getHeight());
                Layout.INSTANCE.updateNodeTreeLayout$GaiaX(this.gxTemplateContext, rootNode, data, c2296551Eo6);
                Layout.INSTANCE.updateNodeTreeLayoutByDirtyText$GaiaX(this.gxTemplateContext, rootNode, c2296551Eo6);
                Style.INSTANCE.updateNodeTreeStyleAndData$GaiaX(this.gxTemplateContext, rootNode, data);
                return;
            }
            throw new IllegalArgumentException("Data is null");
        }
        throw new IllegalArgumentException("RootNode is null(buildLayoutAndStyle)");
    }

    public final void buildNodeLayout() {
        JSONObject data;
        GXNode rootNode = this.gxTemplateContext.getRootNode();
        if (rootNode != null) {
            GXTemplateData templateData = this.gxTemplateContext.getTemplateData();
            if (templateData != null && (data = templateData.getData()) != null) {
                C2296551Eo6<Float> c2296551Eo6 = new C2296551Eo6<>(this.gxTemplateContext.getSize().getWidth(), this.gxTemplateContext.getSize().getHeight());
                Layout.INSTANCE.updateNodeTreeLayout$GaiaX(this.gxTemplateContext, rootNode, data, c2296551Eo6);
                Layout.INSTANCE.updateNodeTreeLayoutByDirtyText$GaiaX(this.gxTemplateContext, rootNode, c2296551Eo6);
                return;
            }
            throw new IllegalArgumentException("Data is null");
        }
        throw new IllegalArgumentException("RootNode is null(buildNodeLayout)");
    }

    public GXNodeTreeUpdate(GXTemplateContext gxTemplateContext) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        this.gxTemplateContext = gxTemplateContext;
    }

    public static final class Layout {
        public static final Layout INSTANCE = new Layout();

        private final boolean isSelfAndParentNodeTreeFlex(GXNode gXNode) {
            if (gXNode == null) {
                return true;
            }
            if (gXNode.getStretchNode().getNode().getStyle().getDisplay() == Display.Flex && isSelfAndParentNodeTreeFlex(gXNode.getParentNode())) {
                return true;
            }
            return false;
        }

        private final Boolean updateLayoutByFlexBox(GXTemplateContext gXTemplateContext, GXNode gXNode) {
            GXFlexBox flexBox;
            GXCss finalCss;
            GXStyle style;
            C2283341EIv<C14PH> position;
            GXCss finalCss2 = gXNode.getTemplateNode().getFinalCss();
            Boolean bool = null;
            if (finalCss2 == null || (flexBox = finalCss2.getFlexBox()) == null || (finalCss = gXNode.getTemplateNode().getFinalCss()) == null || (style = finalCss.getStyle()) == null) {
                return null;
            }
            app.visly.stretch.Style style2 = gXNode.getStretchNode().getNode().getStyle();
            Display display = flexBox.getDisplay();
            if (display != null) {
                style2.setDisplay(display);
                bool = Boolean.TRUE;
            }
            Float aspectRatio = flexBox.getAspectRatio();
            if (aspectRatio != null) {
                style2.setAspectRatio(Float.valueOf(aspectRatio.floatValue()));
                bool = Boolean.TRUE;
            }
            Direction direction = flexBox.getDirection();
            if (direction != null) {
                style2.setDirection(direction);
                bool = Boolean.TRUE;
            }
            FlexDirection flexDirection = flexBox.getFlexDirection();
            if (flexDirection != null) {
                style2.setFlexDirection(flexDirection);
                bool = Boolean.TRUE;
            }
            FlexWrap flexWrap = flexBox.getFlexWrap();
            if (flexWrap != null) {
                style2.setFlexWrap(flexWrap);
                bool = Boolean.TRUE;
            }
            Overflow overflow = flexBox.getOverflow();
            if (overflow != null) {
                style2.setOverflow(overflow);
                bool = Boolean.TRUE;
            }
            AlignItems alignItems = flexBox.getAlignItems();
            if (alignItems != null) {
                style2.setAlignItems(alignItems);
                bool = Boolean.TRUE;
            }
            AlignSelf alignSelf = flexBox.getAlignSelf();
            if (alignSelf != null) {
                style2.setAlignSelf(alignSelf);
                bool = Boolean.TRUE;
            }
            AlignContent alignContent = flexBox.getAlignContent();
            if (alignContent != null) {
                style2.setAlignContent(alignContent);
                bool = Boolean.TRUE;
            }
            JustifyContent justifyContent = flexBox.getJustifyContent();
            if (justifyContent != null) {
                style2.setJustifyContent(justifyContent);
                bool = Boolean.TRUE;
            }
            PositionType positionType = flexBox.getPositionType();
            if (positionType != null) {
                style2.setPositionType(positionType);
                bool = Boolean.TRUE;
            }
            if (style2.getPositionType() == PositionType.Absolute && (position = flexBox.getPosition()) != null) {
                GXTemplateUtils.INSTANCE.updateDimension(position, style2.getPosition());
                bool = Boolean.TRUE;
            }
            C2283341EIv<C14PH> margin = flexBox.getMargin();
            if (margin != null) {
                GXTemplateUtils.INSTANCE.updateDimension(margin, style2.getMargin());
                bool = Boolean.TRUE;
            }
            C2283341EIv<C14PH> padding = flexBox.getPadding();
            if (padding != null) {
                GXTemplateUtils.INSTANCE.updateDimension(padding, style2.getPadding());
                bool = Boolean.TRUE;
            }
            C2283341EIv<C14PH> border = flexBox.getBorder();
            if (border != null) {
                GXTemplateUtils.INSTANCE.updateDimension(border, style2.getBorder());
                bool = Boolean.TRUE;
            }
            Float flexGrow = flexBox.getFlexGrow();
            if (flexGrow != null) {
                style2.setFlexGrow(flexGrow.floatValue());
                gXTemplateContext.setFlexGrowLayout(true);
                bool = Boolean.TRUE;
            }
            Float flexShrink = flexBox.getFlexShrink();
            if (flexShrink != null) {
                style2.setFlexShrink(flexShrink.floatValue());
                bool = Boolean.TRUE;
            }
            C2296551Eo6<C14PH> size = flexBox.getSize();
            if (size != null) {
                GXTemplateUtils.INSTANCE.updateSize(size, style2.getSize());
                GXRegisterCenter.GXIExtensionDynamicProperty extensionDynamicProperty$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionDynamicProperty$GaiaX();
                if (extensionDynamicProperty$GaiaX != null) {
                    GXRegisterCenter.GXIExtensionDynamicProperty.GXParams gXParams = new GXRegisterCenter.GXIExtensionDynamicProperty.GXParams("size", style2.getSize());
                    gXParams.setCssStyle(style);
                    extensionDynamicProperty$GaiaX.convert(gXParams);
                }
                bool = Boolean.TRUE;
            }
            C2296551Eo6<C14PH> minSize = flexBox.getMinSize();
            if (minSize != null) {
                GXTemplateUtils.INSTANCE.updateSize(minSize, style2.getMinSize());
                GXRegisterCenter.GXIExtensionDynamicProperty extensionDynamicProperty$GaiaX2 = GXRegisterCenter.Companion.getInstance().getExtensionDynamicProperty$GaiaX();
                if (extensionDynamicProperty$GaiaX2 != null) {
                    GXRegisterCenter.GXIExtensionDynamicProperty.GXParams gXParams2 = new GXRegisterCenter.GXIExtensionDynamicProperty.GXParams("min-size", style2.getMinSize());
                    gXParams2.setCssStyle(style);
                    extensionDynamicProperty$GaiaX2.convert(gXParams2);
                }
                bool = Boolean.TRUE;
            }
            C2296551Eo6<C14PH> maxSize = flexBox.getMaxSize();
            if (maxSize != null) {
                GXTemplateUtils.INSTANCE.updateSize(maxSize, style2.getMaxSize());
                GXRegisterCenter.GXIExtensionDynamicProperty extensionDynamicProperty$GaiaX3 = GXRegisterCenter.Companion.getInstance().getExtensionDynamicProperty$GaiaX();
                if (extensionDynamicProperty$GaiaX3 != null) {
                    GXRegisterCenter.GXIExtensionDynamicProperty.GXParams gXParams3 = new GXRegisterCenter.GXIExtensionDynamicProperty.GXParams("max-size", style2.getMaxSize());
                    gXParams3.setCssStyle(style);
                    extensionDynamicProperty$GaiaX3.convert(gXParams3);
                }
                return Boolean.TRUE;
            }
            return bool;
        }

        private final void updateContainerNodeLayout(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) {
            gXNode.getStretchNode().initFinal();
            gXNode.getTemplateNode().initFinal(gXTemplateContext, null, jSONObject);
            updateNodeLayout(gXTemplateContext, gXNode, jSONObject);
        }

        private final void updateNestNodeLayout(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) {
            if (gXNode.getTemplateNode().isContainerType()) {
                updateNestContainerNodeLayout(gXTemplateContext, gXNode, jSONObject);
            } else {
                updateNestNormalNodeLayout(gXTemplateContext, gXNode, jSONObject);
            }
        }

        private final void updateNodeLayout(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) {
            if (gXNode.isContainerType()) {
                boolean zUpdateContainerLayout = updateContainerLayout(gXTemplateContext, gXNode, jSONObject);
                if (zUpdateContainerLayout) {
                    gXTemplateContext.setDirty(zUpdateContainerLayout);
                    return;
                }
                return;
            }
            boolean zUpdateNormalLayout = updateNormalLayout(gXTemplateContext, gXNode, jSONObject);
            if (!zUpdateNormalLayout) {
                return;
            }
            gXTemplateContext.setDirty(zUpdateNormalLayout);
        }

        private final void updateNodeTreeLayout(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) {
            gXNode.getTemplateNode().reset();
            gXNode.getStretchNode().reset(gXTemplateContext, gXNode.getTemplateNode());
            if (gXNode.isNestRoot()) {
                updateNestNodeLayout(gXTemplateContext, gXNode, jSONObject);
            } else if (gXNode.isContainerType()) {
                updateContainerNodeLayout(gXTemplateContext, gXNode, jSONObject);
            } else {
                updateNormalNodeLayout(gXTemplateContext, gXNode, jSONObject);
            }
        }

        private final boolean updateNormalLayout(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) {
            boolean zBooleanValue;
            Boolean boolUpdateLayoutByFlexBox = updateLayoutByFlexBox(gXTemplateContext, gXNode);
            if (boolUpdateLayoutByFlexBox != null) {
                zBooleanValue = boolUpdateLayoutByFlexBox.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Boolean boolUpdateLayoutByCssStyle = updateLayoutByCssStyle(gXTemplateContext, gXNode, jSONObject);
            if (boolUpdateLayoutByCssStyle != null) {
                zBooleanValue = boolUpdateLayoutByCssStyle.booleanValue();
            }
            Node node = gXNode.getStretchNode().getNode();
            app.visly.stretch.Style style = node.getStyle();
            if (!zBooleanValue) {
                return false;
            }
            style.free();
            style.init();
            node.setStyle(style);
            node.markDirty();
            return true;
        }

        private final void updateNormalNodeLayout(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) {
            gXNode.getStretchNode().initFinal();
            gXNode.getTemplateNode().initFinal(gXTemplateContext, null, jSONObject);
            updateNodeLayout(gXTemplateContext, gXNode, jSONObject);
            List<GXNode> children = gXNode.getChildren();
            if (children != null) {
                Iterator<T> it = children.iterator();
                while (it.hasNext()) {
                    INSTANCE.updateNodeTreeLayout(gXTemplateContext, (GXNode) it.next(), jSONObject);
                }
            }
        }

        private final Boolean updateLayoutByCssStyle(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) {
            GXStyle style;
            GXCss finalCss = gXNode.getTemplateNode().getFinalCss();
            if (finalCss == null || (style = finalCss.getStyle()) == null || !Intrinsics.areEqual(style.getFitContent(), Boolean.TRUE) || !isSelfAndParentNodeTreeFlex(gXNode)) {
                return null;
            }
            if (gXTemplateContext.isFlexGrowLayout()) {
                if (gXTemplateContext.getDirtyTexts() == null) {
                    gXTemplateContext.setDirtyTexts(new LinkedHashSet());
                }
                Set<GXDirtyText> dirtyTexts = gXTemplateContext.getDirtyTexts();
                if (dirtyTexts != null) {
                    dirtyTexts.add(new GXDirtyText(gXTemplateContext, gXNode, jSONObject));
                }
                return null;
            }
            return updateLayoutByFitContent(gXTemplateContext, gXNode, gXNode.getTemplateNode(), gXNode.getStretchNode(), style, jSONObject, gXNode.getStretchNode().getNode().getStyle());
        }

        private final void updateNestNormalNodeLayout(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) {
            Object dataValue;
            GXTemplateNode visualTemplateNode = gXNode.getTemplateNode().getVisualTemplateNode();
            Object obj = null;
            if (visualTemplateNode != null) {
                dataValue = visualTemplateNode.getDataValue(jSONObject);
            } else {
                dataValue = null;
            }
            if (dataValue instanceof JSONObject) {
                obj = dataValue;
            }
            JSONObject jSONObject2 = (JSONObject) obj;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            gXNode.getStretchNode().initFinal();
            gXNode.getTemplateNode().initFinal(gXTemplateContext, jSONObject, jSONObject2);
            updateNodeLayout(gXTemplateContext, gXNode, jSONObject2);
            List<GXNode> children = gXNode.getChildren();
            if (children != null) {
                Iterator<T> it = children.iterator();
                while (it.hasNext()) {
                    INSTANCE.updateNodeTreeLayout(gXTemplateContext, (GXNode) it.next(), jSONObject2);
                }
            }
        }

        private final boolean updateTextLayoutByFitContentByDirtyText(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) {
            GXStyle style;
            GXTemplateNode templateNode = gXNode.getTemplateNode();
            GXStretchNode stretchNode = gXNode.getStretchNode();
            app.visly.stretch.Style style2 = stretchNode.getNode().getStyle();
            GXCss finalCss = gXNode.getTemplateNode().getFinalCss();
            if (finalCss == null || (style = finalCss.getStyle()) == null || !Intrinsics.areEqual(updateLayoutByFitContent(gXTemplateContext, gXNode, templateNode, stretchNode, style, jSONObject, style2), Boolean.TRUE)) {
                return false;
            }
            style2.free();
            style2.init();
            stretchNode.getNode().setStyle(style2);
            stretchNode.getNode().markDirty();
            return true;
        }

        public final void updateNodeTreeLayoutByDirtyText$GaiaX(GXTemplateContext gxTemplateContext, GXNode rootNode, C2296551Eo6<Float> size) {
            Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            Intrinsics.checkNotNullParameter(size, "size");
            if (gxTemplateContext.getDirtyTexts() != null && (!r0.isEmpty())) {
                Set<GXDirtyText> dirtyTexts = gxTemplateContext.getDirtyTexts();
                boolean z = false;
                if (dirtyTexts != null) {
                    for (GXDirtyText gXDirtyText : dirtyTexts) {
                        if (INSTANCE.updateTextLayoutByFitContentByDirtyText(gXDirtyText.getGxTemplateContext(), gXDirtyText.getGxNode(), gXDirtyText.getTemplateData())) {
                            z = true;
                        }
                    }
                }
                Set<GXDirtyText> dirtyTexts2 = gxTemplateContext.getDirtyTexts();
                if (dirtyTexts2 != null) {
                    dirtyTexts2.clear();
                }
                if (z) {
                    GXNodeUtils.INSTANCE.computeNodeTreeByBindData(rootNode, size);
                }
            }
        }

        private final void updateNestContainerNodeLayout(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) {
            Object dataValue;
            GXDataBinding dataBinding;
            GXTemplateNode visualTemplateNode = gXNode.getTemplateNode().getVisualTemplateNode();
            Object obj = null;
            if (visualTemplateNode != null) {
                dataValue = visualTemplateNode.getDataValue(jSONObject);
            } else {
                dataValue = null;
            }
            if (dataValue instanceof JSONArray) {
                GXRegisterCenter.GXIExtensionCompatibility extensionCompatibility$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionCompatibility$GaiaX();
                if (extensionCompatibility$GaiaX != null && extensionCompatibility$GaiaX.isCompatibilityContainerDataPassSequence()) {
                    GXTemplateNode visualTemplateNode2 = gXNode.getTemplateNode().getVisualTemplateNode();
                    if (visualTemplateNode2 != null) {
                        dataBinding = visualTemplateNode2.getDataBinding();
                    } else {
                        dataBinding = null;
                    }
                    GXTemplateNode visualTemplateNode3 = gXNode.getTemplateNode().getVisualTemplateNode();
                    if (visualTemplateNode3 != null) {
                        visualTemplateNode3.setDataBinding(gXNode.getTemplateNode().getDataBinding());
                    }
                    gXNode.getTemplateNode().setDataBinding(dataBinding);
                    GXTemplateNode visualTemplateNode4 = gXNode.getTemplateNode().getVisualTemplateNode();
                    if (visualTemplateNode4 != null) {
                        visualTemplateNode4.resetData();
                    }
                    gXNode.getTemplateNode().resetData();
                    GXTemplateNode visualTemplateNode5 = gXNode.getTemplateNode().getVisualTemplateNode();
                    if (visualTemplateNode5 != null) {
                        dataValue = visualTemplateNode5.getDataValue(jSONObject);
                    } else {
                        dataValue = null;
                    }
                } else {
                    throw new IllegalArgumentException("update nest container need a JSONObject, but the result is a JSONArray");
                }
            }
            if (dataValue instanceof JSONObject) {
                obj = dataValue;
            }
            JSONObject jSONObject2 = (JSONObject) obj;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            gXNode.getStretchNode().initFinal();
            gXNode.getTemplateNode().initFinal(gXTemplateContext, jSONObject, jSONObject2);
            updateNodeLayout(gXTemplateContext, gXNode, jSONObject2);
        }

        /* JADX WARN: Type inference failed for: r1v13, types: [T] */
        /* JADX WARN: Type inference failed for: r1v5, types: [T] */
        private final boolean updateContainerLayout(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) {
            boolean zBooleanValue;
            C2296551Eo6<C14PH> c2296551Eo6ComputeContainerSizeByItemTemplate;
            ?? r1;
            boolean zBooleanValue2;
            boolean zBooleanValue3;
            C2296551Eo6<C14PH> c2296551Eo6ComputeContainerSizeByItemTemplate2;
            ?? r12;
            Object dataValue = gXNode.getTemplateNode().getDataValue(jSONObject);
            C14PH c14ph = null;
            if (!(dataValue instanceof JSONArray)) {
                dataValue = null;
            }
            JSONArray jSONArray = (JSONArray) dataValue;
            if (jSONArray == null) {
                jSONArray = new JSONArray();
            }
            app.visly.stretch.Style style = gXNode.getStretchNode().getNode().getStyle();
            GXCss finalCss = gXNode.getTemplateNode().getFinalCss();
            if (finalCss != null) {
                GXFlexBox flexBox = finalCss.getFlexBox();
                GXStyle style2 = finalCss.getStyle();
                if (flexBox != null) {
                    if (style2 != null) {
                        C2296551Eo6<C14PH> size = flexBox.getSize();
                        if (size != null) {
                            c14ph = size.LIZIZ;
                        }
                        Float flexGrow = flexBox.getFlexGrow();
                        if (gXNode.isScrollType()) {
                            GXScrollConfig finalScrollConfig = gXNode.getTemplateNode().getFinalScrollConfig();
                            if (finalScrollConfig != null) {
                                if (finalScrollConfig.isHorizontal() && flexGrow == null && (c14ph == null || Intrinsics.areEqual(c14ph, C14PI.LIZ) || Intrinsics.areEqual(c14ph, C14PJ.LIZ))) {
                                    zBooleanValue3 = true;
                                } else {
                                    zBooleanValue3 = false;
                                }
                                GXRegisterCenter.GXIExtensionDynamicProperty extensionDynamicProperty$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionDynamicProperty$GaiaX();
                                if (extensionDynamicProperty$GaiaX != null) {
                                    GXRegisterCenter.GXIExtensionDynamicProperty.GXParams gXParams = new GXRegisterCenter.GXIExtensionDynamicProperty.GXParams("scroll-compute-container-height", Boolean.valueOf(zBooleanValue3));
                                    gXParams.setFlexBox(flexBox);
                                    Object objConvert = extensionDynamicProperty$GaiaX.convert(gXParams);
                                    if (objConvert != null) {
                                        zBooleanValue3 = ((Boolean) objConvert).booleanValue();
                                    }
                                }
                                if (zBooleanValue3 && (c2296551Eo6ComputeContainerSizeByItemTemplate2 = GXNodeUtils.INSTANCE.computeContainerSizeByItemTemplate(gXTemplateContext, gXNode, jSONArray)) != null && (r12 = c2296551Eo6ComputeContainerSizeByItemTemplate2.LIZIZ) != 0) {
                                    C2296551Eo6<C14PH> size2 = flexBox.getSize();
                                    if (size2 != null) {
                                        size2.LIZIZ = r12;
                                    }
                                    zBooleanValue2 = true;
                                }
                                zBooleanValue2 = false;
                            } else {
                                throw new IllegalArgumentException("Want to updateContainerLayout, but finalScrollConfig is null");
                            }
                        } else {
                            if (gXNode.isGridType()) {
                                GXGridConfig finalGridConfig = gXNode.getTemplateNode().getFinalGridConfig();
                                if (finalGridConfig != null) {
                                    if (finalGridConfig.isVertical() && flexGrow == null && (c14ph == null || Intrinsics.areEqual(c14ph, C14PI.LIZ) || Intrinsics.areEqual(c14ph, C14PJ.LIZ))) {
                                        zBooleanValue = true;
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    GXRegisterCenter.GXIExtensionDynamicProperty extensionDynamicProperty$GaiaX2 = GXRegisterCenter.Companion.getInstance().getExtensionDynamicProperty$GaiaX();
                                    if (extensionDynamicProperty$GaiaX2 != null) {
                                        GXRegisterCenter.GXIExtensionDynamicProperty.GXParams gXParams2 = new GXRegisterCenter.GXIExtensionDynamicProperty.GXParams("grid-compute-container-height", Boolean.valueOf(zBooleanValue));
                                        gXParams2.setGridConfig(finalGridConfig);
                                        gXParams2.setFlexBox(flexBox);
                                        Object objConvert2 = extensionDynamicProperty$GaiaX2.convert(gXParams2);
                                        if (objConvert2 != null) {
                                            zBooleanValue = ((Boolean) objConvert2).booleanValue();
                                        }
                                    }
                                    if (zBooleanValue && (c2296551Eo6ComputeContainerSizeByItemTemplate = GXNodeUtils.INSTANCE.computeContainerSizeByItemTemplate(gXTemplateContext, gXNode, jSONArray)) != null && (r1 = c2296551Eo6ComputeContainerSizeByItemTemplate.LIZIZ) != 0) {
                                        C2296551Eo6<C14PH> size3 = flexBox.getSize();
                                        if (size3 != null) {
                                            size3.LIZIZ = r1;
                                        }
                                        zBooleanValue2 = true;
                                    }
                                } else {
                                    throw new IllegalArgumentException("Want to updateContainerLayout, but finalGridConfig is null");
                                }
                            }
                            zBooleanValue2 = false;
                        }
                        Boolean boolUpdateLayoutByFlexBox = updateLayoutByFlexBox(gXTemplateContext, gXNode);
                        if (boolUpdateLayoutByFlexBox != null) {
                            zBooleanValue2 = boolUpdateLayoutByFlexBox.booleanValue();
                        }
                        if (!zBooleanValue2) {
                            return false;
                        }
                        style.free();
                        style.init();
                        gXNode.getStretchNode().getNode().setStyle(style);
                        gXNode.getStretchNode().getNode().markDirty();
                        return true;
                    }
                    throw new IllegalArgumentException("final css style is null, please check!");
                }
            }
            throw new IllegalArgumentException("final flexbox is null, please check!");
        }

        public final void updateNodeTreeLayout$GaiaX(GXTemplateContext gxTemplateContext, GXNode rootNode, JSONObject templateData, C2296551Eo6<Float> size) {
            Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
            Intrinsics.checkNotNullParameter(rootNode, "rootNode");
            Intrinsics.checkNotNullParameter(templateData, "templateData");
            Intrinsics.checkNotNullParameter(size, "size");
            updateNodeTreeLayout(gxTemplateContext, rootNode, templateData);
            if (gxTemplateContext.isDirty()) {
                GXNodeUtils.INSTANCE.computeNodeTreeByBindData(rootNode, size);
            }
        }

        private final Boolean updateLayoutByFitContent(GXTemplateContext gXTemplateContext, GXNode gXNode, GXTemplateNode gXTemplateNode, GXStretchNode gXStretchNode, GXStyle gXStyle, JSONObject jSONObject, app.visly.stretch.Style style) {
            C2296551Eo6<C14PH> c2296551Eo6FitContent;
            if ((!gXTemplateNode.isTextType() && !gXTemplateNode.isRichTextType()) || (c2296551Eo6FitContent = GXFitContentUtils.INSTANCE.fitContent(gXTemplateContext, gXNode, gXTemplateNode, gXStretchNode, jSONObject)) == null) {
                return null;
            }
            GXTemplateUtils.INSTANCE.updateSize(c2296551Eo6FitContent, style.getSize());
            GXRegisterCenter.GXIExtensionDynamicProperty extensionDynamicProperty$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionDynamicProperty$GaiaX();
            if (extensionDynamicProperty$GaiaX != null) {
                GXRegisterCenter.GXIExtensionDynamicProperty.GXParams gXParams = new GXRegisterCenter.GXIExtensionDynamicProperty.GXParams("size", style.getSize());
                gXParams.setCssStyle(gXStyle);
                extensionDynamicProperty$GaiaX.convert(gXParams);
            }
            if (style.getFlexGrow() != 0.0f) {
                style.setFlexGrow(0.0f);
            }
            return Boolean.TRUE;
        }
    }

    public static final class Style {
        public static final Style INSTANCE = new Style();

        /* JADX WARN: Multi-variable type inference failed */
        private final void nodeViewCss(GXTemplateContext gXTemplateContext, GXNode gXNode) {
            GXCss finalCss;
            View view = gXNode.getView();
            if (view != 0 && (finalCss = gXNode.getTemplateNode().getFinalCss()) != null) {
                bindBackdropFilter(gXTemplateContext, gXNode, finalCss, view);
                if ((view instanceof GXText) && (gXNode.isTextType() || gXNode.isRichTextType() || gXNode.isIconFontType())) {
                    ((GXText) view).setTextStyle(finalCss);
                } else if ((view instanceof GXIImageView) && gXNode.isImageType()) {
                    ((GXIImageView) view).setImageStyle(gXTemplateContext, finalCss);
                } else if (gXNode.isContainerType()) {
                    bindContainerViewCss(gXTemplateContext, finalCss, view, gXNode);
                }
                bindCommonViewCss(gXTemplateContext, view, finalCss, gXNode);
            }
        }

        private final void updateContainerNodeStyleAndData(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) throws JSONException, Resources.NotFoundException {
            updateNodeStyleAndData(gXTemplateContext, gXNode, jSONObject);
        }

        private final void bindIconFont(GXIViewBindData gXIViewBindData, GXTemplateNode gXTemplateNode, JSONObject jSONObject) {
            gXIViewBindData.onBindData(gXTemplateNode.getData(jSONObject));
        }

        private final void bindImage(GXIViewBindData gXIViewBindData, GXTemplateNode gXTemplateNode, JSONObject jSONObject) {
            gXIViewBindData.onBindData(gXTemplateNode.getData(jSONObject));
        }

        private final void bindView(GXIViewBindData gXIViewBindData, GXTemplateNode gXTemplateNode, JSONObject jSONObject) {
            gXIViewBindData.onBindData(gXTemplateNode.getData(jSONObject));
        }

        private final void nodeViewAnimation(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) {
            GXAnimationBinding animationBinding = gXNode.getTemplateNode().getAnimationBinding();
            if (animationBinding != null) {
                animationBinding.executeAnimation(gXTemplateContext, gXNode, jSONObject);
            }
        }

        private final void updateNodeStyleAndData(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) throws JSONException, Resources.NotFoundException {
            nodeViewCss(gXTemplateContext, gXNode);
            nodeViewData(gXTemplateContext, gXNode, jSONObject);
            nodeViewTrack(gXTemplateContext, gXNode, jSONObject);
            nodeViewEvent(gXTemplateContext, gXNode, jSONObject);
            nodeViewAnimation(gXTemplateContext, gXNode, jSONObject);
        }

        private final void bindProgress(GXIViewBindData gXIViewBindData, GXTemplateNode gXTemplateNode, JSONObject jSONObject) {
            if (!(gXIViewBindData instanceof GXProgressView)) {
                gXIViewBindData = null;
            }
            GXProgressView gXProgressView = (GXProgressView) gXIViewBindData;
            if (gXProgressView != null) {
                gXProgressView.setConfig(gXTemplateNode.getFinalProgressConfig());
                gXProgressView.onBindData(gXTemplateNode.getData(jSONObject));
            }
        }

        private final void updateNestNodeStyleAndData(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) throws JSONException, Resources.NotFoundException {
            if (gXNode.getTemplateNode().isContainerType()) {
                updateNestContainerNodeStyle(gXTemplateContext, gXNode, jSONObject);
            } else {
                updateNestNormalNodeStyle(gXTemplateContext, gXNode, jSONObject);
            }
        }

        private final void updateNormalNodeStyleAndData(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) throws JSONException, Resources.NotFoundException {
            updateNodeStyleAndData(gXTemplateContext, gXNode, jSONObject);
            List<GXNode> children = gXNode.getChildren();
            if (children != null) {
                Iterator<T> it = children.iterator();
                while (it.hasNext()) {
                    INSTANCE.updateNodeTreeStyleAndData$GaiaX(gXTemplateContext, (GXNode) it.next(), jSONObject);
                }
            }
        }

        private final void bindGridContainerCSS(GXTemplateContext gXTemplateContext, View view, GXNode gXNode) {
            GXGridConfig finalGridConfig = gXNode.getTemplateNode().getFinalGridConfig();
            if (finalGridConfig != null) {
                GXViewExtKt.setGridContainerDirection(view, gXTemplateContext, finalGridConfig, gXNode.getStretchNode().getLayoutByBind());
                GXViewExtKt.setGridContainerItemSpacingAndRowSpacing(view, finalGridConfig.getEdgeInsets(), finalGridConfig.getItemSpacing(), finalGridConfig.getRowSpacing());
            }
        }

        private final void updateNestContainerNodeStyle(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) throws JSONException, Resources.NotFoundException {
            Object dataValue;
            GXTemplateNode visualTemplateNode = gXNode.getTemplateNode().getVisualTemplateNode();
            Object obj = null;
            if (visualTemplateNode != null) {
                dataValue = visualTemplateNode.getDataValue(jSONObject);
            } else {
                dataValue = null;
            }
            if (dataValue instanceof JSONObject) {
                obj = dataValue;
            }
            JSONObject jSONObject2 = (JSONObject) obj;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            updateNodeStyleAndData(gXTemplateContext, gXNode, jSONObject2);
        }

        private final void updateNestNormalNodeStyle(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) throws JSONException, Resources.NotFoundException {
            Object dataValue;
            GXTemplateNode visualTemplateNode = gXNode.getTemplateNode().getVisualTemplateNode();
            Object obj = null;
            if (visualTemplateNode != null) {
                dataValue = visualTemplateNode.getDataValue(jSONObject);
            } else {
                dataValue = null;
            }
            if (dataValue instanceof JSONObject) {
                obj = dataValue;
            }
            JSONObject jSONObject2 = (JSONObject) obj;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            updateNodeStyleAndData(gXTemplateContext, gXNode, jSONObject2);
            List<GXNode> children = gXNode.getChildren();
            if (children != null) {
                Iterator<T> it = children.iterator();
                while (it.hasNext()) {
                    INSTANCE.updateNodeTreeStyleAndData$GaiaX(gXTemplateContext, (GXNode) it.next(), jSONObject2);
                }
            }
        }

        public final void updateNodeTreeStyleAndData$GaiaX(GXTemplateContext gxTemplateContext, GXNode gxNode, JSONObject templateData) throws JSONException, Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
            Intrinsics.checkNotNullParameter(gxNode, "gxNode");
            Intrinsics.checkNotNullParameter(templateData, "templateData");
            if (gxNode.isNestRoot()) {
                updateNestNodeStyleAndData(gxTemplateContext, gxNode, templateData);
            } else if (gxNode.isContainerType()) {
                updateContainerNodeStyleAndData(gxTemplateContext, gxNode, templateData);
            } else {
                updateNormalNodeStyleAndData(gxTemplateContext, gxNode, templateData);
            }
        }

        private final void bindScrollContainerCSS(GXTemplateContext gXTemplateContext, View view, GXNode gXNode) {
            GXScrollConfig finalScrollConfig = gXNode.getTemplateNode().getFinalScrollConfig();
            if (finalScrollConfig != null) {
                GXViewExtKt.setScrollContainerDirection(view, finalScrollConfig.getDirection(), gXNode.getStretchNode().getLayoutByBind());
                Rect edgeInsets = finalScrollConfig.getEdgeInsets();
                int itemSpacing = finalScrollConfig.getItemSpacing();
                if (finalScrollConfig.getDirection() == 0) {
                    if (edgeInsets.top == 0 && edgeInsets.bottom == 0) {
                        GXViewExtKt.setHorizontalScrollContainerLineSpacing(view, edgeInsets.left, edgeInsets.right, itemSpacing);
                        return;
                    }
                    if (itemSpacing != 0) {
                        GXViewExtKt.setHorizontalScrollContainerLineSpacing(view, itemSpacing);
                    }
                    GXViewExtKt.setScrollContainerPadding(view, edgeInsets);
                    return;
                }
                if (itemSpacing != 0) {
                    GXViewExtKt.setVerticalScrollContainerLineSpacing(view, itemSpacing);
                }
                GXViewExtKt.setScrollContainerPadding(view, edgeInsets);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final void nodeViewData(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) throws JSONException, Resources.NotFoundException {
            View view;
            if (gXNode.getTemplateNode().getDataBinding() == null || (view = gXNode.getView()) == 0 || !(view instanceof GXIViewBindData)) {
                return;
            }
            GXCss css = gXNode.getTemplateNode().getCss();
            GXLayer layer = gXNode.getTemplateNode().getLayer();
            if (gXNode.isCustomViewType()) {
                bindCustom(gXTemplateContext, (GXIViewBindData) view, gXNode.getTemplateNode(), jSONObject);
                return;
            }
            if (gXNode.isTextType()) {
                bindText(gXTemplateContext, (GXIViewBindData) view, css, layer, gXNode.getTemplateNode(), jSONObject);
                return;
            }
            if (gXNode.isRichTextType()) {
                bindRichText(gXTemplateContext, (GXIViewBindData) view, css, layer, gXNode.getTemplateNode(), jSONObject);
                return;
            }
            if (gXNode.isIconFontType()) {
                bindIconFont((GXIViewBindData) view, gXNode.getTemplateNode(), jSONObject);
                return;
            }
            if (gXNode.isImageType()) {
                bindImage((GXIViewBindData) view, gXNode.getTemplateNode(), jSONObject);
                return;
            }
            if (gXNode.isProgressType()) {
                bindProgress((GXIViewBindData) view, gXNode.getTemplateNode(), jSONObject);
                return;
            }
            if (!gXNode.isScrollType() && !gXNode.isGridType()) {
                if (gXNode.isSliderType()) {
                    bindSlider(gXTemplateContext, view, gXNode, gXNode.getTemplateNode(), jSONObject);
                    return;
                } else {
                    if (!gXNode.isViewType() && !gXNode.isGaiaTemplateType()) {
                        return;
                    }
                    bindView((GXIViewBindData) view, gXNode.getTemplateNode(), jSONObject);
                    return;
                }
            }
            bindScrollAndGrid(gXTemplateContext, view, gXNode, gXNode.getTemplateNode(), jSONObject);
        }

        private final void nodeViewEvent(final GXTemplateContext gXTemplateContext, GXNode gXNode, Object obj) {
            GXRegisterCenter.GXIExtensionNodeEvent extensionNodeEvent$GaiaX;
            GXTemplateData templateData;
            GXStyle style;
            if (!(obj instanceof JSONObject)) {
                return;
            }
            GXCss finalCss = gXNode.getTemplateNode().getFinalCss();
            if (finalCss != null && (style = finalCss.getStyle()) != null && style.isInvisible()) {
                return;
            }
            View view = gXNode.getView();
            if ((view instanceof RecyclerView) && (templateData = gXTemplateContext.getTemplateData()) != null && templateData.getEventListener() != null) {
                RecyclerView recyclerView = (RecyclerView) view;
                recyclerView.clearOnScrollListeners();
                recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.alibaba.gaiax.render.node.GXNodeTreeUpdate$Style$nodeViewEvent$1
                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                        GXIEventListener eventListener;
                        Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                        GXScroll gXScroll = new GXScroll();
                        gXScroll.setType("onScrollStateChanged");
                        gXScroll.setView(recyclerView2);
                        gXScroll.setState(i);
                        GXTemplateData templateData2 = gXTemplateContext.getTemplateData();
                        if (templateData2 != null && (eventListener = templateData2.getEventListener()) != null) {
                            eventListener.onScrollEvent(gXScroll);
                        }
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                        GXIEventListener eventListener;
                        Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                        GXScroll gXScroll = new GXScroll();
                        gXScroll.setType("onScrolled");
                        gXScroll.setView(recyclerView2);
                        gXScroll.setDx(i);
                        gXScroll.setDy(i2);
                        GXTemplateData templateData2 = gXTemplateContext.getTemplateData();
                        if (templateData2 != null && (eventListener = templateData2.getEventListener()) != null) {
                            eventListener.onScrollEvent(gXScroll);
                        }
                    }
                });
            }
            if (gXNode.getTemplateNode().getEventBinding() != null) {
                GXINodeEvent event = gXNode.getEvent();
                if (event == null && ((extensionNodeEvent$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionNodeEvent$GaiaX()) == null || (event = extensionNodeEvent$GaiaX.create()) == null)) {
                    event = new GXNodeEvent();
                }
                gXNode.setEvent(event);
                GXINodeEvent event2 = gXNode.getEvent();
                if (event2 instanceof GXINodeEvent) {
                    event2.addDataBindingEvent(gXTemplateContext, gXNode, (JSONObject) obj);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Not support the event ");
                sb.append(event2);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }

        private final void nodeViewTrack(GXTemplateContext gXTemplateContext, GXNode gXNode, JSONObject jSONObject) {
            GXITrackListener trackListener;
            GXStyle style;
            View view = gXNode.getView();
            if (view != null) {
                GXTemplateNode templateNode = gXNode.getTemplateNode();
                GXCss finalCss = templateNode.getFinalCss();
                if (finalCss != null && (style = finalCss.getStyle()) != null && style.isInvisible()) {
                    return;
                }
                GXTrackBinding trackBinding = templateNode.getTrackBinding();
                Object obj = null;
                if (trackBinding != null) {
                    Object objValue = trackBinding.getTrack().value(jSONObject);
                    if (objValue instanceof JSONObject) {
                        obj = objValue;
                    }
                    JSONObject jSONObject2 = (JSONObject) obj;
                    if (jSONObject2 != null) {
                        GXTrack gXTrack = new GXTrack();
                        gXTrack.setView(view);
                        gXTrack.setTrackParams(jSONObject2);
                        gXTrack.setNodeId(templateNode.getLayer().getId());
                        gXTrack.setTemplateItem(gXTemplateContext.getTemplateItem());
                        gXTrack.setIndex(-1);
                        if (gXTemplateContext.getManualTrackMap() == null) {
                            gXTemplateContext.setManualTrackMap(new LinkedHashMap());
                        }
                        Map<String, GXTrack> manualTrackMap = gXTemplateContext.getManualTrackMap();
                        if (manualTrackMap != null) {
                            manualTrackMap.put(templateNode.getNodeId(), gXTrack);
                            return;
                        }
                        return;
                    }
                    return;
                }
                GXEventBinding eventBinding = templateNode.getEventBinding();
                if (eventBinding == null) {
                    return;
                }
                Object objValue2 = eventBinding.getEvent().value(jSONObject);
                if (objValue2 instanceof JSONObject) {
                    obj = objValue2;
                }
                JSONObject jSONObject3 = (JSONObject) obj;
                if (jSONObject3 == null) {
                    return;
                }
                GXTrack gXTrack2 = new GXTrack();
                gXTrack2.setView(view);
                gXTrack2.setTrackParams(jSONObject3);
                gXTrack2.setNodeId(templateNode.getLayer().getId());
                gXTrack2.setTemplateItem(gXTemplateContext.getTemplateItem());
                gXTrack2.setIndex(-1);
                GXTemplateData templateData = gXTemplateContext.getTemplateData();
                if (templateData == null || (trackListener = templateData.getTrackListener()) == null) {
                    return;
                }
                trackListener.onTrackEvent(gXTrack2);
            }
        }

        private final void bindContainerViewCss(GXTemplateContext gXTemplateContext, GXCss gXCss, View view, GXNode gXNode) {
            if (gXNode.isContainerType()) {
                if (gXNode.isGridType()) {
                    bindGridContainerCSS(gXTemplateContext, view, gXNode);
                } else {
                    if (!gXNode.isScrollType()) {
                        return;
                    }
                    bindScrollContainerCSS(gXTemplateContext, view, gXNode);
                }
            }
        }

        private final void bindBackdropFilter(GXTemplateContext gXTemplateContext, GXNode gXNode, GXCss gXCss, View view) {
            if (gXNode.isViewType() && gXCss.getStyle().getBackdropFilter() != null) {
                if (view != null) {
                    ((GXView) view).setBackdropFilter(gXTemplateContext, gXCss.getStyle().getBackdropFilter());
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.alibaba.gaiax.render.view.basic.GXView");
            }
        }

        private final void bindCustom(GXTemplateContext gXTemplateContext, GXIViewBindData gXIViewBindData, GXTemplateNode gXTemplateNode, JSONObject jSONObject) throws JSONException {
            JSONObject data = gXTemplateNode.getData(jSONObject);
            if (data != null) {
                data.put("extend", gXTemplateNode.getExtend(jSONObject));
            } else {
                JSONObject extend = gXTemplateNode.getExtend(jSONObject);
                if (extend != null) {
                    data = new JSONObject().put("extend", extend);
                } else {
                    data = null;
                }
            }
            gXIViewBindData.onBindData(data);
        }

        private final void bindCommonViewCss(GXTemplateContext gXTemplateContext, View view, GXCss gXCss, GXNode gXNode) {
            GXViewExtKt.setDisplay(view, gXCss.getStyle().getDisplay());
            if (!gXNode.isCustomViewType()) {
                GXViewExtKt.setHidden(view, gXCss.getStyle().getDisplay(), gXCss.getStyle().getHidden());
                GXViewExtKt.setOpacity(view, gXCss.getStyle().getOpacity());
                GXViewExtKt.setOverflow(view, gXCss.getStyle().getOverflow());
                GXViewExtKt.setBackgroundColorAndBackgroundImageWithRadius(view, gXCss.getStyle());
                GXViewExtKt.setRoundCornerRadiusAndRoundCornerBorder(view, gXCss.getStyle());
            }
        }

        private final void bindScrollAndGrid(GXTemplateContext gXTemplateContext, View view, GXNode gXNode, GXTemplateNode gXTemplateNode, JSONObject jSONObject) throws JSONException {
            GXContainerViewAdapter gXContainerViewAdapter;
            Object dataValue = gXTemplateNode.getDataValue(jSONObject);
            if (!(dataValue instanceof JSONArray)) {
                dataValue = null;
            }
            JSONArray jSONArray = (JSONArray) dataValue;
            if (jSONArray == null) {
                GXRegisterCenter.GXIExtensionCompatibility extensionCompatibility$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionCompatibility$GaiaX();
                if (extensionCompatibility$GaiaX != null && extensionCompatibility$GaiaX.isPreventContainerDataSourceThrowException()) {
                    jSONArray = new JSONArray();
                } else {
                    throw new IllegalArgumentException("Scroll or Grid must be have a array data source");
                }
            }
            JSONObject extend = gXTemplateNode.getExtend(jSONObject);
            if (view != null) {
                GXContainer gXContainer = (GXContainer) view;
                gXTemplateContext.initContainers();
                CopyOnWriteArraySet<GXContainer> containers = gXTemplateContext.getContainers();
                if (containers != null) {
                    containers.add(gXContainer);
                }
                if (gXContainer.getAdapter() != null) {
                    RecyclerView.Adapter adapter = gXContainer.getAdapter();
                    if (adapter != null) {
                        gXContainerViewAdapter = (GXContainerViewAdapter) adapter;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.alibaba.gaiax.render.view.container.GXContainerViewAdapter");
                    }
                } else {
                    gXContainerViewAdapter = new GXContainerViewAdapter(gXTemplateContext, gXContainer);
                    gXContainer.setAdapter(gXContainerViewAdapter);
                }
                gXContainerViewAdapter.setGxNode(gXNode);
                GXRegisterCenter.GXIExtensionScroll extensionScroll$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionScroll$GaiaX();
                if (extensionScroll$GaiaX != null) {
                    extensionScroll$GaiaX.scrollIndex(gXTemplateContext, gXContainer, extend);
                }
                gXContainer.setItemAnimator(null);
                gXContainerViewAdapter.setContainerData(jSONArray);
                gXContainerViewAdapter.initFooter();
                if (gXContainerViewAdapter.hasFooter()) {
                    GXViewExtKt.setSpanSizeLookup(gXContainer);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.alibaba.gaiax.render.view.container.GXContainer");
        }

        private final void bindSlider(GXTemplateContext gXTemplateContext, View view, GXNode gXNode, GXTemplateNode gXTemplateNode, JSONObject jSONObject) throws Resources.NotFoundException {
            GXSliderViewAdapter gXSliderViewAdapter;
            PagerAdapter adapter;
            Object dataValue = gXTemplateNode.getDataValue(jSONObject);
            if (!(dataValue instanceof JSONArray)) {
                dataValue = null;
            }
            JSONArray jSONArray = (JSONArray) dataValue;
            if (jSONArray == null) {
                GXRegisterCenter.GXIExtensionCompatibility extensionCompatibility$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionCompatibility$GaiaX();
                if (extensionCompatibility$GaiaX != null && extensionCompatibility$GaiaX.isPreventContainerDataSourceThrowException()) {
                    jSONArray = new JSONArray();
                } else {
                    throw new IllegalArgumentException("Slider or Grid must be have a array data source");
                }
            }
            if (view != null) {
                GXSliderView gXSliderView = (GXSliderView) view;
                gXSliderView.setTemplateContext(gXTemplateContext);
                ViewPager viewPager = gXSliderView.getViewPager();
                if (viewPager != null && viewPager.getAdapter() != null) {
                    ViewPager viewPager2 = gXSliderView.getViewPager();
                    if (viewPager2 != null && (adapter = viewPager2.getAdapter()) != null) {
                        gXSliderViewAdapter = (GXSliderViewAdapter) adapter;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.alibaba.gaiax.render.view.container.slider.GXSliderViewAdapter");
                    }
                } else {
                    gXSliderViewAdapter = new GXSliderViewAdapter(gXTemplateContext, gXNode);
                    ViewPager viewPager3 = gXSliderView.getViewPager();
                    if (viewPager3 != null) {
                        viewPager3.setAdapter(gXSliderViewAdapter);
                    }
                }
                gXSliderViewAdapter.setConfig(gXNode.getTemplateNode().getFinalSliderConfig());
                gXSliderView.setConfig(gXNode.getTemplateNode().getFinalSliderConfig());
                gXSliderViewAdapter.setData(jSONArray);
                gXSliderView.setIndicatorCount(jSONArray.length());
                gXSliderView.onBindData(jSONObject);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.alibaba.gaiax.render.view.container.slider.GXSliderView");
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final void bindRichText(GXTemplateContext gXTemplateContext, GXIViewBindData gXIViewBindData, GXCss gXCss, GXLayer gXLayer, GXTemplateNode gXTemplateNode, JSONObject jSONObject) throws JSONException {
            Object objOpt;
            GXIDataListener dataListener;
            CharSequence charSequenceOnTextProcess;
            Object obj;
            JSONObject data = gXTemplateNode.getData(jSONObject);
            Object obj2 = null;
            if (data != null) {
                objOpt = data.opt("value");
            } else {
                objOpt = null;
            }
            if (objOpt instanceof String) {
                GXHighLightUtil gXHighLightUtil = GXHighLightUtil.INSTANCE;
                if (gXIViewBindData != 0) {
                    CharSequence highLightContent = gXHighLightUtil.getHighLightContent((View) gXIViewBindData, gXTemplateNode, jSONObject, (String) objOpt);
                    if (highLightContent != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("value", highLightContent);
                        jSONObject2.put("accessibilityDesc", data.get("accessibilityDesc"));
                        jSONObject2.put("accessibilityEnable", data.get("accessibilityEnable"));
                        gXIViewBindData.onBindData(jSONObject2);
                        return;
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                }
            }
            GXTemplateData templateData = gXTemplateContext.getTemplateData();
            if (templateData != null && templateData.getDataListener() != null) {
                GXTextData gXTextData = new GXTextData();
                if (!(objOpt instanceof CharSequence)) {
                    objOpt = null;
                }
                gXTextData.setText((CharSequence) objOpt);
                if (gXIViewBindData != 0) {
                    gXTextData.setView((View) gXIViewBindData);
                    gXTextData.setNodeId(gXLayer.getId());
                    gXTextData.setTemplateItem(gXTemplateContext.getTemplateItem());
                    gXTextData.setNodeData(data);
                    gXTextData.setIndex(Integer.valueOf(gXTemplateContext.getIndexPosition()));
                    gXTextData.setExtendData(gXTemplateNode.getExtend(jSONObject));
                    GXTemplateData templateData2 = gXTemplateContext.getTemplateData();
                    if (templateData2 != null && (dataListener = templateData2.getDataListener()) != null && (charSequenceOnTextProcess = dataListener.onTextProcess(gXTextData)) != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("value", charSequenceOnTextProcess);
                        if (data != null) {
                            obj = data.get("accessibilityDesc");
                        } else {
                            obj = null;
                        }
                        jSONObject3.put("accessibilityDesc", obj);
                        if (data != null) {
                            obj2 = data.get("accessibilityEnable");
                        }
                        jSONObject3.put("accessibilityEnable", obj2);
                        gXIViewBindData.onBindData(jSONObject3);
                        return;
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
            gXIViewBindData.onBindData(data);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final void bindText(GXTemplateContext gXTemplateContext, GXIViewBindData gXIViewBindData, GXCss gXCss, GXLayer gXLayer, GXTemplateNode gXTemplateNode, JSONObject jSONObject) throws JSONException {
            String string;
            GXIDataListener dataListener;
            CharSequence charSequenceOnTextProcess;
            Object obj;
            Object objOpt;
            JSONObject data = gXTemplateNode.getData(jSONObject);
            GXTemplateData templateData = gXTemplateContext.getTemplateData();
            Object obj2 = null;
            if (templateData != null && templateData.getDataListener() != null) {
                GXTextData gXTextData = new GXTextData();
                if (data != null && (objOpt = data.opt("value")) != null) {
                    string = objOpt.toString();
                } else {
                    string = null;
                }
                gXTextData.setText(string);
                if (gXIViewBindData != 0) {
                    gXTextData.setView((View) gXIViewBindData);
                    gXTextData.setNodeId(gXLayer.getId());
                    gXTextData.setTemplateItem(gXTemplateContext.getTemplateItem());
                    gXTextData.setNodeData(data);
                    gXTextData.setIndex(Integer.valueOf(gXTemplateContext.getIndexPosition()));
                    gXTextData.setExtendData(gXTemplateNode.getExtend(jSONObject));
                    GXTemplateData templateData2 = gXTemplateContext.getTemplateData();
                    if (templateData2 != null && (dataListener = templateData2.getDataListener()) != null && (charSequenceOnTextProcess = dataListener.onTextProcess(gXTextData)) != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("value", charSequenceOnTextProcess);
                        if (data != null) {
                            obj = data.get("accessibilityDesc");
                        } else {
                            obj = null;
                        }
                        jSONObject2.put("accessibilityDesc", obj);
                        if (data != null) {
                            obj2 = data.get("accessibilityEnable");
                        }
                        jSONObject2.put("accessibilityEnable", obj2);
                        gXIViewBindData.onBindData(jSONObject2);
                        return;
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.View");
                }
            }
            gXIViewBindData.onBindData(data);
        }
    }
}
