package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.bytedance.speech.speechengine.SpeechEngineGenerator;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMASRSetting;
import com.ss.android.ugc.aweme.im.compatible.ChatRoomKevaConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E3l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279341E3l {
    public static SpeechEngine LIZ;
    public static boolean LIZIZ;

    static {
        LIZIZ();
    }

    public static void LIZIZ() {
        String strLIZ;
        if (!LIZIZ) {
            try {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                SpeechEngineGenerator.initMonitor(platformAbility.getApplication().getApplicationContext(), platformAbility.getMobEvent().LJII(), String.valueOf(C1740710vI2.LIZ()), C1740710vI2.LJIIIIZZ(), String.valueOf(C1740710vI2.LJII()), "https://mon.zijieapi.com/monitor/appmonitor/v2/settings", "https://mon.zijieapi.com/monitor/collect/");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.au.h.spe20", "inmo", "java/lang/Throwable", ProfileManager.VERSION);
            }
            SpeechEngine speechEngineGenerator = SpeechEngineGenerator.getInstance();
            LIZ = speechEngineGenerator;
            if (speechEngineGenerator != null) {
                speechEngineGenerator.createEngine();
            }
            SpeechEngine speechEngine = LIZ;
            if (speechEngine != null) {
                speechEngine.setOptionString("appid", IMASRSetting.LIZ().LIZ());
                speechEngine.setOptionString("uid", C0FQE.LIZIZ().getUid());
                speechEngine.setOptionString("asr_address", IMASRSetting.LIZ().LIZIZ());
                speechEngine.setOptionString("asr_uri", IMASRSetting.LIZ().LJ());
                speechEngine.setOptionString("engine_name", "asr");
                speechEngine.setOptionInt("channel", 1);
                speechEngine.setOptionString("asr_cluster", IMASRSetting.LIZ().LIZJ());
                speechEngine.setOptionString("recorder_data_source_type", "Stream");
                speechEngine.setOptionBoolean("enable_get_volume", false);
                speechEngine.setOptionBoolean("asr_show_nlu_punctuation", true);
                speechEngine.setOptionInt("asr_conn_timeout", 12000);
                speechEngine.setOptionInt("asr_recv_timeout", 8000);
                speechEngine.setOptionInt("vad_max_speech_duration", 60000);
                speechEngine.setOptionBoolean("recorder_disable_reuse", true);
                speechEngine.setOptionBoolean("enable_filter_head_silence", true);
                speechEngine.setOptionBoolean("enable_resampler", true);
                speechEngine.setOptionInt("custom_sample_rate", 44100);
                speechEngine.setOptionBoolean("asr_enable_ddc", IMASRSetting.LIZ().LJI());
                speechEngine.setOptionBoolean("asr_enable_itn", true);
                ChatRoomKevaConfig.Companion.getClass();
                C1918770zvE selectASRLanguage = C20548215Lx.LIZ().getSelectASRLanguage();
                if (selectASRLanguage != null && (strLIZ = selectASRLanguage.LIZ()) != null && strLIZ.length() != 0) {
                    LIZ(strLIZ);
                } else {
                    LIZ("zh-CN");
                }
            }
            SpeechEngine speechEngine2 = LIZ;
            if (speechEngine2 != null && speechEngine2.initEngine() == 0) {
                LIZIZ = true;
            }
        }
    }

    public static void LIZ(String language) {
        SpeechEngine speechEngine;
        Intrinsics.checkNotNullParameter(language, "language");
        if (language.length() != 0 && (speechEngine = LIZ) != null) {
            speechEngine.setOptionString("asr_language", language);
        }
    }
}
