package com.bytedance.android.ec.core.imagex;

import X.C0OL1;
import X.C1886280z4p;
import com.facebook.imagepipeline.request.ImageRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0000200_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECImageTrackHandlerKt {
    public static final void LIZ(C1886280z4p c1886280z4p, ImageRequest imageRequest, Function1<? super C0OL1, Unit> function1) {
        int iHashCode;
        if (imageRequest != null) {
            iHashCode = imageRequest.hashCode();
        } else {
            iHashCode = 0;
        }
        String strValueOf = String.valueOf(iHashCode);
        C0OL1 c0ol1 = c1886280z4p.LJIL.get(strValueOf);
        if (c0ol1 == null) {
            c0ol1 = new C0OL1(0);
            c1886280z4p.LJIL.put(strValueOf, c0ol1);
        }
        function1.invoke(c0ol1);
    }

    public static final void LIZIZ(C1886280z4p c1886280z4p, ImageRequest imageRequest, JSONObject jSONObject) {
        Object objOpt;
        Number number;
        long jLongValue;
        Number number2;
        Intrinsics.checkNotNullParameter(c1886280z4p, "<this>");
        ImageExperiments.LIZ.getClass();
        if (!((Boolean) ImageExperiments.LJ.getValue()).booleanValue()) {
            return;
        }
        Object objOpt2 = null;
        if (jSONObject != null) {
            objOpt = jSONObject.opt("duration");
        } else {
            objOpt = null;
        }
        if (objOpt instanceof Number) {
            number = (Number) objOpt;
        } else {
            number = null;
        }
        if (number != null) {
            jLongValue = number.longValue();
        } else {
            jLongValue = -1;
        }
        if (jSONObject != null) {
            objOpt2 = jSONObject.opt("timestamp");
        }
        if ((objOpt2 instanceof Number) && (number2 = (Number) objOpt2) != null) {
            long jLongValue2 = number2.longValue();
            if (jLongValue2 >= 0 && jLongValue >= 0) {
                LIZ(c1886280z4p, imageRequest, new ALambdaS0S0000200_14(jLongValue, jLongValue2, 0));
            }
        }
    }
}
