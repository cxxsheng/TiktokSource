package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VoiceConversionMobHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zSY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900990zSY {
    public static void LJFF(int i) {
        LIZ("process_track", 1);
        LIZJ(0, "export_duration");
        LIZJ(0, "upload_duration");
        LIZJ(0, "fetch_duration");
        LIZJ(0, "download_duration");
        LIZJ(0, "total_duration");
        LIZJ(0, "user_opr_cancel");
        LIZ("origin_track_cache_status", 1);
        LIZ("origin_track_cache_status", 2);
        LIZ("origin_track_cache_status", 4);
        LIZ("origin_track_cache_status", 8);
        LIZ("first_audio_frame_duration", 0);
        LIZ("is_stream_vc", i);
        LIZ("stream_vc_pause_time", 0);
        HashMap<String, String> map = VoiceConversionMobHelper.LIZJ;
        if (!map.isEmpty()) {
            CreativeMonitorExperiment.LJII("voice_conversion_effect", AFLambdaS395S0000000_37.get$arr$(105));
            map.clear();
        }
    }

    public static void LIZJ(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        VoiceConversionMobHelper.LIZJ.put(key, String.valueOf(i));
    }

    public static void LIZLLL(long j, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        VoiceConversionMobHelper.LIZJ.put(key, String.valueOf(j));
    }

    public static void LJ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        VoiceConversionMobHelper.LIZJ.put(key, value);
    }

    public static void LIZ(String key, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, String> map = VoiceConversionMobHelper.LIZJ;
        String str = map.get(key);
        if (str == null) {
            map.put(key, String.valueOf(i));
            return;
        }
        try {
            map.put(key, String.valueOf(Integer.parseInt(str) + i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.aud1.vc.voi5", "apar", "java/lang/Exception", ProfileManager.VERSION);
            VoiceConversionMobHelper.LIZJ.put(key, String.valueOf(i));
        }
    }

    public static void LIZIZ(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, String> map = VoiceConversionMobHelper.LIZJ;
        if (map.get(key) == null) {
            map.put(key, String.valueOf(j));
            return;
        }
        try {
            map.put(key, String.valueOf(Integer.parseInt(r0) + j));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.aud1.vc.voi5", "apar", "java/lang/Exception", ProfileManager.VERSION);
            VoiceConversionMobHelper.LIZJ.put(key, String.valueOf(j));
        }
    }
}
