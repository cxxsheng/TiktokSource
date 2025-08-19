package X;

import android.os.SystemClock;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0Ur7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC789380Ur7 {
    public long LIZ;
    public int LIZIZ = -1;

    public abstract void LIZJ();

    public abstract void LIZLLL(int i);

    public final void LIZIZ() {
        LIZJ();
        this.LIZ = SystemClock.uptimeMillis();
        this.LIZIZ = 2;
    }

    public final Map<String, Object> LIZ(int i) {
        long jUptimeMillis;
        LIZLLL(i);
        Pair[] pairArr = new Pair[2];
        if (this.LIZ > 0) {
            jUptimeMillis = SystemClock.uptimeMillis() - this.LIZ;
        } else {
            jUptimeMillis = 0;
        }
        pairArr[0] = TuplesKt.to("load_more_time", Long.valueOf(jUptimeMillis));
        pairArr[1] = TuplesKt.to("pull_type", Integer.valueOf(this.LIZIZ));
        Map<String, Object> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        this.LIZ = 0L;
        this.LIZIZ = -1;
        return mapMapOf;
    }
}
