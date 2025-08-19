package X;

import com.bytedance.android.live.core.backend.BackendSwitchConfig;
import com.bytedance.android.livesdk.config.LiveLinkCameraBackUpConfig;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0Q6Z, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q6Z {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final ReadOnlyProperty LJI;
    public static final ReadOnlyProperty LJII;
    public static final ReadOnlyProperty LJIIIIZZ;
    public static final ReadOnlyProperty LJIIIZ;

    public static final LiveLinkCameraBackUpConfig LIZJ() {
        return (LiveLinkCameraBackUpConfig) LIZJ.getValue(null, LIZ[1]);
    }

    public static final boolean LIZ() {
        return ((Boolean) LIZLLL.getValue(null, LIZ[2])).booleanValue();
    }

    public static final boolean LIZIZ() {
        return ((Boolean) LJFF.getValue(null, LIZ[4])).booleanValue();
    }

    public static final boolean LIZLLL() {
        return ((Boolean) LJIIIIZZ.getValue(null, LIZ[7])).booleanValue();
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C0Q6Z.class, "LIVE_AUDIENCE_DEVICE_OVERALL_SCORE", "getLIVE_AUDIENCE_DEVICE_OVERALL_SCORE()F", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C0Q6Z.class, "LIVE_LINK_CAMERA_BACKUP_SWITCH", "getLIVE_LINK_CAMERA_BACKUP_SWITCH()Lcom/bytedance/android/livesdk/config/LiveLinkCameraBackUpConfig;", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C0Q6Z.class, "INETRACT_GUEST_FRAME_OPT", "getINETRACT_GUEST_FRAME_OPT()Z", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C0Q6Z.class, "LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH", "getLIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH()I", 1);
        Reflection.property0(propertyReference0Impl4);
        PropertyReference0Impl propertyReference0Impl5 = new PropertyReference0Impl(C0Q6Z.class, "LIVE_DYLITE_LINKMIC_OPEN", "getLIVE_DYLITE_LINKMIC_OPEN()Z", 1);
        Reflection.property0(propertyReference0Impl5);
        PropertyReference0Impl propertyReference0Impl6 = new PropertyReference0Impl(C0Q6Z.class, "LIVE_REQUEST_CAMERA_PERMISSION_BEFORE_VIDEO_LINK", "getLIVE_REQUEST_CAMERA_PERMISSION_BEFORE_VIDEO_LINK()Z", 1);
        Reflection.property0(propertyReference0Impl6);
        PropertyReference0Impl propertyReference0Impl7 = new PropertyReference0Impl(C0Q6Z.class, "INTERACT_KEEP_AUDIO_PERMISSION_WHITE_ACTIVITY", "getINTERACT_KEEP_AUDIO_PERMISSION_WHITE_ACTIVITY()[Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl7);
        PropertyReference0Impl propertyReference0Impl8 = new PropertyReference0Impl(C0Q6Z.class, "RESET_LIVE_CORE_PARAMS_LEAVE_CHANNEL", "getRESET_LIVE_CORE_PARAMS_LEAVE_CHANNEL()Z", 1);
        Reflection.property0(propertyReference0Impl8);
        PropertyReference0Impl propertyReference0Impl9 = new PropertyReference0Impl(C0Q6Z.class, "LIVE_ROOM_BACKEND_BUSINESS_SWITCH", "getLIVE_ROOM_BACKEND_BUSINESS_SWITCH()Lcom/bytedance/android/live/core/backend/BackendSwitchConfig;", 1);
        Reflection.property0(propertyReference0Impl9);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4, propertyReference0Impl5, propertyReference0Impl6, propertyReference0Impl7, propertyReference0Impl8, propertyReference0Impl9};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_device_model_overall_score", Float.valueOf(7.5f), TypesJVMKt.getJavaType(Reflection.typeOf(Float.TYPE)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("link_link_camera_backup_switch", new LiveLinkCameraBackUpConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(LiveLinkCameraBackUpConfig.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q603 = new C0Q60("interact_guest_frame_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_chat_channel_audio_downgrade_switch", 0, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_dylite_linkmic_open", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("live_request_camera_permission_before_video_link", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
        C0Q60 c0q607 = new C0Q60("interact_keep_audio_permisson_white_activity", new String[]{"CloudGameActivity", "PortraitCloudGameActivity"}, TypesJVMKt.getJavaType(Reflection.typeOf(String[].class, KTypeProjection.Companion.invariant(Reflection.typeOf(String.class)))), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q607.LIZ, c0q607.LIZIZ, c0q607.LIZJ, c0q607.LIZLLL, kPropertyArr[6]);
        C0Q60 c0q608 = new C0Q60("live_core_reset_params_leave_channel", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJIIIIZZ = UltraSettingsManager.LIZ().LIZ(c0q608.LIZ, c0q608.LIZIZ, c0q608.LIZJ, c0q608.LIZLLL, kPropertyArr[7]);
        C0Q60 c0q609 = new C0Q60("live_room_backend_business_switch", new BackendSwitchConfig(), TypesJVMKt.getJavaType(Reflection.typeOf(BackendSwitchConfig.class)), false);
        LJIIIZ = UltraSettingsManager.LIZ().LIZ(c0q609.LIZ, c0q609.LIZIZ, c0q609.LIZJ, c0q609.LIZLLL, kPropertyArr[8]);
    }
}
