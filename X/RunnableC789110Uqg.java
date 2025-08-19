package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.commercialize.util.UnShowAdMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0Uqg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC789110Uqg implements Runnable {
    public static final RunnableC789110Uqg a = new RunnableC789110Uqg();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        UnShowAdMobHelper unShowAdMobHelper = UnShowAdMobHelper.LIZ;
        ((ExecutorService) UnShowAdMobHelper.LJII.getValue()).execute(new Runnable() { // from class: X.0Uqf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                HashSet hashSet = new HashSet();
                for (Map.Entry<String, Aweme> entry : UnShowAdMobHelper.LIZLLL.entrySet()) {
                    UnShowAdMobHelper unShowAdMobHelper2 = UnShowAdMobHelper.LIZ;
                    hashSet.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(UnShowAdMobHelper.LJIIIIZZ(entry.getValue())));
                }
                UnShowAdMobHelper unShowAdMobHelper3 = UnShowAdMobHelper.LIZ;
                UnShowAdMobHelper.LJIIJ().storeStringSet(UnShowAdMobHelper.LJIIIZ(), hashSet);
            }
        });
    }
}
