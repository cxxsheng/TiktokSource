package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

@ABKey("aweme_request_hpack_optimization_v2")
/* renamed from: X.01oc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C489101oc {
    public static Regex LIZ;

    static {
        String stringValue = ABManager.getInstance().getStringValue(true, "aweme_request_hpack_optimization_v2", 31744, "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = new Regex(stringValue);
    }
}
