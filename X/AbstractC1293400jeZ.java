package X;

import androidx.core.util.Pools;
import com.ss.android.ugc.aweme.antiaddic.actionRecord.ABTimeLockDailyPerformRecorderOpt;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0jeZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1293400jeZ implements InterfaceC1293410jea {
    public final String LIZ;
    public final int LIZIZ;
    public final Pools.SynchronizedPool LIZJ = new Pools.SynchronizedPool(1);

    public abstract SharePrefCacheItem<Long> LIZIZ();

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZ(long j) {
        boolean z;
        Calendar calendar;
        Set<String> setLIZ;
        C966440b9D c966440b9D = ABTimeLockDailyPerformRecorderOpt.LIZ;
        String str = this.LIZ;
        Lazy lazy = ABTimeLockDailyPerformRecorderOpt.LIZIZ;
        boolean z2 = true;
        if (((C966440b9D) lazy.getValue()).LIZJ() && (setLIZ = ((C966440b9D) lazy.getValue()).LIZ()) != null && CollectionsKt___CollectionsKt.contains(setLIZ, str)) {
            z = true;
            calendar = (Calendar) this.LIZJ.acquire();
            if (calendar == null) {
                calendar = Calendar.getInstance();
            }
            calendar.setTimeZone(TimeZone.getDefault());
        } else {
            z = false;
            calendar = Calendar.getInstance();
        }
        calendar.setTimeInMillis(j);
        int i = calendar.get(11);
        if (i >= 0 && i < this.LIZIZ) {
            calendar.add(5, -1);
        }
        calendar.set(11, this.LIZIZ);
        calendar.set(12, 0);
        calendar.set(13, 0);
        if (!((Boolean) ABTimeLockDailyPerformRecorderOpt.LIZJ.getValue()).booleanValue()) {
            new SimpleDateFormat("yyyy/MM/dd HH:mm:ss").format(calendar.getTime());
        }
        if (LIZIZ().getCache().longValue() >= calendar.getTimeInMillis()) {
            z2 = false;
        }
        if (z) {
            this.LIZJ.release(calendar);
        }
        return z2;
    }

    public AbstractC1293400jeZ(int i, String str) {
        this.LIZIZ = i;
        this.LIZ = str;
    }
}
