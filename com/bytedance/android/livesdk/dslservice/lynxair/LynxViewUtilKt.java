package com.bytedance.android.livesdk.dslservice.lynxair;

import X.C2323651Fqi;
import X.C950980akH;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS24S0000100_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxViewUtilKt {
    public static final void LIZ(AnnieXLynxView annieXLynxView, String str, Map<String, ? extends Object> map, int i) {
        Intrinsics.checkNotNullParameter(annieXLynxView, "<this>");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (map != null || (str != null && (map = C950980akH.LJII(str)) != null)) {
            if (i != 0) {
                if (i == 1) {
                    annieXLynxView.updateData(map);
                }
            } else {
                annieXLynxView.resetData(map);
            }
        }
        C2323651Fqi.LIZLLL.LIZLLL(new ALambdaS24S0000100_19(jCurrentTimeMillis, 1));
    }
}
