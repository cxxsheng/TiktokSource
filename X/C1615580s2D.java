package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0s2D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615580s2D {
    public static final C1615580s2D LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final C1615590s2E LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1615580s2D.class, "layoutOptConfig", "getLayoutOptConfig()Lcom/bytedance/android/live/revlink/impl/settings/opt/model/RevLinkAnimOptConfig;", 0);
        Reflection.property1(propertyReference1Impl);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl};
        LIZIZ = kPropertyArr;
        C1615580s2D c1615580s2D = new C1615580s2D();
        LIZ = c1615580s2D;
        C0Q60 c0q60 = new C0Q60("revlink_anim_opt_config", new C1615590s2E(), TypesJVMKt.getJavaType(Reflection.typeOf(C1615590s2E.class)), false);
        ReadOnlyProperty readOnlyPropertyLIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        LIZJ = readOnlyPropertyLIZ;
        LIZLLL = (C1615590s2E) readOnlyPropertyLIZ.getValue(c1615580s2D, kPropertyArr[0]);
    }
}
