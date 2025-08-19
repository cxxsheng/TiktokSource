package X;

import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.model.PlayerApplogConfig;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0GvG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435230GvG implements InterfaceC905830ZYs {
    public static final List<String> LIZLLL = CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsKt.arrayListOf("live_sdk_version", "cdn_play_url", "open_dns_optimizer", "hit_node_optimize", "push_client_sdk_version", "push_client_platform", "codec_name", "codec_type", "hardware_decode", "cdn_name", "settings_res", "enable_hurry", "enable_ntp", "enable_media_codec_async", "enable_fast_open", "enable_mdl", "used_p2p", "p2p_loader_type", "enable_low_latency_flv", "dns_ip", "start_play_buffer_threshold", "fast_open_gop_cache", "play_format", "play_protocol", "enable_resolution_auto_degrade", "has_abr_info", "enable_rtc_play", "mute_audio", "liveio_play", "liveio_p2p", "liveio_version", "disable_video_render", "abr_strategy", "headers_host", "enable_tcp_fast_open", "tfo_success", "used_texturerender", "h2_reused", "redirect_ip", "start", "sdk_dns_analysis_end", "player_dns_analysis_end", "tcp_connect_end", "tcp_first_package_end", "first_video_package_end", "first_video_frame_decode_end", "first_frame_render_end", "has_switched_network", "cellular_play_time", "play_time", "cellular_total_download_size", "total_download_size"), (Iterable) ((PlayerApplogConfig) LivePlayerService.INSTANCE.getConfig(PlayerApplogConfig.class)).getExtraLivePlayerParamsWhiteList());
    public static final ArrayList<String> LJ = CollectionsKt__CollectionsKt.arrayListOf("start_play", "first_frame", "play_stop");
    public final ILivePlayerClient LIZ;
    public final ConcurrentHashMap<String, String> LIZIZ;
    public final C435240GvH LIZJ;

    @Override // X.InterfaceC905830ZYs
    public final void LIZLLL() {
        JSONObject firstFrameBlockInfo = this.LIZ.getFirstFrameBlockInfo();
        if (firstFrameBlockInfo != null) {
            LJFF(firstFrameBlockInfo);
        }
    }

    @Override // X.InterfaceC905830ZYs
    public final void init() {
        if (((PlayerMonitorConfig) LivePlayerService.INSTANCE.getConfig(PlayerMonitorConfig.class)).getVqosParamsCollect()) {
            this.LIZ.getEventHub().getPlayMonitorLog().observeForever(this.LIZJ);
        }
    }

    @Override // X.InterfaceC905830ZYs
    public final Map<String, String> LIZ() {
        String str;
        ConcurrentHashMap<String, String> concurrentHashMap = this.LIZIZ;
        boolean zIsSrUsed = this.LIZ.isSrUsed();
        String str2 = ProfileManager.VERSION;
        if (!zIsSrUsed) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        concurrentHashMap.put("sr_used", str);
        if (zIsSrUsed) {
            concurrentHashMap.put("sr_scale", String.valueOf(this.LIZ.srControl().LIZ()));
        }
        if (!this.LIZ.isSharpenUsed()) {
            str2 = "0";
        }
        concurrentHashMap.put("sharpen_used", str2);
        return concurrentHashMap;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0GvH] */
    public C435230GvG(ILivePlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = client;
        this.LIZIZ = new ConcurrentHashMap<>();
        this.LIZJ = new Observer<JSONObject>() { // from class: X.0GvH
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Object objOpt;
                String string;
                String string2;
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject != null && (objOpt = jSONObject.opt("event_key")) != null) {
                    boolean z = true;
                    String str = "";
                    if (CollectionsKt___CollectionsKt.contains(C435230GvG.LJ, objOpt)) {
                        List<String> list = C435230GvG.LIZLLL;
                        C435230GvG c435230GvG = this.a;
                        for (String str2 : list) {
                            String strOptString = jSONObject.optString(str2, "");
                            if (strOptString == null) {
                                strOptString = "";
                            }
                            c435230GvG.getClass();
                            if (strOptString.length() != 0 && !Intrinsics.areEqual(strOptString, "none") && !Intrinsics.areEqual(strOptString, GeckoXAdapter.INVALID_BUCKET_ID)) {
                                c435230GvG.LIZIZ.put(str2, strOptString);
                            }
                        }
                        if (Intrinsics.areEqual(objOpt, "first_frame")) {
                            this.a.LJFF(jSONObject);
                        }
                    }
                    C435230GvG c435230GvG2 = this.a;
                    c435230GvG2.getClass();
                    ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("start_play", "first_frame", "play_stop", "playing");
                    String strOptString2 = jSONObject.optString("event_key");
                    if (strOptString2 == null) {
                        strOptString2 = "";
                    }
                    if (arrayListArrayListOf.contains(strOptString2)) {
                        Object objOpt2 = jSONObject.opt("liveio_play");
                        if (objOpt2 == null || (string = objOpt2.toString()) == null) {
                            string = "";
                        }
                        Object objOpt3 = jSONObject.opt("liveio_p2p");
                        if (objOpt3 != null && (string2 = objOpt3.toString()) != null) {
                            str = string2;
                        }
                        ConcurrentHashMap<String, String> concurrentHashMap = c435230GvG2.LIZIZ;
                        if (!Intrinsics.areEqual(string, ProfileManager.VERSION) || !Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                            z = false;
                        }
                        concurrentHashMap.put("player_client_p2p_play_enabled", String.valueOf(z));
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC905830ZYs
    public final String LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = this.LIZIZ.get(key);
        if (str == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(org.json.JSONObject r21) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C435230GvG.LJFF(org.json.JSONObject):void");
    }
}
