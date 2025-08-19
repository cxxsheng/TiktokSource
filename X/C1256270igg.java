package X;

import com.bytedance.ies.android.rifle.initializer.RifleBuilder;
import com.bytedance.ies.android.rifle.initializer.depend.global.IGlobalOfflineDepend;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0igg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256270igg {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final C1256240igd LIZIZ;
    public static final C1256270igg LIZJ;

    public final RifleBuilder LIZIZ() {
        C1256240igd c1256240igd = LIZIZ;
        KProperty[] kPropertyArr = LIZ;
        return c1256240igd.LIZ();
    }

    public final IGlobalOfflineDepend LIZ() {
        return LIZIZ().LIZ;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1256270igg.class), "rifleBuilder", "getRifleBuilder()Lcom/bytedance/ies/android/rifle/initializer/RifleBuilder;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZJ = new C1256270igg();
        LIZIZ = new C1256240igd();
    }
}
