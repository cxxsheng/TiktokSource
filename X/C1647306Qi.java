package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Qi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1647306Qi {
    public static Boolean LIZ(DataCenter dataCenter) {
        C1464280o6B c1464280o6B;
        boolean z = false;
        if (C06QY.LIZ.getValue().booleanValue()) {
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            if (!((Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue() && (c1464280o6B = (C1464280o6B) dataCenter.get("data_audience_interact_game", (String) null)) != null && c1464280o6B.LJJII()) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    public static boolean LIZIZ(DataCenter dataCenter) {
        if (dataCenter == null) {
            return false;
        }
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) dataCenter.get("enter_from_effect_ad", (String) bool)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) dataCenter.get("enter_from_dou_plus", (String) bool)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return false;
        }
        return true;
    }
}
