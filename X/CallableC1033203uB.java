package X;

import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service.CrowdIncentiveService;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.03uB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class CallableC1033203uB<V> implements Callable {
    public static final CallableC1033203uB<V> a = new CallableC1033203uB<>();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        CrowdIncentiveService.LIZ().storeLong("key_crowd_incentive_exit", Long.MAX_VALUE);
        CrowdIncentiveService.LIZ().erase("crowd_incentive_conf");
        return Unit.INSTANCE;
    }
}
