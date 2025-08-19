package com.alibaba.gaiax.template;

import X.C14PH;
import X.C2283341EIv;
import X.C2296551Eo6;
import app.visly.stretch.AlignContent;
import app.visly.stretch.AlignItems;
import app.visly.stretch.AlignSelf;
import app.visly.stretch.Direction;
import app.visly.stretch.Display;
import app.visly.stretch.FlexDirection;
import app.visly.stretch.FlexWrap;
import app.visly.stretch.JustifyContent;
import app.visly.stretch.Overflow;
import app.visly.stretch.PositionType;
import com.alibaba.gaiax.template.utils.GXTemplateUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXFlexBox {
    public static final Companion Companion = new Companion();
    public final AlignContent alignContent;
    public final AlignItems alignItems;
    public final AlignSelf alignSelf;
    public final Float aspectRatio;
    public final C2283341EIv<C14PH> border;
    public final Direction direction;
    public final Display display;
    public final C14PH flexBasis;
    public final FlexDirection flexDirection;
    public final Float flexGrow;
    public final Float flexShrink;
    public final FlexWrap flexWrap;
    public final JustifyContent justifyContent;
    public final C2283341EIv<C14PH> margin;
    public final C2296551Eo6<C14PH> maxSize;
    public final C2296551Eo6<C14PH> minSize;
    public final Overflow overflow;
    public final C2283341EIv<C14PH> padding;
    public final C2283341EIv<C14PH> position;
    public final PositionType positionType;
    public final C2296551Eo6<C14PH> size;

    private Object[] getObjects() {
        return new Object[]{this.display, this.positionType, this.direction, this.flexDirection, this.flexWrap, this.overflow, this.alignItems, this.alignSelf, this.alignContent, this.justifyContent, this.position, this.margin, this.padding, this.border, this.flexGrow, this.flexShrink, this.flexBasis, this.size, this.minSize, this.maxSize, this.aspectRatio};
    }

    public final GXFlexBox copy(Display display, PositionType positionType, Direction direction, FlexDirection flexDirection, FlexWrap flexWrap, Overflow overflow, AlignItems alignItems, AlignSelf alignSelf, AlignContent alignContent, JustifyContent justifyContent, C2283341EIv<C14PH> c2283341EIv, C2283341EIv<C14PH> c2283341EIv2, C2283341EIv<C14PH> c2283341EIv3, C2283341EIv<C14PH> c2283341EIv4, Float f, Float f2, C14PH c14ph, C2296551Eo6<C14PH> c2296551Eo6, C2296551Eo6<C14PH> c2296551Eo62, C2296551Eo6<C14PH> c2296551Eo63, Float f3) {
        return new GXFlexBox(display, positionType, direction, flexDirection, flexWrap, overflow, alignItems, alignSelf, alignContent, justifyContent, c2283341EIv, c2283341EIv2, c2283341EIv3, c2283341EIv4, f, f2, c14ph, c2296551Eo6, c2296551Eo62, c2296551Eo63, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GXFlexBox) {
            return CheckNpe.checkEqual(((GXFlexBox) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GXFlexBox:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final AlignContent getAlignContent() {
        return this.alignContent;
    }

    public final AlignItems getAlignItems() {
        return this.alignItems;
    }

    public final AlignSelf getAlignSelf() {
        return this.alignSelf;
    }

    public final Float getAspectRatio() {
        return this.aspectRatio;
    }

    public final C2283341EIv<C14PH> getBorder() {
        return this.border;
    }

    public final Direction getDirection() {
        return this.direction;
    }

    public final Display getDisplay() {
        return this.display;
    }

    public final C14PH getFlexBasis() {
        return this.flexBasis;
    }

    public final FlexDirection getFlexDirection() {
        return this.flexDirection;
    }

    public final Float getFlexGrow() {
        return this.flexGrow;
    }

    public final Float getFlexShrink() {
        return this.flexShrink;
    }

    public final FlexWrap getFlexWrap() {
        return this.flexWrap;
    }

    public final JustifyContent getJustifyContent() {
        return this.justifyContent;
    }

    public final C2283341EIv<C14PH> getMargin() {
        return this.margin;
    }

    public final C2296551Eo6<C14PH> getMaxSize() {
        return this.maxSize;
    }

    public final C2296551Eo6<C14PH> getMinSize() {
        return this.minSize;
    }

    public final Overflow getOverflow() {
        return this.overflow;
    }

    public final C2283341EIv<C14PH> getPadding() {
        return this.padding;
    }

    public final C2283341EIv<C14PH> getPosition() {
        return this.position;
    }

    public final PositionType getPositionType() {
        return this.positionType;
    }

    public final C2296551Eo6<C14PH> getSize() {
        return this.size;
    }

    public GXFlexBox() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final boolean isEmpty() {
        if (this.display == null && this.positionType == null && this.direction == null && this.flexDirection == null && this.flexWrap == null && this.overflow == null && this.alignItems == null && this.alignSelf == null && this.alignContent == null && this.justifyContent == null && this.position == null && this.margin == null && this.padding == null && this.border == null && this.flexGrow == null && this.flexShrink == null && this.flexBasis == null && this.size == null && this.minSize == null && this.maxSize == null && this.aspectRatio == null) {
            return true;
        }
        return false;
    }

    public static final class Companion {
        public final GXFlexBox create(JSONObject css) {
            Intrinsics.checkNotNullParameter(css, "css");
            if (css.length() <= 0) {
                return new GXFlexBox(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            }
            GXFlexBoxConvert gXFlexBoxConvert = GXFlexBoxConvert.INSTANCE;
            return new GXFlexBox(gXFlexBoxConvert.display(css), gXFlexBoxConvert.positionType(css), gXFlexBoxConvert.direction(css), gXFlexBoxConvert.flexDirection(css), gXFlexBoxConvert.flexWrap(css), gXFlexBoxConvert.overflow(css), gXFlexBoxConvert.alignItems(css), gXFlexBoxConvert.alignSelf(css), gXFlexBoxConvert.alignContent(css), gXFlexBoxConvert.justifyContent(css), gXFlexBoxConvert.position(css), gXFlexBoxConvert.margin(css), gXFlexBoxConvert.padding(css), gXFlexBoxConvert.border(css), gXFlexBoxConvert.flexGrow(css), gXFlexBoxConvert.flexShrink(css), gXFlexBoxConvert.flexBasis(css), gXFlexBoxConvert.size(css), gXFlexBoxConvert.minSize(css), gXFlexBoxConvert.maxSize(css), gXFlexBoxConvert.aspectRatio(css));
        }

        public final GXFlexBox createByExtend(JSONObject css) {
            Intrinsics.checkNotNullParameter(css, "css");
            if (css.length() <= 0) {
                return new GXFlexBox(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
            }
            GXFlexBoxConvert gXFlexBoxConvert = GXFlexBoxConvert.INSTANCE;
            return new GXFlexBox(gXFlexBoxConvert.display(css), gXFlexBoxConvert.positionType(css), gXFlexBoxConvert.direction(css), gXFlexBoxConvert.flexDirection(css), gXFlexBoxConvert.flexWrap(css), gXFlexBoxConvert.overflow(css), gXFlexBoxConvert.alignItems(css), gXFlexBoxConvert.alignSelf(css), gXFlexBoxConvert.alignContent(css), gXFlexBoxConvert.justifyContent(css), gXFlexBoxConvert.positionByExtend(css), gXFlexBoxConvert.margin(css), gXFlexBoxConvert.padding(css), gXFlexBoxConvert.border(css), gXFlexBoxConvert.flexGrow(css), gXFlexBoxConvert.flexShrink(css), gXFlexBoxConvert.flexBasis(css), gXFlexBoxConvert.size(css), gXFlexBoxConvert.minSize(css), gXFlexBoxConvert.maxSize(css), gXFlexBoxConvert.aspectRatio(css));
        }

        public final GXFlexBox create(GXFlexBox lowPriorityStyle, GXFlexBox heightPriorityStyle) {
            Intrinsics.checkNotNullParameter(lowPriorityStyle, "lowPriorityStyle");
            Intrinsics.checkNotNullParameter(heightPriorityStyle, "heightPriorityStyle");
            Display display = heightPriorityStyle.getDisplay();
            if (display == null) {
                display = lowPriorityStyle.getDisplay();
            }
            PositionType positionType = heightPriorityStyle.getPositionType();
            if (positionType == null) {
                positionType = lowPriorityStyle.getPositionType();
            }
            Direction direction = heightPriorityStyle.getDirection();
            if (direction == null) {
                direction = lowPriorityStyle.getDirection();
            }
            FlexDirection flexDirection = heightPriorityStyle.getFlexDirection();
            if (flexDirection == null) {
                flexDirection = lowPriorityStyle.getFlexDirection();
            }
            FlexWrap flexWrap = heightPriorityStyle.getFlexWrap();
            if (flexWrap == null) {
                flexWrap = lowPriorityStyle.getFlexWrap();
            }
            Overflow overflow = heightPriorityStyle.getOverflow();
            if (overflow == null) {
                overflow = lowPriorityStyle.getOverflow();
            }
            AlignItems alignItems = heightPriorityStyle.getAlignItems();
            if (alignItems == null) {
                alignItems = lowPriorityStyle.getAlignItems();
            }
            AlignSelf alignSelf = heightPriorityStyle.getAlignSelf();
            if (alignSelf == null) {
                alignSelf = lowPriorityStyle.getAlignSelf();
            }
            AlignContent alignContent = heightPriorityStyle.getAlignContent();
            if (alignContent == null) {
                alignContent = lowPriorityStyle.getAlignContent();
            }
            JustifyContent justifyContent = heightPriorityStyle.getJustifyContent();
            if (justifyContent == null) {
                justifyContent = lowPriorityStyle.getJustifyContent();
            }
            GXTemplateUtils gXTemplateUtils = GXTemplateUtils.INSTANCE;
            C2283341EIv<C14PH> c2283341EIvCreateRectDimensionByPriority = gXTemplateUtils.createRectDimensionByPriority(heightPriorityStyle.getPosition(), lowPriorityStyle.getPosition());
            C2283341EIv<C14PH> c2283341EIvCreateRectDimensionByPriority2 = gXTemplateUtils.createRectDimensionByPriority(heightPriorityStyle.getMargin(), lowPriorityStyle.getMargin());
            C2283341EIv<C14PH> c2283341EIvCreateRectDimensionByPriority3 = gXTemplateUtils.createRectDimensionByPriority(heightPriorityStyle.getPadding(), lowPriorityStyle.getPadding());
            C2283341EIv<C14PH> c2283341EIvCreateRectDimensionByPriority4 = gXTemplateUtils.createRectDimensionByPriority(heightPriorityStyle.getBorder(), lowPriorityStyle.getBorder());
            Float flexGrow = heightPriorityStyle.getFlexGrow();
            if (flexGrow == null) {
                flexGrow = lowPriorityStyle.getFlexGrow();
            }
            Float flexShrink = heightPriorityStyle.getFlexShrink();
            if (flexShrink == null) {
                flexShrink = lowPriorityStyle.getFlexShrink();
            }
            C14PH flexBasis = heightPriorityStyle.getFlexBasis();
            if (flexBasis == null) {
                flexBasis = lowPriorityStyle.getFlexBasis();
            }
            C2296551Eo6<C14PH> c2296551Eo6CreateSizeDimensionByPriority = gXTemplateUtils.createSizeDimensionByPriority(heightPriorityStyle.getSize(), lowPriorityStyle.getSize());
            C2296551Eo6<C14PH> c2296551Eo6CreateSizeDimensionByPriority2 = gXTemplateUtils.createSizeDimensionByPriority(heightPriorityStyle.getMinSize(), lowPriorityStyle.getMinSize());
            C2296551Eo6<C14PH> c2296551Eo6CreateSizeDimensionByPriority3 = gXTemplateUtils.createSizeDimensionByPriority(heightPriorityStyle.getMaxSize(), lowPriorityStyle.getMaxSize());
            Float aspectRatio = heightPriorityStyle.getAspectRatio();
            if (aspectRatio == null) {
                aspectRatio = lowPriorityStyle.getAspectRatio();
            }
            return new GXFlexBox(display, positionType, direction, flexDirection, flexWrap, overflow, alignItems, alignSelf, alignContent, justifyContent, c2283341EIvCreateRectDimensionByPriority, c2283341EIvCreateRectDimensionByPriority2, c2283341EIvCreateRectDimensionByPriority3, c2283341EIvCreateRectDimensionByPriority4, flexGrow, flexShrink, flexBasis, c2296551Eo6CreateSizeDimensionByPriority, c2296551Eo6CreateSizeDimensionByPriority2, c2296551Eo6CreateSizeDimensionByPriority3, aspectRatio);
        }
    }

    public GXFlexBox(Display display, PositionType positionType, Direction direction, FlexDirection flexDirection, FlexWrap flexWrap, Overflow overflow, AlignItems alignItems, AlignSelf alignSelf, AlignContent alignContent, JustifyContent justifyContent, C2283341EIv<C14PH> c2283341EIv, C2283341EIv<C14PH> c2283341EIv2, C2283341EIv<C14PH> c2283341EIv3, C2283341EIv<C14PH> c2283341EIv4, Float f, Float f2, C14PH c14ph, C2296551Eo6<C14PH> c2296551Eo6, C2296551Eo6<C14PH> c2296551Eo62, C2296551Eo6<C14PH> c2296551Eo63, Float f3) {
        this.display = display;
        this.positionType = positionType;
        this.direction = direction;
        this.flexDirection = flexDirection;
        this.flexWrap = flexWrap;
        this.overflow = overflow;
        this.alignItems = alignItems;
        this.alignSelf = alignSelf;
        this.alignContent = alignContent;
        this.justifyContent = justifyContent;
        this.position = c2283341EIv;
        this.margin = c2283341EIv2;
        this.padding = c2283341EIv3;
        this.border = c2283341EIv4;
        this.flexGrow = f;
        this.flexShrink = f2;
        this.flexBasis = c14ph;
        this.size = c2296551Eo6;
        this.minSize = c2296551Eo62;
        this.maxSize = c2296551Eo63;
        this.aspectRatio = f3;
    }
}
