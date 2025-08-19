package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("fling_velocity_limit_card_black_list")
/* renamed from: X.010B, reason: invalid class name */
/* loaded from: classes.dex */
public final class C010B {

    @Group(isDefault = true, value = "默认")
    public static final ArrayList<String> LIZ;
    public static final List<String> LIZIZ;

    static {
        ArrayList<String> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("ecom_columns_goods", "general_ad", "ad_lynx_card", "double_column_ecom_goods", "ecom_live_user", "ecom_live_aggregate", "ecom_user_attach_live", "ecom_user_attach_live", "collective_live_card");
        LIZ = arrayListArrayListOf;
        LIZIZ = (List) ABManager.getInstance().getValueSafely(true, "fling_velocity_limit_card_black_list", 31744, ArrayList.class, arrayListArrayListOf);
    }
}
