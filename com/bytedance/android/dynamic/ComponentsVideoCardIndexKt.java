package com.bytedance.android.dynamic;

import X.C948440agB;
import X.InterfaceC500170Jci;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS435S0000000_22;

/* loaded from: classes16.dex */
public final class ComponentsVideoCardIndexKt {
    public static final Function2<C948440agB, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> LIZ = AFLambdaS435S0000000_22.get$arr$(44);

    public static final String LIZ(Long l) {
        long value = VIDEO_TYPE.MOMENT.getValue();
        if (l != null && l.longValue() == value) {
            return "highlights";
        }
        long value2 = VIDEO_TYPE.REPLAY.getValue();
        if (l != null && l.longValue() == value2) {
            return "review";
        }
        long value3 = VIDEO_TYPE.RECREATION_MOMENT.getValue();
        if (l != null && l.longValue() == value3) {
            return "recreated_highlight";
        }
        long value4 = VIDEO_TYPE.ECOM_EXPLAIN_REPLAY.getValue();
        if (l != null && l.longValue() == value4) {
            return "explain_slice";
        }
        return "";
    }
}
