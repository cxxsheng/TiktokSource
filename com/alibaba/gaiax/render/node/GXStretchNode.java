package com.alibaba.gaiax.render.node;

import X.C14PH;
import X.C14PI;
import X.C14PJ;
import X.C2283341EIv;
import X.C2296541Eo5;
import X.C2296551Eo6;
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
import app.visly.stretch.Style;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.template.GXCss;
import com.alibaba.gaiax.template.GXFlexBox;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class GXStretchNode {
    public static final Companion Companion = new Companion();
    public C2296541Eo5 layoutByBind;
    public C2296541Eo5 layoutByCreate;
    public final Node node;

    public final GXStretchNode copy(Node node, C2296541Eo5 c2296541Eo5, C2296541Eo5 c2296541Eo52) {
        Intrinsics.checkNotNullParameter(node, "node");
        return new GXStretchNode(node, c2296541Eo5, c2296541Eo52);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GXStretchNode)) {
            return false;
        }
        GXStretchNode gXStretchNode = (GXStretchNode) obj;
        return Intrinsics.areEqual(this.node, gXStretchNode.node) && Intrinsics.areEqual(this.layoutByCreate, gXStretchNode.layoutByCreate) && Intrinsics.areEqual(this.layoutByBind, gXStretchNode.layoutByBind);
    }

    public int hashCode() {
        Node node = this.node;
        int iHashCode = (node != null ? node.hashCode() : 0) * 31;
        C2296541Eo5 c2296541Eo5 = this.layoutByCreate;
        int iHashCode2 = (iHashCode + (c2296541Eo5 != null ? c2296541Eo5.hashCode() : 0)) * 31;
        C2296541Eo5 c2296541Eo52 = this.layoutByBind;
        return iHashCode2 + (c2296541Eo52 != null ? c2296541Eo52.hashCode() : 0);
    }

    public final void initFinal() {
    }

    public final C2296541Eo5 getLayoutByBind() {
        return this.layoutByBind;
    }

    public final C2296541Eo5 getLayoutByCreate() {
        return this.layoutByCreate;
    }

    public final Node getNode() {
        return this.node;
    }

    public final void free() {
        this.layoutByCreate = null;
        this.node.free();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GXStretchNode(node=");
        sb.append(this.node);
        sb.append(", layout=");
        sb.append(this.layoutByCreate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setLayoutByBind(C2296541Eo5 c2296541Eo5) {
        this.layoutByBind = c2296541Eo5;
    }

    public final void setLayoutByCreate(C2296541Eo5 c2296541Eo5) {
        this.layoutByCreate = c2296541Eo5;
    }

    private final void resetStyle(GXTemplateContext gXTemplateContext, GXTemplateNode gXTemplateNode) {
        Style styleCreateStretchStyle = Companion.createStretchStyle(gXTemplateContext, gXTemplateNode);
        Style style = this.node.getStyle();
        this.node.setStyle(styleCreateStretchStyle);
        this.node.markDirty();
        style.free();
    }

    public final void reset(GXTemplateContext gxTemplateContext, GXTemplateNode gxTemplateNode) {
        Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
        Intrinsics.checkNotNullParameter(gxTemplateNode, "gxTemplateNode");
        resetStyle(gxTemplateContext, gxTemplateNode);
        this.layoutByBind = null;
    }

    public static final class Companion {
        public final Style createStretchStyle(GXTemplateContext gXTemplateContext, GXTemplateNode gXTemplateNode) {
            GXCss css;
            GXFlexBox flexBox;
            Display display = Display.Flex;
            PositionType positionType = PositionType.Relative;
            Direction direction = Direction.Inherit;
            FlexDirection flexDirection = FlexDirection.Row;
            FlexWrap flexWrap = FlexWrap.NoWrap;
            Overflow overflow = Overflow.Hidden;
            AlignItems alignItems = AlignItems.Stretch;
            AlignSelf alignSelf = AlignSelf.Auto;
            AlignContent alignContent = AlignContent.FlexStart;
            JustifyContent justifyContent = JustifyContent.FlexStart;
            C14PJ c14pj = C14PJ.LIZ;
            C2283341EIv c2283341EIv = new C2283341EIv(c14pj, c14pj, c14pj, c14pj);
            C14PJ c14pj2 = C14PJ.LIZ;
            C2283341EIv c2283341EIv2 = new C2283341EIv(c14pj2, c14pj2, c14pj2, c14pj2);
            C14PJ c14pj3 = C14PJ.LIZ;
            C2283341EIv c2283341EIv3 = new C2283341EIv(c14pj3, c14pj3, c14pj3, c14pj3);
            C14PJ c14pj4 = C14PJ.LIZ;
            C2283341EIv c2283341EIv4 = new C2283341EIv(c14pj4, c14pj4, c14pj4, c14pj4);
            C14PI c14pi = C14PI.LIZ;
            C14PI c14pi2 = C14PI.LIZ;
            C2296551Eo6 c2296551Eo6 = new C2296551Eo6(c14pi2, c14pi2);
            C14PI c14pi3 = C14PI.LIZ;
            C2296551Eo6 c2296551Eo62 = new C2296551Eo6(c14pi3, c14pi3);
            C14PI c14pi4 = C14PI.LIZ;
            Style style = new Style(display, positionType, direction, flexDirection, flexWrap, overflow, alignItems, alignSelf, alignContent, justifyContent, c2283341EIv, c2283341EIv2, c2283341EIv3, c2283341EIv4, 0.0f, 0.0f, c14pi, c2296551Eo6, c2296551Eo62, new C2296551Eo6(c14pi4, c14pi4), null);
            updateStyle(gXTemplateContext, gXTemplateNode.getCss().getFlexBox(), style);
            GXTemplateNode visualTemplateNode = gXTemplateNode.getVisualTemplateNode();
            if (visualTemplateNode != null && (css = visualTemplateNode.getCss()) != null && (flexBox = css.getFlexBox()) != null) {
                GXStretchNode.Companion.updateStyle(gXTemplateContext, flexBox, style);
            }
            style.init();
            return style;
        }

        private final void updateStyle(GXTemplateContext gXTemplateContext, GXFlexBox gXFlexBox, Style style) {
            Display display = gXFlexBox.getDisplay();
            if (display != null) {
                style.setDisplay(display);
            }
            Float aspectRatio = gXFlexBox.getAspectRatio();
            if (aspectRatio != null) {
                style.setAspectRatio(Float.valueOf(aspectRatio.floatValue()));
            }
            Direction direction = gXFlexBox.getDirection();
            if (direction != null) {
                style.setDirection(direction);
            }
            FlexDirection flexDirection = gXFlexBox.getFlexDirection();
            if (flexDirection != null) {
                style.setFlexDirection(flexDirection);
            }
            FlexWrap flexWrap = gXFlexBox.getFlexWrap();
            if (flexWrap != null) {
                style.setFlexWrap(flexWrap);
            }
            Overflow overflow = gXFlexBox.getOverflow();
            if (overflow != null) {
                style.setOverflow(overflow);
            }
            AlignItems alignItems = gXFlexBox.getAlignItems();
            if (alignItems != null) {
                style.setAlignItems(alignItems);
            }
            AlignSelf alignSelf = gXFlexBox.getAlignSelf();
            if (alignSelf != null) {
                style.setAlignSelf(alignSelf);
            }
            AlignContent alignContent = gXFlexBox.getAlignContent();
            if (alignContent != null) {
                style.setAlignContent(alignContent);
            }
            JustifyContent justifyContent = gXFlexBox.getJustifyContent();
            if (justifyContent != null) {
                style.setJustifyContent(justifyContent);
            }
            PositionType positionType = gXFlexBox.getPositionType();
            if (positionType != null) {
                style.setPositionType(positionType);
            }
            C2283341EIv<C14PH> position = gXFlexBox.getPosition();
            if (position != null) {
                style.setPosition(position);
            }
            C2283341EIv<C14PH> margin = gXFlexBox.getMargin();
            if (margin != null) {
                style.setMargin(margin);
            }
            C2283341EIv<C14PH> padding = gXFlexBox.getPadding();
            if (padding != null) {
                style.setPadding(padding);
            }
            C2283341EIv<C14PH> border = gXFlexBox.getBorder();
            if (border != null) {
                style.setBorder(border);
            }
            Float flexGrow = gXFlexBox.getFlexGrow();
            if (flexGrow != null) {
                style.setFlexGrow(flexGrow.floatValue());
                gXTemplateContext.setFlexGrowLayout(true);
            }
            Float flexShrink = gXFlexBox.getFlexShrink();
            if (flexShrink != null) {
                style.setFlexShrink(flexShrink.floatValue());
            }
            C2296551Eo6<C14PH> size = gXFlexBox.getSize();
            if (size != null) {
                style.setSize(new C2296551Eo6<>(size.LIZ, size.LIZIZ));
            }
            C2296551Eo6<C14PH> minSize = gXFlexBox.getMinSize();
            if (minSize != null) {
                style.setMinSize(new C2296551Eo6<>(minSize.LIZ, minSize.LIZIZ));
            }
            C2296551Eo6<C14PH> maxSize = gXFlexBox.getMaxSize();
            if (maxSize != null) {
                style.setMaxSize(new C2296551Eo6<>(maxSize.LIZ, maxSize.LIZIZ));
            }
        }

        public final GXStretchNode createNode(GXTemplateContext gxTemplateContext, GXTemplateNode gxTemplateNode, String id, String idPath) {
            Intrinsics.checkNotNullParameter(gxTemplateContext, "gxTemplateContext");
            Intrinsics.checkNotNullParameter(gxTemplateNode, "gxTemplateNode");
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(idPath, "idPath");
            return new GXStretchNode(new Node(id, idPath, createStretchStyle(gxTemplateContext, gxTemplateNode), new ArrayList()), null, null);
        }
    }

    public GXStretchNode(Node node, C2296541Eo5 c2296541Eo5, C2296541Eo5 c2296541Eo52) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.node = node;
        this.layoutByCreate = c2296541Eo5;
        this.layoutByBind = c2296541Eo52;
    }
}
