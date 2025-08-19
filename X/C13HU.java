package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.tracker.PlayerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13HU, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13HU {
    public static final C1DQS LIZ;

    static {
        C1DQS c1dqsLJIIJ;
        IMusicExternalService iMusicExternalService = (IMusicExternalService) ServiceManagerExt.getOrNull(IMusicExternalService.class);
        if (iMusicExternalService != null) {
            c1dqsLJIIJ = iMusicExternalService.LJIIJ();
        } else {
            c1dqsLJIIJ = null;
        }
        LIZ = c1dqsLJIIJ;
    }

    public static void LIZ(C19903012nJ params) {
        String value;
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("url", params.LIZ);
        eventMapBuilder.appendParam("fail_reason", params.LIZIZ);
        eventMapBuilder.appendParam("fail_code", params.LIZJ);
        PlayerType playerType = params.LIZLLL;
        if (playerType != null) {
            value = playerType.getValue();
        } else {
            value = null;
        }
        eventMapBuilder.appendParam("player_type", value);
        C1DQS c1dqs = LIZ;
        if (c1dqs != null) {
            c1dqs.onEventV3("music_download_play_failed", eventMapBuilder.builder());
        }
    }

    public static void LIZIZ(C19902912nI params) {
        String value;
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("url", params.LIZ);
        PlayerType playerType = params.LIZIZ;
        if (playerType != null) {
            value = playerType.getValue();
        } else {
            value = null;
        }
        eventMapBuilder.appendParam("player_type", value);
        eventMapBuilder.appendParam("render_time_ms", params.LIZJ);
        C1DQS c1dqs = LIZ;
        if (c1dqs != null) {
            c1dqs.onEventV3("music_download_play_succeed", eventMapBuilder.builder());
        }
    }

    public static void LIZJ(String str, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("music_id", str);
        eventMapBuilder.appendParam("url", str3);
        eventMapBuilder.appendParam("fail_reason", str4);
        eventMapBuilder.appendParam("url_list", str2);
        eventMapBuilder.appendParam("is_use_tt_player", Boolean.TRUE);
        C1DQS c1dqs = LIZ;
        if (c1dqs != null) {
            c1dqs.onEventV3("download_play_failed", eventMapBuilder.builder());
        }
    }
}
