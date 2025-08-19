package X;

import com.bytedance.android.shopping.sku.common.utils.SkuCommonTaskUtilsKt$newSkuTask$1;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ddb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347840Ddb {
    public static final void LIZIZ(List<? extends AbstractC347910Ddi> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ((AbstractC347910Ddi) obj).LIZ = (AbstractC347910Ddi) CollectionsKt___CollectionsKt.getOrNull(list, i2);
            i = i2;
        }
        AbstractC347910Ddi abstractC347910Ddi = (AbstractC347910Ddi) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (abstractC347910Ddi != null) {
            abstractC347910Ddi.LIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.android.shopping.sku.common.utils.SkuCommonTaskUtilsKt$newSkuTask$1] */
    public static final SkuCommonTaskUtilsKt$newSkuTask$1 LIZ(final String taskName, final Function1 action) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(action, "action");
        return new AbstractC347910Ddi() { // from class: com.bytedance.android.shopping.sku.common.utils.SkuCommonTaskUtilsKt$newSkuTask$1
            @Override // X.AbstractC347910Ddi
            public final void LIZ() {
                Lazy lazy = SkuCommonLog.LIZ;
                SkuCommonLog.LIZ("SkuBaseTask", new ALambdaS105S1000000_7(taskName, 79));
                action.invoke(this.LIZ);
            }
        };
    }
}
