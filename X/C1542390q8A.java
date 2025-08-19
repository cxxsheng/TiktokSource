package X;

import com.bytedance.android.sif.initializer.SifBuilder;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0q8A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542390q8A {
    public static final C1542390q8A LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static boolean LIZJ;
    public static final C1542400q8B LIZLLL;

    public final SifBuilder LIZ() {
        return LIZLLL.getValue(this, LIZIZ[0]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1542390q8A.class, "sifBuilder", "getSifBuilder()Lcom/bytedance/android/sif/initializer/SifBuilder;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new C1542390q8A();
        LIZJ = true;
        LIZLLL = new C1542400q8B();
    }
}
