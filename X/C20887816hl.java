package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.16hl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20887816hl {
    public static final C20887816hl LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;

    public final String LIZ() {
        return (String) LIZJ.getValue(this, LIZIZ[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20887816hl.class, "livePkPrivacyHint", "getLivePkPrivacyHint()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20887816hl.class, "livePkRuleUrl", "getLivePkRuleUrl()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20887816hl.class, "anchorBluetoothPermission", "getAnchorBluetoothPermission()Z", 0);
        Reflection.property1(propertyReference1Impl3);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        LIZIZ = kPropertyArr;
        LIZ = new C20887816hl();
        C0Q60 c0q60 = new C0Q60("live_pk_privacy_hint", "私密账号在%s时，对方观众可看到你的直播内容", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_pk_rule_url_android", "", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("anchor_bluetooth_permission", Boolean.valueOf(C1641000shD.LIZ()), TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
    }
}
