package X;

import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17HW, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17HW {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;
    public static final Preference LIZJ;
    public static final Preference LIZLLL;
    public static final Preference LJ;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C17HW.class, "LIVE_JOIN_FANS_CLUB_INCENTIVE_ANIM", "getLIVE_JOIN_FANS_CLUB_INCENTIVE_ANIM()Ljava/util/HashMap;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(C17HW.class, "FANS_CLUB_GUIDE_LAST_DATE", "getFANS_CLUB_GUIDE_LAST_DATE()J", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl2);
        MutablePropertyReference0Impl mutablePropertyReference0Impl3 = new MutablePropertyReference0Impl(C17HW.class, "FANS_CLUB_GUIDE_ANCHOR_LIST", "getFANS_CLUB_GUIDE_ANCHOR_LIST()Ljava/util/List;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl3);
        MutablePropertyReference0Impl mutablePropertyReference0Impl4 = new MutablePropertyReference0Impl(C17HW.class, "LIVE_FANS_GROUP_PANEL_HAS_OPENED_UID", "getLIVE_FANS_GROUP_PANEL_HAS_OPENED_UID()Ljava/util/List;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl4);
        LIZ = new KProperty[]{mutablePropertyReference0Impl, mutablePropertyReference0Impl2, mutablePropertyReference0Impl3, mutablePropertyReference0Impl4};
        HashMap map = new HashMap();
        InterfaceC21060617Mz factory = SpongePreferenceManager.getFactory();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        LIZIZ = factory.LIZ("live_join_fans_club_incentive_anim", map, TypesJVMKt.getJavaType(Reflection.typeOf(HashMap.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)))));
        LIZJ = SpongePreferenceManager.getFactory().LIZ("fans_club_guide_last_date", 0L, TypesJVMKt.getJavaType(Reflection.typeOf(Long.TYPE)));
        LIZLLL = SpongePreferenceManager.getFactory().LIZ("fans_club_guide_anchor_list", new ArrayList(), TypesJVMKt.getJavaType(Reflection.mutableCollectionType(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(String.class))))));
        LJ = SpongePreferenceManager.getFactory().LIZ("live_fans_group_panel_has_opened_uid", new ArrayList(), TypesJVMKt.getJavaType(Reflection.mutableCollectionType(Reflection.typeOf(List.class, companion.invariant(Reflection.typeOf(String.class))))));
    }
}
