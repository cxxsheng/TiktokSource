package app.visly.stretch;

import X.C14PH;
import X.C14PI;
import X.C14PJ;
import X.C2283341EIv;
import X.C2296551Eo6;
import X.C2296561Eo7;
import X.C2296581Eo9;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class Style {
    public static final C2296581Eo9 Companion = new Object() { // from class: X.1Eo9
    };
    public AlignContent alignContent;
    public AlignItems alignItems;
    public AlignSelf alignSelf;
    public Float aspectRatio;
    public C2283341EIv<C14PH> border;
    public Direction direction;
    public Display display;
    public C14PH flexBasis;
    public FlexDirection flexDirection;
    public float flexGrow;
    public float flexShrink;
    public FlexWrap flexWrap;
    public JustifyContent justifyContent;
    public C2283341EIv<C14PH> margin;
    public C2296551Eo6<C14PH> maxSize;
    public C2296551Eo6<C14PH> minSize;
    public Overflow overflow;
    public C2283341EIv<C14PH> padding;
    public C2283341EIv<C14PH> position;
    public PositionType positionType;
    public long rustptr;
    public C2296551Eo6<C14PH> size;

    private final native long nConstruct(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, float f, int i12, float f2, int i13, float f3, int i14, float f4, int i15, float f5, int i16, float f6, int i17, float f7, int i18, float f8, int i19, float f9, int i20, float f10, int i21, float f11, int i22, float f12, int i23, float f13, int i24, float f14, int i25, float f15, int i26, float f16, float f17, float f18, int i27, float f19, int i28, float f20, int i29, float f21, int i30, float f22, int i31, float f23, int i32, float f24, int i33, float f25, float f26);

    private final native void nFree(long j);

    public final Style copy(Display display, PositionType positionType, Direction direction, FlexDirection flexDirection, FlexWrap flexWrap, Overflow overflow, AlignItems alignItems, AlignSelf alignSelf, AlignContent alignContent, JustifyContent justifyContent, C2283341EIv<C14PH> position, C2283341EIv<C14PH> margin, C2283341EIv<C14PH> padding, C2283341EIv<C14PH> border, float f, float f2, C14PH flexBasis, C2296551Eo6<C14PH> size, C2296551Eo6<C14PH> minSize, C2296551Eo6<C14PH> maxSize, Float f3) {
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(positionType, "positionType");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(flexDirection, "flexDirection");
        Intrinsics.checkNotNullParameter(flexWrap, "flexWrap");
        Intrinsics.checkNotNullParameter(overflow, "overflow");
        Intrinsics.checkNotNullParameter(alignItems, "alignItems");
        Intrinsics.checkNotNullParameter(alignSelf, "alignSelf");
        Intrinsics.checkNotNullParameter(alignContent, "alignContent");
        Intrinsics.checkNotNullParameter(justifyContent, "justifyContent");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(margin, "margin");
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(border, "border");
        Intrinsics.checkNotNullParameter(flexBasis, "flexBasis");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(minSize, "minSize");
        Intrinsics.checkNotNullParameter(maxSize, "maxSize");
        return new Style(display, positionType, direction, flexDirection, flexWrap, overflow, alignItems, alignSelf, alignContent, justifyContent, position, margin, padding, border, f, f2, flexBasis, size, minSize, maxSize, f3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Style)) {
            return false;
        }
        Style style = (Style) obj;
        return Intrinsics.areEqual(this.display, style.display) && Intrinsics.areEqual(this.positionType, style.positionType) && Intrinsics.areEqual(this.direction, style.direction) && Intrinsics.areEqual(this.flexDirection, style.flexDirection) && Intrinsics.areEqual(this.flexWrap, style.flexWrap) && Intrinsics.areEqual(this.overflow, style.overflow) && Intrinsics.areEqual(this.alignItems, style.alignItems) && Intrinsics.areEqual(this.alignSelf, style.alignSelf) && Intrinsics.areEqual(this.alignContent, style.alignContent) && Intrinsics.areEqual(this.justifyContent, style.justifyContent) && Intrinsics.areEqual(this.position, style.position) && Intrinsics.areEqual(this.margin, style.margin) && Intrinsics.areEqual(this.padding, style.padding) && Intrinsics.areEqual(this.border, style.border) && Float.compare(this.flexGrow, style.flexGrow) == 0 && Float.compare(this.flexShrink, style.flexShrink) == 0 && Intrinsics.areEqual(this.flexBasis, style.flexBasis) && Intrinsics.areEqual(this.size, style.size) && Intrinsics.areEqual(this.minSize, style.minSize) && Intrinsics.areEqual(this.maxSize, style.maxSize) && Intrinsics.areEqual((Object) this.aspectRatio, (Object) style.aspectRatio);
    }

    public int hashCode() {
        Display display = this.display;
        int iHashCode = (display != null ? display.hashCode() : 0) * 31;
        PositionType positionType = this.positionType;
        int iHashCode2 = (iHashCode + (positionType != null ? positionType.hashCode() : 0)) * 31;
        Direction direction = this.direction;
        int iHashCode3 = (iHashCode2 + (direction != null ? direction.hashCode() : 0)) * 31;
        FlexDirection flexDirection = this.flexDirection;
        int iHashCode4 = (iHashCode3 + (flexDirection != null ? flexDirection.hashCode() : 0)) * 31;
        FlexWrap flexWrap = this.flexWrap;
        int iHashCode5 = (iHashCode4 + (flexWrap != null ? flexWrap.hashCode() : 0)) * 31;
        Overflow overflow = this.overflow;
        int iHashCode6 = (iHashCode5 + (overflow != null ? overflow.hashCode() : 0)) * 31;
        AlignItems alignItems = this.alignItems;
        int iHashCode7 = (iHashCode6 + (alignItems != null ? alignItems.hashCode() : 0)) * 31;
        AlignSelf alignSelf = this.alignSelf;
        int iHashCode8 = (iHashCode7 + (alignSelf != null ? alignSelf.hashCode() : 0)) * 31;
        AlignContent alignContent = this.alignContent;
        int iHashCode9 = (iHashCode8 + (alignContent != null ? alignContent.hashCode() : 0)) * 31;
        JustifyContent justifyContent = this.justifyContent;
        int iHashCode10 = (iHashCode9 + (justifyContent != null ? justifyContent.hashCode() : 0)) * 31;
        C2283341EIv<C14PH> c2283341EIv = this.position;
        int iHashCode11 = (iHashCode10 + (c2283341EIv != null ? c2283341EIv.hashCode() : 0)) * 31;
        C2283341EIv<C14PH> c2283341EIv2 = this.margin;
        int iHashCode12 = (iHashCode11 + (c2283341EIv2 != null ? c2283341EIv2.hashCode() : 0)) * 31;
        C2283341EIv<C14PH> c2283341EIv3 = this.padding;
        int iHashCode13 = (iHashCode12 + (c2283341EIv3 != null ? c2283341EIv3.hashCode() : 0)) * 31;
        C2283341EIv<C14PH> c2283341EIv4 = this.border;
        int iHashCode14 = (((((iHashCode13 + (c2283341EIv4 != null ? c2283341EIv4.hashCode() : 0)) * 31) + Float.floatToIntBits(this.flexGrow)) * 31) + Float.floatToIntBits(this.flexShrink)) * 31;
        C14PH c14ph = this.flexBasis;
        int iHashCode15 = (iHashCode14 + (c14ph != null ? c14ph.hashCode() : 0)) * 31;
        C2296551Eo6<C14PH> c2296551Eo6 = this.size;
        int iHashCode16 = (iHashCode15 + (c2296551Eo6 != null ? c2296551Eo6.hashCode() : 0)) * 31;
        C2296551Eo6<C14PH> c2296551Eo62 = this.minSize;
        int iHashCode17 = (iHashCode16 + (c2296551Eo62 != null ? c2296551Eo62.hashCode() : 0)) * 31;
        C2296551Eo6<C14PH> c2296551Eo63 = this.maxSize;
        int iHashCode18 = (iHashCode17 + (c2296551Eo63 != null ? c2296551Eo63.hashCode() : 0)) * 31;
        Float f = this.aspectRatio;
        return iHashCode18 + (f != null ? f.hashCode() : 0);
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

    public final float getFlexGrow() {
        return this.flexGrow;
    }

    public final float getFlexShrink() {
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

    public final long getRustptr() {
        return this.rustptr;
    }

    public final C2296551Eo6<C14PH> getSize() {
        return this.size;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1Eo9] */
    static {
        Stretch.Companion.getClass();
        C2296561Eo7.LIZ();
    }

    public final void free() {
        long j = this.rustptr;
        if (j != -1) {
            nFree(j);
            this.rustptr = -1L;
        }
    }

    public Style() {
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
        this(display, positionType, direction, flexDirection, flexWrap, overflow, alignItems, alignSelf, alignContent, justifyContent, c2283341EIv, c2283341EIv2, c2283341EIv3, c2283341EIv4, 0.0f, 0.0f, c14pi, c2296551Eo6, c2296551Eo62, new C2296551Eo6(c14pi4, c14pi4), null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Style(display=");
        sb.append(this.display);
        sb.append(", positionType=");
        sb.append(this.positionType);
        sb.append(", direction=");
        sb.append(this.direction);
        sb.append(", flexDirection=");
        sb.append(this.flexDirection);
        sb.append(", flexWrap=");
        sb.append(this.flexWrap);
        sb.append(", overflow=");
        sb.append(this.overflow);
        sb.append(", alignItems=");
        sb.append(this.alignItems);
        sb.append(", alignSelf=");
        sb.append(this.alignSelf);
        sb.append(", alignContent=");
        sb.append(this.alignContent);
        sb.append(", justifyContent=");
        sb.append(this.justifyContent);
        sb.append(", position=");
        sb.append(this.position);
        sb.append(", margin=");
        sb.append(this.margin);
        sb.append(", padding=");
        sb.append(this.padding);
        sb.append(", border=");
        sb.append(this.border);
        sb.append(", flexGrow=");
        sb.append(this.flexGrow);
        sb.append(", flexShrink=");
        sb.append(this.flexShrink);
        sb.append(", flexBasis=");
        sb.append(this.flexBasis);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", minSize=");
        sb.append(this.minSize);
        sb.append(", maxSize=");
        sb.append(this.maxSize);
        sb.append(", aspectRatio=");
        sb.append(this.aspectRatio);
        sb.append(", rustptr=");
        sb.append(this.rustptr);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void init() {
        float fFloatValue;
        int iOrdinal = this.display.ordinal();
        int iOrdinal2 = this.positionType.ordinal();
        int iOrdinal3 = this.direction.ordinal();
        int iOrdinal4 = this.flexDirection.ordinal();
        int iOrdinal5 = this.flexWrap.ordinal();
        int iOrdinal6 = this.overflow.ordinal();
        int iOrdinal7 = this.alignItems.ordinal();
        int iOrdinal8 = this.alignSelf.ordinal();
        int iOrdinal9 = this.alignContent.ordinal();
        int iOrdinal10 = this.justifyContent.ordinal();
        int iLIZ = this.position.LIZ.LIZ();
        float fLIZIZ = this.position.LIZ.LIZIZ();
        int iLIZ2 = this.position.LIZIZ.LIZ();
        float fLIZIZ2 = this.position.LIZIZ.LIZIZ();
        int iLIZ3 = this.position.LIZJ.LIZ();
        float fLIZIZ3 = this.position.LIZJ.LIZIZ();
        int iLIZ4 = this.position.LIZLLL.LIZ();
        float fLIZIZ4 = this.position.LIZLLL.LIZIZ();
        int iLIZ5 = this.margin.LIZ.LIZ();
        float fLIZIZ5 = this.margin.LIZ.LIZIZ();
        int iLIZ6 = this.margin.LIZIZ.LIZ();
        float fLIZIZ6 = this.margin.LIZIZ.LIZIZ();
        int iLIZ7 = this.margin.LIZJ.LIZ();
        float fLIZIZ7 = this.margin.LIZJ.LIZIZ();
        int iLIZ8 = this.margin.LIZLLL.LIZ();
        float fLIZIZ8 = this.margin.LIZLLL.LIZIZ();
        int iLIZ9 = this.padding.LIZ.LIZ();
        float fLIZIZ9 = this.padding.LIZ.LIZIZ();
        int iLIZ10 = this.padding.LIZIZ.LIZ();
        float fLIZIZ10 = this.padding.LIZIZ.LIZIZ();
        int iLIZ11 = this.padding.LIZJ.LIZ();
        float fLIZIZ11 = this.padding.LIZJ.LIZIZ();
        int iLIZ12 = this.padding.LIZLLL.LIZ();
        float fLIZIZ12 = this.padding.LIZLLL.LIZIZ();
        int iLIZ13 = this.border.LIZ.LIZ();
        float fLIZIZ13 = this.border.LIZ.LIZIZ();
        int iLIZ14 = this.border.LIZIZ.LIZ();
        float fLIZIZ14 = this.border.LIZIZ.LIZIZ();
        int iLIZ15 = this.border.LIZJ.LIZ();
        float fLIZIZ15 = this.border.LIZJ.LIZIZ();
        int iLIZ16 = this.border.LIZLLL.LIZ();
        float fLIZIZ16 = this.border.LIZLLL.LIZIZ();
        float f = this.flexGrow;
        float f2 = this.flexShrink;
        int iLIZ17 = this.flexBasis.LIZ();
        float fLIZIZ17 = this.flexBasis.LIZIZ();
        int iLIZ18 = this.size.LIZ.LIZ();
        float fLIZIZ18 = this.size.LIZ.LIZIZ();
        int iLIZ19 = this.size.LIZIZ.LIZ();
        float fLIZIZ19 = this.size.LIZIZ.LIZIZ();
        int iLIZ20 = this.minSize.LIZ.LIZ();
        float fLIZIZ20 = this.minSize.LIZ.LIZIZ();
        int iLIZ21 = this.minSize.LIZIZ.LIZ();
        float fLIZIZ21 = this.minSize.LIZIZ.LIZIZ();
        int iLIZ22 = this.maxSize.LIZ.LIZ();
        float fLIZIZ22 = this.maxSize.LIZ.LIZIZ();
        int iLIZ23 = this.maxSize.LIZIZ.LIZ();
        float fLIZIZ23 = this.maxSize.LIZIZ.LIZIZ();
        Float f3 = this.aspectRatio;
        if (f3 != null) {
            fFloatValue = f3.floatValue();
        } else {
            fFloatValue = Float.NaN;
        }
        this.rustptr = nConstruct(iOrdinal, iOrdinal2, iOrdinal3, iOrdinal4, iOrdinal5, iOrdinal6, iOrdinal7, iOrdinal8, iOrdinal9, iOrdinal10, iLIZ, fLIZIZ, iLIZ2, fLIZIZ2, iLIZ3, fLIZIZ3, iLIZ4, fLIZIZ4, iLIZ5, fLIZIZ5, iLIZ6, fLIZIZ6, iLIZ7, fLIZIZ7, iLIZ8, fLIZIZ8, iLIZ9, fLIZIZ9, iLIZ10, fLIZIZ10, iLIZ11, fLIZIZ11, iLIZ12, fLIZIZ12, iLIZ13, fLIZIZ13, iLIZ14, fLIZIZ14, iLIZ15, fLIZIZ15, iLIZ16, fLIZIZ16, f, f2, iLIZ17, fLIZIZ17, iLIZ18, fLIZIZ18, iLIZ19, fLIZIZ19, iLIZ20, fLIZIZ20, iLIZ21, fLIZIZ21, iLIZ22, fLIZIZ22, iLIZ23, fLIZIZ23, fFloatValue);
    }

    public final void setAspectRatio(Float f) {
        this.aspectRatio = f;
    }

    public final void setFlexGrow(float f) {
        this.flexGrow = f;
    }

    public final void setFlexShrink(float f) {
        this.flexShrink = f;
    }

    public final void setRustptr(long j) {
        this.rustptr = j;
    }

    public final void setAlignContent(AlignContent alignContent) {
        Intrinsics.checkNotNullParameter(alignContent, "<set-?>");
        this.alignContent = alignContent;
    }

    public final void setAlignItems(AlignItems alignItems) {
        Intrinsics.checkNotNullParameter(alignItems, "<set-?>");
        this.alignItems = alignItems;
    }

    public final void setAlignSelf(AlignSelf alignSelf) {
        Intrinsics.checkNotNullParameter(alignSelf, "<set-?>");
        this.alignSelf = alignSelf;
    }

    public final void setBorder(C2283341EIv<C14PH> c2283341EIv) {
        Intrinsics.checkNotNullParameter(c2283341EIv, "<set-?>");
        this.border = c2283341EIv;
    }

    public final void setDirection(Direction direction) {
        Intrinsics.checkNotNullParameter(direction, "<set-?>");
        this.direction = direction;
    }

    public final void setDisplay(Display display) {
        Intrinsics.checkNotNullParameter(display, "<set-?>");
        this.display = display;
    }

    public final void setFlexBasis(C14PH c14ph) {
        Intrinsics.checkNotNullParameter(c14ph, "<set-?>");
        this.flexBasis = c14ph;
    }

    public final void setFlexDirection(FlexDirection flexDirection) {
        Intrinsics.checkNotNullParameter(flexDirection, "<set-?>");
        this.flexDirection = flexDirection;
    }

    public final void setFlexWrap(FlexWrap flexWrap) {
        Intrinsics.checkNotNullParameter(flexWrap, "<set-?>");
        this.flexWrap = flexWrap;
    }

    public final void setJustifyContent(JustifyContent justifyContent) {
        Intrinsics.checkNotNullParameter(justifyContent, "<set-?>");
        this.justifyContent = justifyContent;
    }

    public final void setMargin(C2283341EIv<C14PH> c2283341EIv) {
        Intrinsics.checkNotNullParameter(c2283341EIv, "<set-?>");
        this.margin = c2283341EIv;
    }

    public final void setMaxSize(C2296551Eo6<C14PH> c2296551Eo6) {
        Intrinsics.checkNotNullParameter(c2296551Eo6, "<set-?>");
        this.maxSize = c2296551Eo6;
    }

    public final void setMinSize(C2296551Eo6<C14PH> c2296551Eo6) {
        Intrinsics.checkNotNullParameter(c2296551Eo6, "<set-?>");
        this.minSize = c2296551Eo6;
    }

    public final void setOverflow(Overflow overflow) {
        Intrinsics.checkNotNullParameter(overflow, "<set-?>");
        this.overflow = overflow;
    }

    public final void setPadding(C2283341EIv<C14PH> c2283341EIv) {
        Intrinsics.checkNotNullParameter(c2283341EIv, "<set-?>");
        this.padding = c2283341EIv;
    }

    public final void setPosition(C2283341EIv<C14PH> c2283341EIv) {
        Intrinsics.checkNotNullParameter(c2283341EIv, "<set-?>");
        this.position = c2283341EIv;
    }

    public final void setPositionType(PositionType positionType) {
        Intrinsics.checkNotNullParameter(positionType, "<set-?>");
        this.positionType = positionType;
    }

    public final void setSize(C2296551Eo6<C14PH> c2296551Eo6) {
        Intrinsics.checkNotNullParameter(c2296551Eo6, "<set-?>");
        this.size = c2296551Eo6;
    }

    public Style(Display display, PositionType positionType, Direction direction, FlexDirection flexDirection, FlexWrap flexWrap, Overflow overflow, AlignItems alignItems, AlignSelf alignSelf, AlignContent alignContent, JustifyContent justifyContent, C2283341EIv<C14PH> position, C2283341EIv<C14PH> margin, C2283341EIv<C14PH> padding, C2283341EIv<C14PH> border, float f, float f2, C14PH flexBasis, C2296551Eo6<C14PH> size, C2296551Eo6<C14PH> minSize, C2296551Eo6<C14PH> maxSize, Float f3) {
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(positionType, "positionType");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(flexDirection, "flexDirection");
        Intrinsics.checkNotNullParameter(flexWrap, "flexWrap");
        Intrinsics.checkNotNullParameter(overflow, "overflow");
        Intrinsics.checkNotNullParameter(alignItems, "alignItems");
        Intrinsics.checkNotNullParameter(alignSelf, "alignSelf");
        Intrinsics.checkNotNullParameter(alignContent, "alignContent");
        Intrinsics.checkNotNullParameter(justifyContent, "justifyContent");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(margin, "margin");
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(border, "border");
        Intrinsics.checkNotNullParameter(flexBasis, "flexBasis");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(minSize, "minSize");
        Intrinsics.checkNotNullParameter(maxSize, "maxSize");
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
        this.position = position;
        this.margin = margin;
        this.padding = padding;
        this.border = border;
        this.flexGrow = f;
        this.flexShrink = f2;
        this.flexBasis = flexBasis;
        this.size = size;
        this.minSize = minSize;
        this.maxSize = maxSize;
        this.aspectRatio = f3;
        this.rustptr = -1L;
    }
}
