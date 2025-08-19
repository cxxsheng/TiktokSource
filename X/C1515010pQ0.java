package X;

import com.bytedance.ies.android.rifle.settings.RifleAdSettingManager;
import kotlin.Lazy;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0pQ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515010pQ0 {
    public static final /* synthetic */ KProperty[] LIZ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1515010pQ0.class), "settingsDepend", "getSettingsDepend()Lcom/bytedance/ies/android/rifle/initializer/depend/global/ISettingDepend;");
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1515010pQ0.class), "instance", "getInstance()Lcom/bytedance/ies/android/rifle/settings/RifleAdSettingManager;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{mutablePropertyReference1Impl, propertyReference1Impl};
    }

    public static RifleAdSettingManager LIZ() {
        Lazy lazy = RifleAdSettingManager.LIZJ;
        KProperty[] kPropertyArr = LIZ;
        return (RifleAdSettingManager) lazy.getValue();
    }
}
