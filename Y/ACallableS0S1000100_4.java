package Y;

import X.C2340401Gcd;
import X.C2340411Gce;
import android.net.Uri;
import android.os.SystemClock;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes45.dex */
public class ACallableS0S1000100_4 implements Callable {
    public final int $t;
    public long j1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S1000100_4 aCallableS0S1000100_4) {
        String queryParameter = Uri.parse(aCallableS0S1000100_4.s0).getQueryParameter("biz_tag");
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (queryParameter.length() > 0) {
            C2340411Gce.LIZ("local_live_image_monitor", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - aCallableS0S1000100_4.j1)), TuplesKt.to("biz_tag", queryParameter)), true);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS0S1000100_4 aCallableS0S1000100_4) {
        String queryParameter = Uri.parse(aCallableS0S1000100_4.s0).getQueryParameter("biz_tag");
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (queryParameter.length() > 0) {
            C2340401Gcd.LIZ("local_live_image_monitor", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - aCallableS0S1000100_4.j1)), TuplesKt.to("biz_tag", queryParameter)), true);
        }
        return Unit.INSTANCE;
    }

    public ACallableS0S1000100_4(String str, long j, int i) {
        this.$t = i;
        this.s0 = str;
        this.j1 = j;
    }
}
