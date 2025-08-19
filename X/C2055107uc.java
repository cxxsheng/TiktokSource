package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.07uc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2055107uc {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public long LIZLLL;
    public float LJ;

    public final void LIZ() {
        if (this.LIZLLL == -1) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZLLL;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("group_id", this.LIZIZ);
        jSONObject.put("enter_from", this.LIZ);
        jSONObject.put("author_id", this.LIZJ);
        jSONObject.put("speed_mode", String.valueOf(this.LJ));
        jSONObject.put("duration", String.valueOf(jCurrentTimeMillis));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("speed_play_time", jSONObject, "com.ss.android.ugc.aweme.feed.play.FeedSpeedPlayEvent", "com.ss.android.ugc.aweme.feed.play.FeedSpeedPlayEvent", "logSpeedPlayTime", "()V", "0");
    }

    public final void LIZIZ(float f) {
        if (this.LJ != f) {
            if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                LIZ();
                this.LIZLLL = System.currentTimeMillis();
            }
            this.LJ = f;
        }
    }

    public C2055107uc(String str, Aweme aweme) {
        String uid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = str;
        this.LIZIZ = aweme.getAid();
        User author = aweme.getAuthor();
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        this.LIZJ = uid;
        this.LIZLLL = System.currentTimeMillis();
        this.LJ = 1.0f;
    }
}
