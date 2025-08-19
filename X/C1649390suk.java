package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import kotlin.Pair;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0suk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649390suk {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final Preference LIZIZ;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(C1649390suk.class, "groupLiveCompetitionListSelectedUser", "getGroupLiveCompetitionListSelectedUser()Lkotlin/Pair;", 1);
        Reflection.mutableProperty0(mutablePropertyReference0Impl);
        LIZ = new KProperty[]{mutablePropertyReference0Impl};
        Pair pair = new Pair("", C21248617yr.LIZLLL(IBaseUser.class));
        InterfaceC21060617Mz factory = SpongePreferenceManager.getFactory();
        KTypeProjection.Companion companion = KTypeProjection.Companion;
        LIZIZ = factory.LIZ("live_gift_group_live_competition_list_selected_user", pair, TypesJVMKt.getJavaType(Reflection.typeOf(Pair.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(IBaseUser.class)))));
    }
}
