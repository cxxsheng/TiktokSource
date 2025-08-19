package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.bytedance.speech.speechengine.SpeechEngineGenerator;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E3k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279331E3k {
    public static SpeechEngine LIZ;
    public static boolean LIZIZ;

    static {
        LIZ();
    }

    public static void LIZ() {
        DeviceidManager deviceidManager = DeviceidManager.INSTANCE;
        if (deviceidManager.tryGetDeviceId() != null && !LIZIZ) {
            try {
                Context contextLJI = UiExtKt.LJI();
                String strTryGetDeviceId = deviceidManager.tryGetDeviceId();
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                SpeechEngineGenerator.initMonitor(contextLJI, strTryGetDeviceId, String.valueOf(appContextManager.getAppId()), appContextManager.getVersionName(), String.valueOf(appContextManager.getVersionCode()), "https://mon.zijieapi.com/monitor/appmonitor/v2/settings", "https://mon.zijieapi.com/monitor/collect/");
                SpeechEngine speechEngineGenerator = SpeechEngineGenerator.getInstance();
                Intrinsics.checkNotNullExpressionValue(speechEngineGenerator, "getInstance(...)");
                LIZ = speechEngineGenerator;
                SpeechEngine speechEngine = null;
                speechEngineGenerator.createEngine();
                SpeechEngine speechEngine2 = LIZ;
                if (speechEngine2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
                    speechEngine2 = null;
                }
                speechEngine2.setOptionString("appid", String.valueOf(appContextManager.getAppId()));
                SpeechEngine speechEngine3 = LIZ;
                if (speechEngine3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
                    speechEngine3 = null;
                }
                speechEngine3.setOptionString("uid", C1305620jyH.LIZIZ.getCurUserId());
                SpeechEngine speechEngine4 = LIZ;
                if (speechEngine4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
                    speechEngine4 = null;
                }
                speechEngine4.setOptionString("asr_address", "wss://speech.bytedance.com");
                SpeechEngine speechEngine5 = LIZ;
                if (speechEngine5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
                    speechEngine5 = null;
                }
                speechEngine5.setOptionString("asr_uri", "/api/v2/asr");
                SpeechEngine speechEngine6 = LIZ;
                if (speechEngine6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
                    speechEngine6 = null;
                }
                speechEngine6.setOptionString("engine_name", "asr");
                SpeechEngine speechEngine7 = LIZ;
                if (speechEngine7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
                    speechEngine7 = null;
                }
                speechEngine7.setOptionInt("channel", 1);
                SpeechEngine speechEngine8 = LIZ;
                if (speechEngine8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
                    speechEngine8 = null;
                }
                speechEngine8.setOptionString("asr_cluster", "vs_dy_juvenile");
                SpeechEngine speechEngine9 = LIZ;
                if (speechEngine9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
                    speechEngine9 = null;
                }
                speechEngine9.setOptionString("recorder_data_source_type", "Recorder");
                SpeechEngine speechEngine10 = LIZ;
                if (speechEngine10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
                    speechEngine10 = null;
                }
                speechEngine10.setOptionBoolean("enable_get_volume", false);
                SpeechEngine speechEngine11 = LIZ;
                if (speechEngine11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
                    speechEngine11 = null;
                }
                speechEngine11.setOptionBoolean("asr_auto_stop", true);
                SpeechEngine speechEngine12 = LIZ;
                if (speechEngine12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
                    speechEngine12 = null;
                }
                speechEngine12.setOptionBoolean("asr_show_punctuation", false);
                SpeechEngine speechEngine13 = LIZ;
                if (speechEngine13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
                    speechEngine13 = null;
                }
                speechEngine13.setOptionInt("asr_conn_timeout", 12000);
                SpeechEngine speechEngine14 = LIZ;
                if (speechEngine14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
                    speechEngine14 = null;
                }
                speechEngine14.setOptionInt("asr_recv_timeout", 8000);
                SpeechEngine speechEngine15 = LIZ;
                if (speechEngine15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
                    speechEngine15 = null;
                }
                speechEngine15.setOptionInt("vad_max_speech_duration", 15000);
                SpeechEngine speechEngine16 = LIZ;
                if (speechEngine16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
                    speechEngine16 = null;
                }
                speechEngine16.setOptionBoolean("recorder_disable_reuse", true);
                SpeechEngine speechEngine17 = LIZ;
                if (speechEngine17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
                    speechEngine17 = null;
                }
                speechEngine17.setOptionBoolean("enable_filter_head_silence", true);
                SpeechEngine speechEngine18 = LIZ;
                if (speechEngine18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSpeechEngine");
                } else {
                    speechEngine = speechEngine18;
                }
                if (speechEngine.initEngine() == 0) {
                    LIZIZ = true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.spe1.uti.spe20", "inmo", "java/lang/Throwable", ProfileManager.VERSION);
                throw th;
            }
        }
    }
}
