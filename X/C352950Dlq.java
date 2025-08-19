package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.shopping.sku.common.data.SkuYataSpecFieldVO;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dlq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352950Dlq {
    public static final /* synthetic */ int LIZ = 0;

    public static SkuYataSpecFieldVO LIZ(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Object objFromJson = GsonProtectorUtils.fromJson(GsonHelper.get(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C599702Fk.LIZIZ(map)), (Class<Object>) SkuYataSpecFieldVO.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (SkuYataSpecFieldVO) objFromJson;
    }
}
