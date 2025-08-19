package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;

@ABKey("photo_search_new_entrance")
/* renamed from: X.0gHx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164060gHx {
    public static final Set<String> LIZ;
    public static final List<String> LIZIZ;
    public static final C319710CYk LIZJ;

    static {
        Set<String> setEmptySet = SetsKt__SetsKt.emptySet();
        LIZ = setEmptySet;
        LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"search_order_center_ecom_brand_channel", "ecom_mix_manjian_page", "ecom_video_product_inner"});
        C319710CYk c319710CYk = new C319710CYk(0, "拍照搜同款", null, setEmptySet);
        C319710CYk c319710CYk2 = (C319710CYk) ABManager.getInstance().getValueSafely(true, "photo_search_new_entrance", 31744, C319710CYk.class, c319710CYk);
        if (c319710CYk2 != null) {
            c319710CYk = c319710CYk2;
        }
        LIZJ = c319710CYk;
    }
}
