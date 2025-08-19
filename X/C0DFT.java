package X;

import com.bytedance.android.shopping.feed.enumeration.GoodPriceCardOrStripType;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DFT, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DFT {
    public static boolean LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{GoodPriceCardOrStripType.GOOD_PRICE_CARD_1.getType(), GoodPriceCardOrStripType.GOOD_PRICE_CARD_2.getType()}).contains(scene);
    }
}
