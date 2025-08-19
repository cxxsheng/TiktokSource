package X;

import android.os.CountDownTimer;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;

/* renamed from: X.19IZ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19IZ {
    public final AwemeRawAd LIZ;
    public CountDownTimer LIZIZ;
    public final long LIZJ;
    public long LIZLLL;

    public final void LIZ() {
        CountDownTimer countDownTimer = this.LIZIZ;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.LIZIZ = null;
    }

    public C19IZ(AwemeRawAd awemeRawAd) {
        float effectivePlayTime;
        this.LIZ = awemeRawAd;
        if (awemeRawAd != null && Float.valueOf(awemeRawAd.getEffectivePlayTime()) != null && awemeRawAd.getEffectivePlayTime() != 0.0f) {
            effectivePlayTime = awemeRawAd.getEffectivePlayTime();
        } else {
            effectivePlayTime = 3.0f;
        }
        long j = (long) (effectivePlayTime * 1000);
        this.LIZJ = j;
        this.LIZLLL = j;
    }
}
