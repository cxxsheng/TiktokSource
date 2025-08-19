package X;

import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.common.impl.sku.model.SkuItemInfoVO;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ddd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347860Ddd {
    public static final /* synthetic */ int LIZ = 0;

    public static SkuItemInfoVO LIZ(SkuInfoVO vo, String selectSkuId) {
        Object next;
        Intrinsics.checkNotNullParameter(vo, "vo");
        Intrinsics.checkNotNullParameter(selectSkuId, "selectSkuId");
        Iterator<T> it = vo.getSkuList().values().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((SkuItemInfoVO) next).getId(), selectSkuId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (SkuItemInfoVO) next;
    }
}
