package X;

import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.yoga.ext.TempoUnit;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaJustify;
import com.facebook.yoga.YogaNode;
import com.facebook.yoga.YogaPositionType;
import com.facebook.yoga.YogaWrap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0yfh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870700yfh {
    public static final void LIZIZ(YogaNode yogaNode) {
        Intrinsics.checkNotNullParameter(yogaNode, "<this>");
        yogaNode.setHeightAuto();
        yogaNode.setWidthAuto();
        yogaNode.setMarginAuto(YogaEdge.ALL);
        yogaNode.setFlexBasisAuto();
        yogaNode.setPositionType(YogaPositionType.RELATIVE);
        yogaNode.setFlexDirection(YogaFlexDirection.ROW);
        yogaNode.setWrap(YogaWrap.NO_WRAP);
        yogaNode.setFlexGrow(0.0f);
        yogaNode.setFlexShrink(1.0f);
        yogaNode.setJustifyContent(YogaJustify.FLEX_START);
        yogaNode.setAlignItems(YogaAlign.STRETCH);
        yogaNode.setAlignSelf(YogaAlign.AUTO);
    }

    public static final TempoUnit LIZ(Object obj) {
        String strValueOf = String.valueOf(obj);
        boolean zEndsWith$default = StringsKt__StringsJVMKt.endsWith$default(strValueOf, "ppx", false, 2, null);
        Double dValueOf = Double.valueOf(0.0d);
        if (zEndsWith$default) {
            Double dLIZ = C0IO1.LIZ(strValueOf.subSequence(0, strValueOf.length() - 3).toString());
            if (dLIZ != null) {
                dValueOf = dLIZ;
            }
            return new TempoUnit((float) dValueOf.doubleValue(), TempoUnit.Unit.PPX);
        }
        if (StringsKt__StringsJVMKt.endsWith$default(strValueOf, "px", false, 2, null)) {
            Double dLIZ2 = C0IO1.LIZ(strValueOf.subSequence(0, strValueOf.length() - 2).toString());
            if (dLIZ2 != null) {
                dValueOf = dLIZ2;
            }
            return new TempoUnit((float) dValueOf.doubleValue(), TempoUnit.Unit.PX);
        }
        if (StringsKt__StringsJVMKt.endsWith$default(strValueOf, "%", false, 2, null)) {
            Double dLIZ3 = C0IO1.LIZ(strValueOf.subSequence(0, strValueOf.length() - 1).toString());
            if (dLIZ3 != null) {
                dValueOf = dLIZ3;
            }
            return new TempoUnit((float) dValueOf.doubleValue(), TempoUnit.Unit.PERCENTAGE);
        }
        Double dLIZ4 = C0IO1.LIZ(strValueOf);
        if (dLIZ4 != null) {
            dValueOf = dLIZ4;
        }
        return new TempoUnit((float) dValueOf.doubleValue(), TempoUnit.Unit.PX);
    }

    public static final void LIZLLL(YogaNode yogaNode, YogaEdge yogaEdge, TempoUnit tempoUnit) {
        if (tempoUnit == null) {
            yogaNode.setPadding(yogaEdge, 0.0f);
            return;
        }
        int i = C1870740yfl.LIZ[tempoUnit.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    yogaNode.setPadding(yogaEdge, tempoUnit.LIZ);
                    return;
                }
                return;
            }
            yogaNode.setPadding(yogaEdge, C1870960yg7.LIZLLL(Float.valueOf(tempoUnit.LIZ)));
            return;
        }
        yogaNode.setPaddingPercent(yogaEdge, tempoUnit.LIZ);
    }

    public static final void LJ(YogaNode yogaNode, YogaEdge yogaEdge, TempoUnit tempoUnit) {
        if (tempoUnit == null) {
            yogaNode.setPosition(yogaEdge, 0.0f);
            return;
        }
        int i = C1870740yfl.LIZ[tempoUnit.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    yogaNode.setPosition(yogaEdge, tempoUnit.LIZ);
                    return;
                }
                return;
            }
            yogaNode.setPosition(yogaEdge, C1870960yg7.LIZLLL(Float.valueOf(tempoUnit.LIZ)));
            return;
        }
        yogaNode.setPositionPercent(yogaEdge, tempoUnit.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.locallife.tempo2.yoga.ext.TempoUnit LJFF(java.lang.Object r13, java.lang.String r14, com.bytedance.locallife.tempo2.node.StretchNode r15, com.bytedance.locallife.tempo2.view.holder.NodeHolder r16, com.bytedance.locallife.tempo2.TempoTemplateCard r17) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1870700yfh.LJFF(java.lang.Object, java.lang.String, com.bytedance.locallife.tempo2.node.StretchNode, com.bytedance.locallife.tempo2.view.holder.NodeHolder, com.bytedance.locallife.tempo2.TempoTemplateCard):com.bytedance.locallife.tempo2.yoga.ext.TempoUnit");
    }

    public static final void LIZJ(YogaNode yogaNode, YogaEdge yogaEdge, StretchNode stretchNode, String str, NodeHolder nodeHolder, TempoTemplateCard tempoTemplateCard) {
        if (Intrinsics.areEqual(stretchNode.getStyleMap().get(str), "auto")) {
            yogaNode.setMarginAuto(yogaEdge);
            return;
        }
        TempoUnit styleWithUnit = stretchNode.getStyleWithUnit(str, nodeHolder, tempoTemplateCard);
        if (styleWithUnit != null) {
            int i = C1870740yfl.LIZ[styleWithUnit.LIZIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return;
                    }
                    yogaNode.setMargin(yogaEdge, styleWithUnit.LIZ);
                    return;
                }
                yogaNode.setMargin(yogaEdge, C1870960yg7.LIZLLL(Float.valueOf(styleWithUnit.LIZ)));
                return;
            }
            yogaNode.setMarginPercent(yogaEdge, styleWithUnit.LIZ);
            return;
        }
        yogaNode.setMarginAuto(yogaEdge);
    }
}
