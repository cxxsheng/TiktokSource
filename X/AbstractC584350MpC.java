package X;

import android.content.Context;
import com.bytedance.android.shopping.api.mall.IECMallHostService;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ECMallHostService;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MpC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC584350MpC extends C0NAW<String> {
    public static Map LIZLLL(Context context) {
        Map<String, Object> mapLJII;
        Intrinsics.checkNotNullParameter(context, "context");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("setEnablePendingJsTask", Boolean.TRUE));
        IECMallHostService iECMallHostServiceLJIIIZ = ECMallHostService.LJIIIZ();
        if (iECMallHostServiceLJIIIZ != null && (mapLJII = iECMallHostServiceLJIIIZ.LJII(context)) != null) {
            mapMutableMapOf.putAll(mapLJII);
        }
        return mapMutableMapOf;
    }
}
