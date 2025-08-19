package com.bytedance.android.live.ai.impl.recognition.asr.engine;

import X.C2359291HGy;
import X.C940270aT0;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.bytedance.speech.speechengine.SpeechEngineGenerator;
import java.util.HashMap;

/* loaded from: classes16.dex */
public final class AsrEngine {
    public SpeechEngine LIZ;
    public final AsrMode LIZIZ;

    public enum AsrMode {
        FILE,
        STREAM,
        RECORD
    }

    public final void LIZ() {
        this.LIZ.sendDirective(1001, "");
    }

    public AsrEngine(C940270aT0 c940270aT0) {
        String str = c940270aT0.LJ;
        AsrMode asrMode = c940270aT0.LJFF;
        this.LIZIZ = asrMode;
        int i = c940270aT0.LIZJ;
        boolean z = c940270aT0.LJI;
        int i2 = c940270aT0.LJII;
        int i3 = c940270aT0.LJIIIIZZ;
        boolean z2 = c940270aT0.LIZLLL;
        int i4 = c940270aT0.LIZ;
        boolean z3 = c940270aT0.LIZIZ;
        SpeechEngine speechEngineGenerator = SpeechEngineGenerator.getInstance();
        this.LIZ = speechEngineGenerator;
        speechEngineGenerator.createEngine();
        if (z) {
            this.LIZ.setOptionString("log_level", "TRACE");
        } else {
            this.LIZ.setOptionString("log_level", "INFO");
        }
        if (z && !TextUtils.isEmpty(null)) {
            this.LIZ.setOptionString("debug_path", null);
        }
        SpeechEngine speechEngine = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("");
        speechEngine.setOptionString("appid", StringBuilderCache.release(sb));
        this.LIZ.setOptionString("engine_name", "asr");
        this.LIZ.setOptionInt("asr_work_mode", 2048);
        if (!TextUtils.isEmpty(str)) {
            this.LIZ.setOptionString("asr_off_resource_path", str);
        }
        this.LIZ.setOptionBoolean("asr_show_volume", z3);
        if (z && !TextUtils.isEmpty(null)) {
            this.LIZ.setOptionString("asr_rec_path", null);
        }
        this.LIZ.setOptionBoolean("asr_show_language", true);
        this.LIZ.setOptionBoolean("asr_auto_stop", false);
        this.LIZ.setOptionBoolean("asr_show_utterances", true);
        this.LIZ.setOptionInt("sample_rate", i3);
        if (z2) {
            this.LIZ.setOptionBoolean("enable_resampler", true);
        }
        this.LIZ.setOptionInt("custom_sample_rate", i2);
        this.LIZ.setOptionInt("channel", 1);
        this.LIZ.setOptionInt("custom_channel", i4);
        if (asrMode == AsrMode.STREAM) {
            this.LIZ.setOptionString("recorder_data_source_type", "Stream");
        } else if (asrMode == AsrMode.RECORD) {
            this.LIZ.setOptionString("recorder_data_source_type", "Recorder");
        }
        this.LIZ.setOptionBoolean("use_alog", false);
        int iInitEngine = this.LIZ.initEngine();
        if (iInitEngine != 0) {
            HashMap map = new HashMap();
            map.put("code", String.valueOf(iInitEngine));
            C2359291HGy.LIZLLL().sendLog("asr_engine_init_state", map, new Object[0]);
        } else {
            HashMap map2 = new HashMap();
            map2.put("code", String.valueOf(iInitEngine));
            C2359291HGy.LIZLLL().sendLog("asr_engine_init_state", map2, new Object[0]);
        }
    }
}
