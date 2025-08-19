package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.cache.experiment.UnconsumedDataUpdateDelayConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.RestoreChooseFirstFeedConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnConsumedFeedCacheSaveConfig;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Ti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C890703Ti implements InterfaceC8395039q {
    public static final C890703Ti LIZ = new C890703Ti();
    public static int LIZIZ;
    public static final TransmitHandler LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "UnconsumedDataChangeUpdater_<clinit>_handler");
        LIZJ = transmitHandler;
    }

    @Override // X.InterfaceC8395039q
    public final void LJJL(String tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // X.InterfaceC8395039q
    public final void LLJJJ(String tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
    }

    @Override // X.InterfaceC8395039q
    public final void LLJJJJJIL(String tab, Aweme aweme, List feedList) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedList, "feedList");
        if (feedList.size() <= 1 || !UnConsumedFeedCacheSaveConfig.LIZ(4) || !Intrinsics.areEqual(RestoreChooseFirstFeedConfig.LIZ().LIZIZ(), tab) || LIZIZ == feedList.hashCode()) {
            return;
        }
        LIZIZ = feedList.hashCode();
        if (((Number) UnconsumedDataUpdateDelayConfig.LIZ.getValue()).intValue() > 0) {
            LIZJ.postDelayed(new Runnable() { // from class: X.03Tj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C890703Ti c890703Ti = C890703Ti.LIZ;
                    ThreadPoolHelper.getIOExecutor().execute(RunnableC1240520iHH.a);
                }
            }, ((Number) r1.getValue()).intValue());
        } else {
            ThreadPoolHelper.getIOExecutor().execute(RunnableC1240520iHH.a);
        }
    }

    @Override // X.InterfaceC8395039q
    public final void LLJJJIL(String tab, int i, Aweme aweme, List<? extends Aweme> feedList) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedList, "feedList");
    }

    @Override // X.InterfaceC8395039q
    public final void LLJJJJ(String tab, int i, Aweme aweme, List<? extends Aweme> feedList) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedList, "feedList");
    }
}
