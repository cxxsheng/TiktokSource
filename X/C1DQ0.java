package X;

import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.iac.iacGen.api.ShoppingApi;
import com.bytedance.iac.iacGen.impl.ShoppingImpl;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DQ0, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DQ0 {
    public static final ShoppingApi LIZ(IaC iaC) {
        ShoppingApi shoppingApiLIZ;
        Intrinsics.checkNotNullParameter(iaC, "<this>");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ShoppingApi.class, false);
        if (serviceFromMap != null) {
            shoppingApiLIZ = (ShoppingApi) serviceFromMap;
        } else {
            shoppingApiLIZ = ShoppingImpl.LIZ();
        }
        Intrinsics.checkNotNullExpressionValue(shoppingApiLIZ, "getService(...)");
        return shoppingApiLIZ;
    }
}
