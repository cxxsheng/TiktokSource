package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("ec_search_middle_prefetch_config")
/* renamed from: X.0gPF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168580gPF {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"search_order_center_ecom_brand_channel", "search_order_center_supermarket_retail_mall", "search_order_center_supermarket_pop_mall"});
    public static final List<String> LIZIZ = CollectionsKt__CollectionsJVMKt.listOf("search_order_center");
    public static final List<String> LIZJ = CollectionsKt__CollectionsJVMKt.listOf("search_order_center");
    public static final C8163030s LIZLLL = (C8163030s) SettingsManager.getInstance().getValueSafely("ec_search_middle_prefetch_config", C8163030s.class, null);
}
