package X;

import android.ss.com.vboost.request.g;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.1Hmc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class CallableC2372071Hmc implements Callable<Integer> {
    public final C2371981HmT a;
    public ScheduledFuture<Integer> b;

    public CallableC2372071Hmc(C2371981HmT c2371981HmT) {
        this.a = c2371981HmT;
    }

    @Override // java.util.concurrent.Callable
    public final Integer call() {
        C2371981HmT c2371981HmT = this.a;
        g gVar = c2371981HmT.l;
        if (gVar != g.USER_CANCEL && gVar != g.USE_PROVIDERS) {
            c2371981HmT.j = true;
            C2372041HmZ.LIZLLL().LIZIZ(this.a);
        }
        C2371961HmR.LIZ.LIZLLL(this.a, true);
        return null;
    }
}
