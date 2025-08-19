package X;

import com.bytedance.lynx.hybrid.HybridEnvironment;
import kotlin.Lazy;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0qf8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562830qf8 {
    public static final /* synthetic */ KProperty[] LIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1562830qf8.class), "instance", "getInstance()Lcom/bytedance/lynx/hybrid/HybridEnvironment;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
    }

    public static HybridEnvironment LIZ() {
        Lazy lazy = HybridEnvironment.LJFF;
        KProperty[] kPropertyArr = LIZ;
        return (HybridEnvironment) lazy.getValue();
    }
}
