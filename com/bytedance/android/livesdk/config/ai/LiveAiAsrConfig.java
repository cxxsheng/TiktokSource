package com.bytedance.android.livesdk.config.ai;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveAiAsrConfig {

    @SerializedName("enable_feature")
    public int LIZ;

    @SerializedName("enable_dynamic_skip_task")
    public boolean LIZIZ;

    @SerializedName("recent_start_live_count_threshold")
    public int LIZLLL;

    @SerializedName("plugin_init_time")
    public int LJ;

    @SerializedName("performance_limit_enable")
    public boolean LJII;

    @SerializedName("room_extra_name")
    public final String LJIIIIZZ;

    @SerializedName("memory_avaiable_threshold")
    public final float LJIIL;

    @SerializedName("battery_threhold")
    public final float LJIILIIL;

    @SerializedName("net_quality_threhold")
    public final float LJIILJJIL;

    @SerializedName("wifi_only")
    public final boolean LJIILL;

    @SerializedName("recent_start_live_duration_threshold")
    public final int LJIJ;

    @SerializedName("model_cache_update_timer")
    public final long LJIJJ;

    @SerializedName("min_asr_plugin_version")
    public final int LJIJJLI;

    @SerializedName("asr_plugin_version_list")
    public final List<Integer> LJJ;

    @SerializedName("asr_plugin_version_black_list")
    public final List<Integer> LJJI;

    @SerializedName("min_asr_model_version")
    public final int LJJIFFI;

    @SerializedName("show_toast_enable")
    public boolean LJJII;

    @SerializedName("start_live_count_limit_enable")
    public boolean LJJIIJ;

    @SerializedName("lab_version")
    public String LJJIIJZLJL;

    @SerializedName("delete_model_enable")
    public boolean LJJIIZI;

    @SerializedName("asr_report_params_when_start_room")
    public List<String> LJJIJIIJI;

    @SerializedName("model_check_time")
    public int LJJIJIIJIL;

    @SerializedName("audio_slice_timestamp_alignment_type")
    public final int LJJJIL;

    @SerializedName("asr_engine_trace_enable")
    public final boolean LJJJJIZL;

    @SerializedName("asr_engine_resample_enable")
    public final boolean LJJJJJ;

    @SerializedName("device_performance_thresholds")
    public final Map<String, Double> LIZJ = new HashMap();

    @SerializedName("predict_enable_when_ai_ready")
    public boolean LJFF = true;

    @SerializedName("predict_delay_seconds_when_ai_ready")
    public long LJI = PageSessionHandleDelay.DEFAULT;

    @SerializedName("all_enable")
    public boolean LJIIIZ = true;

    @SerializedName("cpu_rate_threshold")
    public final float LJIIJ = -1.0f;

    @SerializedName("gpu_rate_threshold")
    public final float LJIIJJI = -1.0f;

    @SerializedName("use_id_list")
    public final List<Long> LJIILLIIL = new ArrayList();

    @SerializedName("uid_black_list")
    public final List<Long> LJIIZILJ = new ArrayList();

    @SerializedName("live_mode_list")
    public final List<String> LJIJI = new ArrayList();

    @SerializedName("max_asr_plugin_version")
    public final int LJIL = UserPublishActiveness.INVALID_VALUE;

    @SerializedName("start_live_count_record_days")
    public int LJJIII = 30;

    @SerializedName("delete_old_model_enable")
    public boolean LJJIIZ = true;

    @SerializedName("model_check_max_count")
    public int LJJIJ = 2;

    @SerializedName("audio_slice_duration")
    public final int LJJIJIL = 20000;

    @SerializedName("audio_overlap_duration")
    public final int LJJIJL = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

    @SerializedName("audio_slice_duration_stream")
    public final int LJJIJLIJ = 1000;

    @SerializedName("audio_slice_strategy")
    public final int LJJIL = 1;

    @SerializedName("asr_engine_pause")
    public final boolean LJJIZ = true;

    @SerializedName("asr_so_preload")
    public final boolean LJJJ = true;

    @SerializedName("audio_slice_timestamp_aligned")
    public final boolean LJJJI = true;

    @SerializedName("audio_slice_timestamp_aligned_threshold")
    public final float LJJJJ = 0.9f;

    @SerializedName("audio_slice_timestamp_offset_threshold")
    public final int LJJJJI = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

    @SerializedName("asr_engine_original_sample_rate")
    public final int LJJJJJL = 16000;

    @SerializedName("asr_engine_resample_rate")
    public final int LJJJJL = 16000;

    @SerializedName("asr_engine_output_volume_enable")
    public final boolean LJJJJLI = true;

    @SerializedName("asr_engine_original_channel_num")
    public final int LJJJJLL = 1;

    public final int LJ() {
        return this.LJJIJIL;
    }

    public final float LJFF() {
        return this.LJIILIIL;
    }

    public final float LJI() {
        return this.LJIIJ;
    }

    public final boolean LJII() {
        return this.LJJIIZ;
    }

    public final Map<String, Double> LJIIIIZZ() {
        return this.LIZJ;
    }

    public final boolean LJIIIZ() {
        return this.LJJJI;
    }

    public final float LJIIJ() {
        return this.LJIIJJI;
    }

    public final List<String> LJIIJJI() {
        return this.LJIJI;
    }

    public final int LJIIL() {
        return this.LJIL;
    }

    public final float LJIILIIL() {
        return this.LJIIL;
    }

    public final long LJIILJJIL() {
        return this.LJIJJ;
    }

    public final float LJIILL() {
        return this.LJIILJJIL;
    }

    public final int LJIILLIIL() {
        return this.LJJIL;
    }

    public final float LJIIZILJ() {
        return this.LJJJJ;
    }

    public final boolean LJIJ() {
        return this.LJIILL;
    }

    public final boolean enableDynamicSkip() {
        return this.LIZIZ;
    }

    public final List<Integer> getAsrPluginVersionBlackList() {
        return this.LJJI;
    }

    public final int getAudioSliceDurationStream() {
        return this.LJJIJLIJ;
    }

    public final boolean getDeleteModelEnable() {
        return this.LJJIIZI;
    }

    public final int getEngineOriginalChannelNum() {
        return this.LJJJJLL;
    }

    public final int getEngineOriginalSampleRate() {
        return this.LJJJJJL;
    }

    public final boolean getEngineOutputVolumeEnable() {
        return this.LJJJJLI;
    }

    public final boolean getEngineReSampleEnable() {
        return this.LJJJJJ;
    }

    public final int getEngineReSampleRate() {
        return this.LJJJJL;
    }

    public final String getLabVersion() {
        return this.LJJIIJZLJL;
    }

    public final int getMinAsrModelVersion() {
        return this.LJJIFFI;
    }

    public final int getMinAsrPluginVersion() {
        return this.LJIJJLI;
    }

    public final int getModelCheckMaxCount() {
        return this.LJJIJ;
    }

    public final boolean getPerformanceLimitEnable() {
        return this.LJII;
    }

    public final long getPredictDelayWhenAiReady() {
        return this.LJI;
    }

    public final boolean getPredictEnableWhenAiReady() {
        return this.LJFF;
    }

    public final boolean getShowToastEnable() {
        return this.LJJII;
    }

    public final boolean getStartLiveCountLimitEnable() {
        return this.LJJIIJ;
    }

    public final int getStartLiveCountRecordDays() {
        return this.LJJIII;
    }

    public final int getStartLiveCountThreshold() {
        return this.LIZLLL;
    }

    public final int getTimeAlignmentOffsetThreshold() {
        return this.LJJJJI;
    }

    public final int getTimeAlignmentType() {
        return this.LJJJIL;
    }

    public final List<Long> getUidBlackList() {
        return this.LJIIZILJ;
    }

    public final String LIZJ() {
        String str = this.LJIIIIZZ;
        if (str == null) {
            return "client_ai_lab";
        }
        return str;
    }

    public final boolean isPluginInitAfterSdkInit() {
        if (this.LJ == 0) {
            return true;
        }
        return false;
    }

    public final boolean isPluginInitWhenInStartLivePreview() {
        if (this.LJ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZ() {
        if (isAsrServiceEnabled() && this.LJJJ) {
            return true;
        }
        return false;
    }

    public final boolean isAsrServiceEnabled() {
        if ((this.LIZ & 2) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isAudioDecoderEnabled() {
        if ((this.LIZ & 1) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isAudioRecognizerEnabled() {
        if ((this.LIZ & 8) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isAudioSliceEnabled() {
        if ((this.LIZ & 4) != 0) {
            return true;
        }
        return false;
    }

    public final boolean isPluginInitByRecentAnchorBehavior() {
        if (this.LJ == 2) {
            return true;
        }
        return false;
    }

    public final boolean isStreamRecognizeEnabled() {
        if (this.LJJIL == 2) {
            return true;
        }
        return false;
    }

    public final List<String> LIZLLL() {
        List<String> list = this.LJJIJIIJI;
        if (list == null) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"cpu_rate", "gpu_rate", "battery_level", "battery_state_android", "memory_available_rate", "net_quality", "asr_performance_fit", "ai_engine_ready", "asr_model_fit", "asr_cpu_rate_fit", "asr_memory_available_rate_fit", "asr_battery_rate_fit", "asr_wifi_fit", "asr_net_quality_fit", "asr_gpu_rate_fit", "start_live_mode", "asr_live_mode_fit", "client_asr_enable", "client_asr_lab", "asr_model_version", "asr_plugin_version", "asr_model_version_fit", "asr_plugin_version_fit", "asr_error_msg"});
        }
        return list;
    }

    public final boolean LIZIZ(String uid) {
        List<Long> list;
        List<Long> list2;
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (!isAsrServiceEnabled() || ((!this.LJIIIZ && ((list2 = this.LJIILLIIL) == null || !list2.contains(Long.valueOf(UserIdCompat.Companion.toAwemeUserId(uid))))) || ((list = this.LJIIZILJ) != null && list.contains(Long.valueOf(UserIdCompat.Companion.toAwemeUserId(uid)))))) {
            return false;
        }
        return true;
    }
}
