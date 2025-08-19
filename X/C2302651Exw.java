package X;

import com.bytedance.android.bcm.impl.paramcheck.checker.BcmCheckErrorType;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.1Exw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302651Exw {
    public static final C2302611Exs LIZ(String str, BcmCheckErrorType bcmCheckErrorType, Object obj, Object obj2) {
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("param_name", str), TuplesKt.to(PushMessageHelper.ERROR_TYPE, bcmCheckErrorType.getValue()));
        if (obj != null) {
            mapMutableMapOf.put("expect_value", obj);
        }
        if (obj2 != null) {
            mapMutableMapOf.put("actual_value", obj2);
        }
        return new C2302611Exs(str, bcmCheckErrorType, mapMutableMapOf);
    }
}
