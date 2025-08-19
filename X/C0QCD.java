package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QCD, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QCD {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;

    public static final C01KK LIZ() {
        return (C01KK) LIZIZ.getValue(null, LIZ[0]);
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C0QCD.class, "anchorPostEffectDurationConfig", "getAnchorPostEffectDurationConfig()Lcom/bytedance/android/livesdk/gift/platform/business/anchor/model/AnchorTrayPostEffectConfig;", 1);
        Reflection.property0(propertyReference0Impl);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_gift_anchor_post_effect_config", new C01KK(), TypesJVMKt.getJavaType(Reflection.typeOf(C01KK.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
    }
}
