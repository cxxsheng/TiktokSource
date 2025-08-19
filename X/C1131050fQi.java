package X;

import com.ss.android.ugc.aweme.rewarded_ad.pendant.ShoppingPendantManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0fQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131050fQi {
    @JvmStatic
    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @JvmStatic
    public static ShoppingPendantManager LIZ() {
        if (ShoppingPendantManager.k == null) {
            synchronized (Reflection.getOrCreateKotlinClass(ShoppingPendantManager.class)) {
                ShoppingPendantManager.k = new ShoppingPendantManager();
            }
        }
        ShoppingPendantManager shoppingPendantManager = ShoppingPendantManager.k;
        Intrinsics.checkNotNull(shoppingPendantManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.rewarded_ad.pendant.ShoppingPendantManager");
        return shoppingPendantManager;
    }
}
