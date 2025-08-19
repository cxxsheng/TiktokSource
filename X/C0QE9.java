package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QE9, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QE9 {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final ReadOnlyProperty LJI;
    public static final ReadOnlyProperty LJII;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C0QE9.class, "LIVE_FORMAT_VOICE_CHAT_RULE_URL", "getLIVE_FORMAT_VOICE_CHAT_RULE_URL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C0QE9.class, "LIVE_FORMAT_VOICE_CHAT_RTC_CONFIG", "getLIVE_FORMAT_VOICE_CHAT_RTC_CONFIG()Lcom/bytedance/android/live/profit/format/voicechat/config/VoiceChatRTCConfig;", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C0QE9.class, "LIVE_FORMAT_VOICE_CHAT_TIMEOUT_INTERVAL", "getLIVE_FORMAT_VOICE_CHAT_TIMEOUT_INTERVAL()J", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C0QE9.class, "LIVE_FORMAT_VOICE_CHAT_ANIM_DELAY", "getLIVE_FORMAT_VOICE_CHAT_ANIM_DELAY()J", 1);
        Reflection.property0(propertyReference0Impl4);
        PropertyReference0Impl propertyReference0Impl5 = new PropertyReference0Impl(C0QE9.class, "LIVE_FORMAT_VOICE_CHAT_USE_PB", "getLIVE_FORMAT_VOICE_CHAT_USE_PB()Z", 1);
        Reflection.property0(propertyReference0Impl5);
        PropertyReference0Impl propertyReference0Impl6 = new PropertyReference0Impl(C0QE9.class, "LIVE_FORMAT_VOICE_CHAT_TRACE", "getLIVE_FORMAT_VOICE_CHAT_TRACE()Z", 1);
        Reflection.property0(propertyReference0Impl6);
        PropertyReference0Impl propertyReference0Impl7 = new PropertyReference0Impl(C0QE9.class, "LIVE_FORMAT_VOICE_CHAT_THINK_DURATION", "getLIVE_FORMAT_VOICE_CHAT_THINK_DURATION()J", 1);
        Reflection.property0(propertyReference0Impl7);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4, propertyReference0Impl5, propertyReference0Impl6, propertyReference0Impl7};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_format_voice_chat_rule_url", "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Frevenue_privileges_lynx_douyin%2Fpages%2Fai_avatar_skills_rule%2Ftemplate.js&mask_alpha=0.3&show_dim=1&gravity=bottom&type=popup&rate_height=400&horizontal_width=375", TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_format_voice_chat_rtc_config", new Object() { // from class: X.0QEA

            @SerializedName("audio_report_interval")
            public final long LIZ = 400;

            @SerializedName("no_audio_max_time")
            public final long LIZIZ = 3;
        }, TypesJVMKt.getJavaType(Reflection.typeOf(C0QEA.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        Class cls = Long.TYPE;
        C0Q60 c0q603 = new C0Q60("live_format_voice_chat_timeout_interval", 20L, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_format_voice_chat_anim_delay", 1800L, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        Boolean bool = Boolean.TRUE;
        Class cls2 = Boolean.TYPE;
        C0Q60 c0q605 = new C0Q60("live_format_voice_chat_use_pb", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("live_format_voice_chat_trace", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls2)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
        C0Q60 c0q607 = new C0Q60("live_format_voice_chat_think_duration", 1000L, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJII = UltraSettingsManager.LIZ().LIZ(c0q607.LIZ, c0q607.LIZIZ, c0q607.LIZJ, c0q607.LIZLLL, kPropertyArr[6]);
    }
}
