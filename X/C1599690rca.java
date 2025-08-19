package X;

import com.bytedance.android.live.base.model.message.ISceneConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1599690rca {
    @JvmStatic
    public static boolean LIZ(ISceneConfig iSceneConfig) {
        Intrinsics.checkNotNullParameter(iSceneConfig, "<this>");
        if (!Intrinsics.areEqual(iSceneConfig.getScene(), "ecom_advanced_order_stat_single") && !Intrinsics.areEqual(iSceneConfig.getScene(), "ecom_advanced_order_stat_group") && !Intrinsics.areEqual(iSceneConfig.getScene(), "local_life_recommend_product_card")) {
            return false;
        }
        return true;
    }
}
