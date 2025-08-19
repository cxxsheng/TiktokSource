package X;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.teen.recommendfeed.TeenRecommendPreCacheManager;
import com.ss.android.ugc.aweme.teen.recommendfeed.precache.TeenRecommendPreCacheDataPollRequestTimeSettings;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jwE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1304350jwE {
    public int LIZ;
    public final HandlerC1304570jwa LIZIZ;

    public C1304350jwE() {
        Lazy lazy = TeenRecommendPreCacheDataPollRequestTimeSettings.LIZ;
        this.LIZ = ((Number) TeenRecommendPreCacheDataPollRequestTimeSettings.LIZ.getValue()).intValue();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0jwa
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                C1304350jwE c1304350jwE;
                int i;
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 43333163) {
                    Lazy lazy2 = TeenRecommendPreCacheManager.LIZ;
                    if (!TeenRecommendPreCacheManager.LIZIZ && (i = (c1304350jwE = this.r).LIZ) > 0) {
                        c1304350jwE.LIZ = i - 1;
                        QmiHandler.removeMessages2(c1304350jwE.LIZIZ, 43333163);
                        TeenRecommendPreCacheManager.LIZJ(false);
                        c1304350jwE.LIZIZ.sendEmptyMessageDelayed(43333163, 180000L);
                        return;
                    }
                    QmiHandler.removeMessages2(this.r.LIZIZ, 43333163);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "TeenRecommendCacheRefreshWorker_<init>_handler");
        this.LIZIZ = (HandlerC1304570jwa) transmitHandler;
    }
}
