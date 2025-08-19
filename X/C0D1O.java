package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D1O, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D1O {
    public static C0D1H LIZ(Map data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Object objFromJson = GsonProtectorUtils.fromJson(GsonHelper.get(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C599702Fk.LIZIZ(data)), (Class<Object>) C0D1H.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (C0D1H) objFromJson;
    }
}
