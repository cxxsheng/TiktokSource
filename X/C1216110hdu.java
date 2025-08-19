package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService;
import com.ss.android.ugc.aweme.search.music.MusicPlayTimeMobEvent;
import com.ss.android.ugc.aweme.search.music.PlayMusicMobEvent;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hdu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1216110hdu implements IAudioLoggerEventService.AudioEventLoggerListener {
    public C1216400heN LIZ;

    @Override // com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService.AudioEventLoggerListener
    public final void onAudioOverFinish(Map<String, String> audioOverData) {
        Long lValueOf;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(audioOverData, "audioOverData");
        MusicPlayTimeMobEvent musicPlayTimeMobEvent = new MusicPlayTimeMobEvent();
        musicPlayTimeMobEvent.LJJI("duration", audioOverData.get("duration"));
        musicPlayTimeMobEvent.LJJIJIIJI(audioOverData.get("enter_from"));
        musicPlayTimeMobEvent.LJJIL(audioOverData.get("music_id"));
        musicPlayTimeMobEvent.LJJI("play_rank", audioOverData.get("rank"));
        musicPlayTimeMobEvent.LJJLL(audioOverData.get("search_id"));
        musicPlayTimeMobEvent.LJJZ(audioOverData.get("search_keyword"));
        musicPlayTimeMobEvent.LJLI(audioOverData.get("search_result_id"));
        String str = audioOverData.get("duration");
        Integer num = null;
        if (str != null) {
            lValueOf = Long.valueOf(Long.parseLong(str));
        } else {
            lValueOf = null;
        }
        musicPlayTimeMobEvent.LJJI("stay_time", String.valueOf(lValueOf));
        C1216400heN c1216400heN = this.LIZ;
        if (c1216400heN != null) {
            num = c1216400heN.LJIIIZ;
        }
        musicPlayTimeMobEvent.LJJLIIJ(num);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("enter_from", audioOverData.get("enter_from"));
            jSONObject2.put("search_id", audioOverData.get("search_id"));
            jSONObject2.put("search_keyword", audioOverData.get("search_keyword"));
            Result.m1866constructorimpl(jSONObject2.put("search_result_id", audioOverData.get("search_result_id")));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.h.lun.lun8", "oauovefin1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        musicPlayTimeMobEvent.LJJZZIII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        C1216400heN c1216400heN2 = this.LIZ;
        if (c1216400heN2 != null && (jSONObject = c1216400heN2.LJIIIIZZ) != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                musicPlayTimeMobEvent.LJJI(next, jSONObject.get(next).toString());
            }
        }
        musicPlayTimeMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService.AudioEventLoggerListener
    public final void onAudioPlayFinish(Map<String, String> audioOverData) {
        Integer num;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(audioOverData, "audioOverData");
        PlayMusicMobEvent playMusicMobEvent = new PlayMusicMobEvent();
        playMusicMobEvent.LJJIJIIJI(audioOverData.get("enter_from"));
        playMusicMobEvent.LJJIL(audioOverData.get("music_id"));
        playMusicMobEvent.LJJI("play_rank", audioOverData.get("rank"));
        playMusicMobEvent.LJJLL(audioOverData.get("search_id"));
        playMusicMobEvent.LJJZ(audioOverData.get("search_keyword"));
        playMusicMobEvent.LJLI(audioOverData.get("search_result_id"));
        C1216400heN c1216400heN = this.LIZ;
        if (c1216400heN != null) {
            num = c1216400heN.LJIIIZ;
        } else {
            num = null;
        }
        playMusicMobEvent.LJJLIIJ(num);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("enter_from", audioOverData.get("enter_from"));
            jSONObject2.put("search_id", audioOverData.get("search_id"));
            jSONObject2.put("search_keyword", audioOverData.get("search_keyword"));
            Result.m1866constructorimpl(jSONObject2.put("search_result_id", audioOverData.get("search_result_id")));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.h.lun.lun8", "oauplfin1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        playMusicMobEvent.LJJZZIII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        C1216400heN c1216400heN2 = this.LIZ;
        if (c1216400heN2 != null && (jSONObject = c1216400heN2.LJIIIIZZ) != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                playMusicMobEvent.LJJI(next, jSONObject.get(next).toString());
            }
        }
        playMusicMobEvent.post();
    }
}
