package X;

import com.bytedance.android.live.revenue.common.HybridPropertyUtilsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.17Q8, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17Q8 {
    public static final C17Q8 LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C19780612Kr LIZJ;
    public static final C19780612Kr LIZLLL;
    public static final C19780612Kr LJ;
    public static final C19780612Kr LJFF;
    public static final C19780612Kr LJI;
    public static final C19780612Kr LJII;

    public final Map<String, String> LIZ() {
        return (Map) LIZLLL.getValue(this, LIZIZ[2]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C17Q8.class, "CASH_EXCHANGE_GIFT_SEND_AUTO", "getCASH_EXCHANGE_GIFT_SEND_AUTO()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C17Q8.class, "INCOME_BALANCE_VISIBLE_AUTHORITY", "getINCOME_BALANCE_VISIBLE_AUTHORITY()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C17Q8.class, "TOOLBAR_TREASURE_BOX_COUNT_DOWN", "getTOOLBAR_TREASURE_BOX_COUNT_DOWN()Ljava/util/Map;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C17Q8.class, "LIVE_INCENTIVE_EXCHANGE_DIAMOND_OPT_CACHE", "getLIVE_INCENTIVE_EXCHANGE_DIAMOND_OPT_CACHE()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C17Q8.class, "LIVE_FANSCLUB_BASE_DATA_CACHE", "getLIVE_FANSCLUB_BASE_DATA_CACHE()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C17Q8.class, "LIVE_TASK_LIST_DATA_CACHE", "getLIVE_TASK_LIST_DATA_CACHE()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(C17Q8.class, "LIVE_TASK_CENTER_DATA_CACHE", "getLIVE_TASK_CENTER_DATA_CACHE()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7};
        LIZ = new C17Q8();
        Boolean bool = Boolean.FALSE;
        C362640E3n<Boolean> c362640E3n = HybridPropertyUtilsKt.LIZJ;
        LIZJ = new C19780612Kr("cash_exchange_gift_send_auto", bool, c362640E3n);
        new C19780612Kr("income_balance_visible_authority", bool, c362640E3n);
        LIZLLL = HybridPropertyUtilsKt.LIZIZ("webcast.excitation.douyin.daily_box_task.storage_key_v2", new LinkedHashMap());
        LJ = HybridPropertyUtilsKt.LIZ("live_incentive_exchange_diamond_opt_cache", "0_0");
        LJFF = HybridPropertyUtilsKt.LIZ("live_fansclub_base_data_cache", "");
        LJI = HybridPropertyUtilsKt.LIZ("live_task_list_data_cache", "");
        LJII = HybridPropertyUtilsKt.LIZ("live_task_center_data_cache", "");
    }

    public final void LIZIZ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        LIZLLL.setValue(this, LIZIZ[2], map);
    }
}
