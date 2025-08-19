package X;

import com.ss.android.ugc.aweme.ability.IC2FeedMobService;
import com.ss.android.ugc.aweme.c2page.impl.service.C2FeedMobServiceImpl;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.1BGu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class CallableC2206371BGu<V> implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    public CallableC2206371BGu(int i, long j, boolean z, boolean z2, boolean z3) {
        this.a = j;
        this.b = z;
        this.c = i;
        this.d = z2;
        this.e = z3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        int i;
        IC2FeedMobService iC2FeedMobServiceLIZLLL = C2FeedMobServiceImpl.LIZLLL();
        long j = this.a;
        if (this.b) {
            str = "inner";
        } else {
            str = "outer";
        }
        int i2 = this.c;
        if (this.d) {
            i = 1;
        } else {
            i = 4;
        }
        iC2FeedMobServiceLIZLLL.LIZ(str, i2, i, this.e, j, 0, "recommend_page");
        return Unit.INSTANCE;
    }
}
