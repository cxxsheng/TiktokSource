package X;

import com.bytedance.ies.android.rifle.settings.RifleSettingManager;
import kotlin.Lazy;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0HjH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453280HjH {
    public static final /* synthetic */ KProperty[] LIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C453280HjH.class), "instance", "getInstance()Lcom/bytedance/ies/android/rifle/settings/RifleSettingManager;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
    }

    public static RifleSettingManager LIZ() {
        Lazy lazy = RifleSettingManager.LIZIZ;
        KProperty[] kPropertyArr = LIZ;
        return (RifleSettingManager) lazy.getValue();
    }
}
