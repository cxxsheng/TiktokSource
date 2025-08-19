package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.16yc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20992316yc {
    public static final C20992316yc LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;

    public final int LIZ() {
        return ((Number) LJ.getValue(this, LIZIZ[2])).intValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20992316yc.class, "revSpatialAudioListenerPositionConfig", "getRevSpatialAudioListenerPositionConfig()Lcom/bytedance/android/livesdk/config/RevSpatialAudioListenerPositionConfig;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20992316yc.class, "revSpatialAudioSpeakPositionConfig", "getRevSpatialAudioSpeakPositionConfig()Lcom/bytedance/android/livesdk/config/RevSpatialAudioSpeakPositionConfig;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20992316yc.class, "revSpatialAudioPositionInterval", "getRevSpatialAudioPositionInterval()I", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C20992316yc.class, "liveSpatialAudioEnableTypeInRevenueLink", "getLiveSpatialAudioEnableTypeInRevenueLink()I", 0);
        Reflection.property1(propertyReference1Impl4);
        KProperty<?>[] kPropertyArr = {propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        LIZIZ = kPropertyArr;
        LIZ = new C20992316yc();
        C0Q60 c0q60 = new C0Q60("rev_spatial_audio_listener_position_config", new C0PPC(), TypesJVMKt.getJavaType(Reflection.typeOf(C0PPC.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("rev_spatial_audio_speak_position_config", new C20993216yl(), TypesJVMKt.getJavaType(Reflection.typeOf(C20993216yl.class)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        Class cls = Integer.TYPE;
        C0Q60 c0q603 = new C0Q60("rev_spatial_audio_position_interval", 100, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_spatial_audio_enable_type_in_revenue_link", 1, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
    }
}
