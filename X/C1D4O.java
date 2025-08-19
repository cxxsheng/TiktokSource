package X;

import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.1D4O, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D4O {
    public static final C1D4O LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1024200ceN LIZJ;
    public static final C1024200ceN LIZLLL;
    public static final C1024200ceN LJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1D4O.class, "lastEnterTimeMillis", "getLastEnterTimeMillis()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1D4O.class, "lastLeaveTimeMillis", "getLastLeaveTimeMillis()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1D4O.class, "lastSocialCountTimeMillis", "getLastSocialCountTimeMillis()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        LIZ = new C1D4O();
        LIZJ = new C1024200ceN(8, "last_enter_time_mills", "FamiliarSocialCountHelper", true);
        LIZLLL = new C1024200ceN(8, "last_leave_time_mills", "FamiliarSocialCountHelper", true);
        LJ = new C1024200ceN(8, "last_social_count_time_mills", "FamiliarSocialCountHelper", true);
    }
}
