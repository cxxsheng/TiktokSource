package X;

import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.1D3X, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D3X {
    public static final C1D3X LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static boolean LIZJ;
    public static final C1024190ceM LIZLLL;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1D3X.class, "numDotReachThresholdCount", "getNumDotReachThresholdCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new C1D3X();
        LIZLLL = new C1024190ceM(10, "key_familiar_cold_start_num_dot_over_threshold_count", null, true);
    }

    public final boolean LIZ() {
        C1024190ceM c1024190ceM = LIZLLL;
        KProperty<?>[] kPropertyArr = LIZIZ;
        int iLIZ = c1024190ceM.LIZ(this, kPropertyArr[0]);
        C21290018Df c21290018Df = C21290118Dg.LIZ;
        if (iLIZ <= c21290018Df.LIZLLL() && (LIZJ || c1024190ceM.LIZ(this, kPropertyArr[0]) != c21290018Df.LIZLLL())) {
            return false;
        }
        return true;
    }
}
