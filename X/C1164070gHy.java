package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

@ABKey("photo_search_conf")
/* renamed from: X.0gHy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164070gHy {
    public static final Set<String> LIZ;
    public static final C319710CYk LIZIZ;

    static {
        Set<String> of = SetsKt__SetsKt.setOf((Object[]) new String[]{"search_order_center", "search_product_detail"});
        LIZ = of;
        C319710CYk c319710CYk = new C319710CYk(1, "拍照搜同款商品", "去试试", of);
        C319710CYk c319710CYk2 = (C319710CYk) ABManager.getInstance().getValueSafely(true, "photo_search_conf", 31744, C319710CYk.class, c319710CYk);
        if (c319710CYk2 != null) {
            c319710CYk = c319710CYk2;
        }
        LIZIZ = c319710CYk;
    }
}
