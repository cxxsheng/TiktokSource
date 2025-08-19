package X;

import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dog, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C354710Dog {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(InterfaceC355980Dqj platformContainerDelegate, Map params, Function2 callback) {
        Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainerDelegate");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1146150fp4.LIZ(platformContainerDelegate.getContainerContext(), ECHybridGsonUtilKt.toJSONObject(params), callback);
    }

    public static void LIZ(String type, String desc, int i) {
        long jCurrentTimeMillis;
        if ((i & 2) != 0) {
            desc = "";
        }
        if ((i & 4) != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(desc, "desc");
        TTCJPayUtils.Companion.getInstance().externalBizReport(type, "ecommerce_pay_desk", jCurrentTimeMillis, "", null);
    }
}
