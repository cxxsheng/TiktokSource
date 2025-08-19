package X;

import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.music.MusicEventLogger;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hdl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1216020hdl implements Observer<Pair<? extends C0ZGP, ? extends String>> {
    public final Music a;
    public final IBulletContainer b;
    public final JSONObject c;
    public final MusicEventLogger d;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String mid;
        int i;
        Pair pair = (Pair) obj;
        if (pair != null && (mid = this.a.getMid()) != null) {
            if (Intrinsics.areEqual(mid, pair.getSecond())) {
                i = ((C0ZGP) pair.getFirst()).LIZ;
            } else {
                i = 0;
            }
            SearchJson searchJson = SearchJson.LIZ;
            JSONObject jSONObject = this.c;
            searchJson.getClass();
            JSONObject jSONObjectLJFF = SearchJson.LJFF(null, "music_extra", jSONObject);
            if (i != 1) {
                if (i != 2) {
                    MusicEventLogger musicEventLogger = this.d;
                    if (musicEventLogger != null) {
                        this.a.getId();
                        C1216070hdq c1216070hdq = musicEventLogger.LIZLLL;
                        c1216070hdq.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis() - c1216070hdq.LIZ;
                        if (10 <= jCurrentTimeMillis && jCurrentTimeMillis < 86400000) {
                            c1216070hdq.LIZIZ = jCurrentTimeMillis;
                        } else {
                            c1216070hdq.LIZ = 0L;
                            c1216070hdq.LIZIZ = 0L;
                        }
                        musicEventLogger.LIZIZ();
                    }
                    SearchJson.LJFF(jSONObjectLJFF, "play_time", Long.valueOf(((C0ZGP) pair.getFirst()).LIZIZ));
                    SearchJson.LJFF(jSONObjectLJFF, "stop_reason", Integer.valueOf(((C0ZGP) pair.getFirst()).LIZJ));
                    EventBusWrapper.post(new C786990UnG("playMusicEnd", jSONObjectLJFF));
                    return;
                }
                MusicEventLogger musicEventLogger2 = this.d;
                if (musicEventLogger2 != null) {
                    this.a.getId();
                    C1216070hdq c1216070hdq2 = musicEventLogger2.LIZLLL;
                    c1216070hdq2.getClass();
                    c1216070hdq2.LIZ = System.currentTimeMillis();
                }
                EventBusWrapper.post(new C892830Yta(jSONObjectLJFF));
                return;
            }
            EventBusWrapper.post(new C786990UnG("playMusicLoading", jSONObjectLJFF));
        }
    }

    public C1216020hdl(Music music, IBulletContainer iBulletContainer, JSONObject musicExtra, MusicEventLogger musicEventLogger) {
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(musicExtra, "musicExtra");
        this.a = music;
        this.b = iBulletContainer;
        this.c = musicExtra;
        this.d = musicEventLogger;
    }
}
