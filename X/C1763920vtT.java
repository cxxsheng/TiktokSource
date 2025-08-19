package X;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VEConfigCenter;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0vtT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1763920vtT {
    public static String LIZ = "main";
    public static ConcurrentHashMap<String, Object> LIZIZ;

    public static Map<String, Object> LIZJ() {
        ConcurrentHashMap<String, Object> concurrentHashMap = LIZIZ;
        if (concurrentHashMap == null) {
            return null;
        }
        if (concurrentHashMap.containsKey("te_import_video_hw_bit_rate")) {
            LIZIZ.put("te_import_video_hw_profile", LIZ);
        }
        if (LIZIZ.containsKey("te_composition_video_encode_mode")) {
            Object obj = LIZIZ.get("te_composition_video_encode_mode");
            try {
                if (obj instanceof Integer) {
                    if (((Integer) obj).intValue() == 1) {
                        LIZLLL(new String[]{"te_composition_video_sw_preset", "te_composition_video_sw_crf", "te_composition_video_sw_maxrate", "te_composition_video_sw_gop", "te_composition_video_sw_qpoffset"});
                    } else if (((Integer) obj).intValue() == 0) {
                        LIZLLL(new String[]{"te_composition_video_hw_bit_rate", "te_composition_video_hw_profile"});
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.editorInfo.TEEditorInfo", "buildEditorInfoJson", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            LIZLLL(new String[]{"te_composition_video_hw_profile"});
        }
        if (LIZIZ.containsKey("te_record_video_frame_rate")) {
            LIZLLL(new String[]{"te_composition_video_hw_bit_rate", "te_composition_video_hw_profile", "te_composition_video_encode_mode", "te_composition_video_sw_preset", "te_composition_video_sw_crf", "te_composition_video_sw_maxrate", "te_composition_video_sw_gop"});
        }
        if (!LIZIZ.containsKey("te_record_video_frame_rate") && !LIZIZ.containsKey("ve_use_camera")) {
            LIZLLL(new String[]{"te_camera_texture_size", "te_camera_preview_size", "te_lens_adaptive_sharpen"});
        } else {
            if (!LIZIZ.containsKey("te_lens_adaptive_sharpen")) {
                LIZIZ.put("te_lens_adaptive_sharpen", 0);
            }
            if (!LIZIZ.containsKey("te_record_video_texture_hd")) {
                LIZIZ.put("te_record_video_texture_hd", 0);
            }
            LIZIZ.put("te_record_video_lanczos", Integer.valueOf(VEConfigCenter.getInstance().getValue("ve_enable_titan_opt_lanczos_screen", false).booleanValue() ? 1 : 0));
        }
        if (!LIZIZ.containsKey("te_edit_Enhance") && LIZIZ.containsKey("te_is_reencode")) {
            LIZIZ.put("te_edit_Enhance", 0);
        }
        LIZLLL(new String[]{"ve_use_camera"});
        LIZIZ.put("te_os", 1);
        ConcurrentHashMap<String, Object> concurrentHashMap2 = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Android ");
        sb.append(Build.VERSION.RELEASE);
        concurrentHashMap2.put("te_system", StringBuilderCache.release(sb));
        LIZIZ.put("te_user_device", Build.MODEL);
        LIZIZ.put("te_ve_version", "19.6.0.282");
        LIZIZ.put("te_effect_version", "1960282_sourcecode_9d7a0ae8c6d");
        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap(LIZIZ);
        ConcurrentHashMap<String, Object> concurrentHashMap4 = LIZIZ;
        if (concurrentHashMap4 != null) {
            concurrentHashMap4.clear();
        }
        return concurrentHashMap3;
    }

    public static void LIZLLL(String[] strArr) {
        if (LIZIZ != null) {
            for (String str : strArr) {
                LIZIZ.remove(str);
            }
        }
    }

    public static void LIZ(long j, String str) {
        ConcurrentHashMap<String, Object> concurrentHashMap = LIZIZ;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(str, Long.valueOf(j));
        }
    }

    public static void LIZIZ(String str, String str2) {
        ConcurrentHashMap<String, Object> concurrentHashMap = LIZIZ;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(str, str2);
            if (str.equals("te_composition_video_hw_profile")) {
                LIZ = str2;
            }
        }
    }
}
