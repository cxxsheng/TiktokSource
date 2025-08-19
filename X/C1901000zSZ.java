package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.audioeffect.mob.InfiniVoiceConversionMobHelper;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zSZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901000zSZ {
    public static void LJ(int i) {
        LIZ("process_track", 1);
        LIZIZ(0, "export_duration");
        LIZIZ(0, "upload_duration");
        LIZIZ(0, "fetch_duration");
        LIZIZ(0, "download_duration");
        LIZIZ(0, "total_duration");
        LIZIZ(0, "user_opr_cancel");
        LIZ("origin_track_cache_status", 1);
        LIZ("origin_track_cache_status", 2);
        LIZ("origin_track_cache_status", 4);
        LIZ("origin_track_cache_status", 8);
        LIZ("first_audio_frame_duration", 0);
        LIZ("stream_vc_pause_time", 0);
        LIZ("is_stream_vc", i);
        LIZ("stream_vc_pause_time", 0);
        HashMap<String, String> map = InfiniVoiceConversionMobHelper.LIZJ;
        if (!map.isEmpty()) {
            CreativeMonitorExperiment.LJII("voice_conversion_effect", AFLambdaS395S0000000_37.get$arr$(BuildConfig.VERSION_CODE));
            map.clear();
        }
    }

    public static void LIZIZ(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InfiniVoiceConversionMobHelper.LIZJ.put(key, String.valueOf(i));
    }

    public static void LIZJ(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InfiniVoiceConversionMobHelper.LIZJ.put(key, String.valueOf(j));
    }

    public static void LIZLLL(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        InfiniVoiceConversionMobHelper.LIZJ.put(key, value);
    }

    public static void LIZ(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, String> map = InfiniVoiceConversionMobHelper.LIZJ;
        String str = map.get(key);
        if (str == null) {
            map.put(key, String.valueOf(i));
            return;
        }
        try {
            map.put(key, String.valueOf(Integer.parseInt(str) + i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.aud1.mob.inf58", "apar", "java/lang/Exception", ProfileManager.VERSION);
            InfiniVoiceConversionMobHelper.LIZJ.put(key, String.valueOf(i));
        }
    }
}
