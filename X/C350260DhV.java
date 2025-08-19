package X;

import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.shopping.buynow.data.model.BuyNowOrderSchema;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DhV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350260DhV {
    public static final BuyNowOrderSchema LIZ(IOrderSchema iOrderSchema) {
        Intrinsics.checkNotNullParameter(iOrderSchema, "<this>");
        return new BuyNowOrderSchema(iOrderSchema.formatToUrl(), iOrderSchema.getEntranceInfoSceneOnly());
    }
}
