package X;

import com.bytedance.android.ec.model.response.anchorv3.PromotionProductSkuStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15PA, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15PA {
    public final List<PromotionProductSkuStruct> LIZ;

    public C15PA() {
        this(new ArrayList());
    }

    public C15PA(List<PromotionProductSkuStruct> skuInfoList) {
        Intrinsics.checkNotNullParameter(skuInfoList, "skuInfoList");
        this.LIZ = skuInfoList;
    }
}
