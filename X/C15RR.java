package X;

import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.commentv3.action.ActionType;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15RR, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15RR {
    public static SlcCommonAction LIZ(Map incomeData) {
        Intrinsics.checkNotNullParameter(incomeData, "incomeData");
        return new SlcCommonAction(ActionType.STORE_UPDATE.getType(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("incoming_data", incomeData)));
    }
}
