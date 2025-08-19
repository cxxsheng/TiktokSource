package X;

import com.GlobalProxyLancet;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0wpd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1799980wpd {
    public boolean LIZ;
    public boolean LJ;
    public boolean LJFF;
    public int LIZIZ = 10;
    public int LIZJ = 10;
    public boolean LIZLLL = true;
    public int LJI = 2;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SettingsHolder{TAG='SettingsHolder', isSupportRecord=");
        sb.append(this.LIZ);
        sb.append(", mVideoFrameBufferLimit=");
        sb.append(this.LIZIZ);
        sb.append(", mAudioInputBufferLimit=");
        sb.append(this.LIZJ);
        sb.append(", mUnConsumeAudioFrameSampleCount=");
        sb.append(this.LJI);
        sb.append(", isOpenAudio=");
        sb.append(this.LIZLLL);
        sb.append(", isOpenPeriodLog=");
        sb.append(this.LJ);
        sb.append(", isOpenAllDebugLog=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("recorder_applicable_config");
        if (jSONObjectOptJSONObject != null) {
            this.LIZ = jSONObjectOptJSONObject.optBoolean("is_support_record", false);
            this.LIZIZ = jSONObjectOptJSONObject.optInt("video_frame_buffer_limit", 10);
            this.LIZJ = jSONObjectOptJSONObject.optInt("audio_encode_input_buffer_limit", 10);
            this.LJI = jSONObjectOptJSONObject.optInt("un_consume_audio_frame_sample_count", 2);
            this.LIZLLL = jSONObjectOptJSONObject.optBoolean("is_open_audio", true);
            this.LJ = jSONObjectOptJSONObject.optBoolean("is_open_period_log", false);
            this.LJFF = jSONObjectOptJSONObject.optBoolean("is_open_all_debug_log", false);
        }
        if (RecorderLog.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resolveSettings: settings = [ ");
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            sb.append(" ] , SettingsHolder = [ ");
            sb.append(toString());
            sb.append(" ]");
            RecorderLog.LIZ("SettingsHolder", StringBuilderCache.release(sb));
        }
    }
}
