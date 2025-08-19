package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293250BUq {
    @JvmStatic
    public static C293270BUs LIZ(C0BUS dialog, DataCenter dataCenter) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C293270BUs c293270BUs = new C293270BUs();
        c293270BUs.c = dialog;
        c293270BUs.l = dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            bool.booleanValue();
        }
        return c293270BUs;
    }
}
