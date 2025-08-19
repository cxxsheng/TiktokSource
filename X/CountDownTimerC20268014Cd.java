package X;

import android.os.CountDownTimer;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.List;

/* renamed from: X.14Cd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class CountDownTimerC20268014Cd extends CountDownTimer {
    public final /* synthetic */ C19IZ LIZ;
    public AsyncContext _async_context;

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ();
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public final void LIZ() {
        List<String> urlList;
        Long creativeId;
        UrlModel effectivePlayTrackUrlList;
        this.LIZ.LIZLLL = 0L;
        ISendTrackService.LIZ.getClass();
        ISendTrackService iSendTrackServiceLIZ = C930390aD4.LIZ();
        AwemeRawAd awemeRawAd = this.LIZ.LIZ;
        String logExtra = null;
        if (awemeRawAd != null && (effectivePlayTrackUrlList = awemeRawAd.getEffectivePlayTrackUrlList()) != null) {
            urlList = effectivePlayTrackUrlList.getUrlList();
        } else {
            urlList = null;
        }
        AwemeRawAd awemeRawAd2 = this.LIZ.LIZ;
        if (awemeRawAd2 != null) {
            creativeId = awemeRawAd2.getCreativeId();
        } else {
            creativeId = null;
        }
        AwemeRawAd awemeRawAd3 = this.LIZ.LIZ;
        if (awemeRawAd3 != null) {
            logExtra = awemeRawAd3.getLogExtra();
        }
        iSendTrackServiceLIZ.track("play_valid", urlList, creativeId, logExtra);
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        this.LIZ.LIZLLL = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC20268014Cd(long j, C19IZ c19iz) {
        super(j, 100L);
        this.LIZ = c19iz;
    }
}
