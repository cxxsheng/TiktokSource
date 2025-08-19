package X;

import com.bytedance.android.xrsdk.api.ApiServiceProxy;
import com.bytedance.android.xrsdk.api.host.IXrWsAbilityService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xQS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1822810xQS<METHOD> {
    public static boolean LIZIZ() {
        return ApiServiceProxy.LIZ().isBOEEnable();
    }

    public static List LIZ() {
        Object value = ApiServiceProxy.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((IXrWsAbilityService) value).LIZ();
    }
}
