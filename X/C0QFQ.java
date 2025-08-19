package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QFQ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QFQ {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;

    public static final C1E4O LIZ() {
        return (C1E4O) LIZIZ.getValue(null, LIZ[0]);
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C0QFQ.class, "giftASRConfig", "getGiftASRConfig()Lcom/bytedance/android/livesdk/asr/model/GiftASRConfig;", 1);
        Reflection.property0(propertyReference0Impl);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_gift_asr_manager_config", new C1E4O(), TypesJVMKt.getJavaType(Reflection.typeOf(C1E4O.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
    }
}
