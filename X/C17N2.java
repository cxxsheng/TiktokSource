package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17N2, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17N2 {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;
    public static final Preference LIZJ;
    public static final Preference LIZLLL;
    public static final Preference LJ;
    public static final Preference LJFF;
    public static final Preference LJI;
    public static final Preference LJII;
    public static final Preference LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    public static final int LIZ() {
        return ((Number) LIZJ.getValue(null, LIZ[1])).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean LIZIZ() {
        return ((Boolean) LJII.getValue(null, LIZ[6])).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int LIZJ() {
        return ((Number) LJI.getValue(null, LIZ[5])).intValue();
    }

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C17N2.class, "CASH_EXCHANGE_FREQUENCY_CONTROL", "getCASH_EXCHANGE_FREQUENCY_CONTROL()Ljava/util/Map;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(C17N2.class, "CASH_EXCHANGE_GIFT_SEND_SHOWN_NUMBER", "getCASH_EXCHANGE_GIFT_SEND_SHOWN_NUMBER()I", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl2);
        MutablePropertyReference0Impl mutablePropertyReference0Impl3 = new MutablePropertyReference0Impl(C17N2.class, "ROOM_WALLET_INFO_REQUEST_TIME_UID", "getROOM_WALLET_INFO_REQUEST_TIME_UID()Ljava/util/Map;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl3);
        MutablePropertyReference0Impl mutablePropertyReference0Impl4 = new MutablePropertyReference0Impl(C17N2.class, "CASH_EXCHANGE_TOOLBAR_POPUP_SHOWN", "getCASH_EXCHANGE_TOOLBAR_POPUP_SHOWN()Z", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl4);
        MutablePropertyReference0Impl mutablePropertyReference0Impl5 = new MutablePropertyReference0Impl(C17N2.class, "RECHARGE_PANEL_REAL_HEIGHT", "getRECHARGE_PANEL_REAL_HEIGHT()I", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl5);
        MutablePropertyReference0Impl mutablePropertyReference0Impl6 = new MutablePropertyReference0Impl(C17N2.class, "EXCHANGE_DIAMONDS_FOR_SEND_GIFTS_SUCCESS_TIMES", "getEXCHANGE_DIAMONDS_FOR_SEND_GIFTS_SUCCESS_TIMES()I", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl6);
        MutablePropertyReference0Impl mutablePropertyReference0Impl7 = new MutablePropertyReference0Impl(C17N2.class, "EXCHANGE_DIAMONDS_DIALOG_NO_MORE_REMIND", "getEXCHANGE_DIAMONDS_DIALOG_NO_MORE_REMIND()Z", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl7);
        MutablePropertyReference0Impl mutablePropertyReference0Impl8 = new MutablePropertyReference0Impl(C17N2.class, "LIVE_INCENTIVE_EXCHANGE_DIAMOND_CACHE", "getLIVE_INCENTIVE_EXCHANGE_DIAMOND_CACHE()Ljava/util/HashMap;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl8);
        LIZ = new KProperty[]{mutablePropertyReference0Impl, mutablePropertyReference0Impl2, mutablePropertyReference0Impl3, mutablePropertyReference0Impl4, mutablePropertyReference0Impl5, mutablePropertyReference0Impl6, mutablePropertyReference0Impl7, mutablePropertyReference0Impl8};
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        InterfaceC21060617Mz factory = SpongePreferenceManager.getFactory();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        LIZIZ = factory.LIZ("cash_exchange_frequency_control", mapEmptyMap, TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))));
        InterfaceC21060617Mz factory2 = SpongePreferenceManager.getFactory();
        Class cls = Integer.TYPE;
        LIZJ = factory2.LIZ("cash_exchange_gift_send_shown_number", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls)));
        HashMap map = new HashMap();
        InterfaceC21060617Mz factory3 = SpongePreferenceManager.getFactory();
        KTypeProjection kTypeProjectionInvariant = companion.invariant(Reflection.typeOf(String.class));
        Class cls2 = Long.TYPE;
        LIZLLL = factory3.LIZ("room_wallet_info_request_time_uid", map, TypesJVMKt.getJavaType(Reflection.typeOf(Map.class, kTypeProjectionInvariant, companion.invariant(Reflection.typeOf(cls2)))));
        Boolean bool = Boolean.FALSE;
        InterfaceC21060617Mz factory4 = SpongePreferenceManager.getFactory();
        Class cls3 = Boolean.TYPE;
        LJ = factory4.LIZ("cash_exchange_toolbar_popup_shown", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)));
        LJFF = SpongePreferenceManager.getFactory().LIZ("recharge_panel_real_height", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls)));
        LJI = SpongePreferenceManager.getFactory().LIZ("exchange_diamonds_for_send_gifts_success_times", 0, TypesJVMKt.getJavaType(Reflection.typeOf(cls)));
        LJII = SpongePreferenceManager.getFactory().LIZ("exchange_diamonds_dialog_no_more_remind", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls3)));
        LJIIIIZZ = SpongePreferenceManager.getFactory().LIZ("live_incentive_exchange_diamond_cache", new HashMap(), TypesJVMKt.getJavaType(Reflection.typeOf(HashMap.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(cls2)))));
    }

    public static final void LIZLLL(HashMap<String, Long> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        LJIIIIZZ.setValue(null, LIZ[7], map);
    }
}
