package X;

import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ch3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324500Ch3 {
    public static SlcCommonAction LIZ(String str, List list, Map incomingData) {
        Intrinsics.checkNotNullParameter(incomingData, "incomingData");
        return new SlcCommonAction("PDPSliceUpdate", MapsKt__MapsKt.mapOf(TuplesKt.to("incoming_data", incomingData), TuplesKt.to("slice_id", str), TuplesKt.to("pdp_all_slice", list)));
    }
}
