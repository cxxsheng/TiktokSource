package X;

import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.199V, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C199V {
    public static final C199V LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C199W LIZJ;

    public final InterfaceC215339199a LIZ() {
        return LIZJ.getValue(this, LIZIZ[0]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C199V.class, "commerceEggDepend", "getCommerceEggDepend()Lcom/ss/android/ugc/aweme/commercialize/egg/depend/ICommerceEggDepend;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new C199V();
        LIZJ = new C199W();
    }
}
