package X;

import android.view.View;
import com.GlobalProxyLancet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0aZZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944340aZZ {
    public static final void LIZ(View view, int[] inOutLocation) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(inOutLocation, "inOutLocation");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, inOutLocation);
        float[] fArr = new float[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view).mapPoints(fArr);
        inOutLocation[0] = inOutLocation[0] - MathKt__MathJVMKt.roundToInt(fArr[0]);
        inOutLocation[1] = inOutLocation[1] - MathKt__MathJVMKt.roundToInt(fArr[1]);
    }

    public static final Long LIZIZ(String key, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (obj != null) {
            if (Intrinsics.areEqual(obj, LongCompanionObject.INSTANCE)) {
                return (Long) obj;
            }
            if (Intrinsics.areEqual(obj, StringCompanionObject.INSTANCE)) {
                return Long.valueOf(((Long) obj).longValue());
            }
            return null;
        }
        return null;
    }
}
