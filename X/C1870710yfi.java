package X;

import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.bytedance.ies.ugc.aweme.evil.yoga.ext.TempoUnit;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaNode;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0yfi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870710yfi {
    public static TempoUnit LIZLLL(Object obj) {
        AFLambdaS395S0000000_37 action = AFLambdaS395S0000000_37.get$arr$(28);
        Intrinsics.checkNotNullParameter(action, "action");
        String strValueOf = String.valueOf(obj);
        boolean zEndsWith$default = StringsKt__StringsJVMKt.endsWith$default(strValueOf, "px", false, 2, null);
        Double dValueOf = Double.valueOf(0.0d);
        if (zEndsWith$default) {
            Double dLIZ = C0IOD.LIZ(strValueOf.subSequence(0, strValueOf.length() - 2).toString());
            if (dLIZ != null) {
                dValueOf = dLIZ;
            }
            TempoUnit tempoUnit = new TempoUnit((float) dValueOf.doubleValue(), TempoUnit.Unit.PX);
            action.invoke(tempoUnit);
            return tempoUnit;
        }
        if (StringsKt__StringsJVMKt.endsWith$default(strValueOf, "%", false, 2, null)) {
            Double dLIZ2 = C0IOD.LIZ(strValueOf.subSequence(0, strValueOf.length() - 1).toString());
            if (dLIZ2 != null) {
                dValueOf = dLIZ2;
            }
            TempoUnit tempoUnit2 = new TempoUnit((float) dValueOf.doubleValue(), TempoUnit.Unit.PERCENTAGE);
            action.invoke(tempoUnit2);
            return tempoUnit2;
        }
        Double dLIZ3 = C0IOD.LIZ(strValueOf);
        if (dLIZ3 != null) {
            dValueOf = dLIZ3;
        }
        TempoUnit tempoUnit3 = new TempoUnit((float) dValueOf.doubleValue(), TempoUnit.Unit.PX);
        action.invoke(tempoUnit3);
        return tempoUnit3;
    }

    public static final void LIZIZ(YogaNode yogaNode, YogaEdge yogaEdge, TempoUnit tempoUnit) {
        if (tempoUnit.LIZIZ == TempoUnit.Unit.PERCENTAGE) {
            yogaNode.setPaddingPercent(yogaEdge, tempoUnit.LIZ);
        } else {
            yogaNode.setPadding(yogaEdge, C1868950ycs.LIZJ(Float.valueOf(tempoUnit.LIZ)));
        }
    }

    public static final void LIZJ(YogaNode yogaNode, YogaEdge yogaEdge, TempoUnit tempoUnit) {
        if (tempoUnit.LIZIZ == TempoUnit.Unit.PERCENTAGE) {
            yogaNode.setPositionPercent(yogaEdge, tempoUnit.LIZ);
        } else {
            yogaNode.setPosition(yogaEdge, C1868950ycs.LIZJ(Float.valueOf(tempoUnit.LIZ)));
        }
    }

    public static final void LIZ(YogaNode yogaNode, YogaEdge yogaEdge, EvilStretchNode evilStretchNode, String str) {
        if (Intrinsics.areEqual(evilStretchNode.getStyleMap().get(str), "auto")) {
            yogaNode.setMarginAuto(yogaEdge);
            return;
        }
        TempoUnit styleWithUnit = evilStretchNode.getStyleWithUnit(str);
        if (styleWithUnit == null) {
            return;
        }
        if (styleWithUnit.LIZIZ == TempoUnit.Unit.PERCENTAGE) {
            yogaNode.setMarginPercent(yogaEdge, styleWithUnit.LIZ);
        } else {
            yogaNode.setMargin(yogaEdge, C1868950ycs.LIZJ(Float.valueOf(styleWithUnit.LIZ)));
        }
    }
}
