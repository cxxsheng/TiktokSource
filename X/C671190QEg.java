package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QEg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671190QEg {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C671190QEg.class, "FIX_BUBBLE_USE_PLAIN_TEXT_ONLY_FOR_LOCAL", "getFIX_BUBBLE_USE_PLAIN_TEXT_ONLY_FOR_LOCAL()Z", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C671190QEg.class, "FIX_BUBBLE_COMPACT_SCHEMA_AND_ARROW", "getFIX_BUBBLE_COMPACT_SCHEMA_AND_ARROW()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2};
        LIZ = kPropertyArr;
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_fix_bubble_use_plain_text_only_for_local", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("fix_bubble_compact_schema_and_arrow", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
    }
}
