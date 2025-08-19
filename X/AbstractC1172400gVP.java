package X;

import Y.ACallableS27S1200000_26;
import Y.AContinuationS674S0100000_26;
import android.os.SystemClock;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gVP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1172400gVP<ResponseType extends ChunkDataStream<?>> {
    public static final String[] LJIILLIIL = {"cursor", "search_source", "extra_comment_search", "query_correct_type", "previous_searchid", "pre_search_id", "hot_search"};
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public Task<ResponseType> LJI;
    public final AtomicInteger LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public Map<String, String> LJIIL;
    public volatile boolean LJIILIIL;
    public boolean LJIILJJIL;
    public List<Function2<Long, String, Unit>> LJIILL;

    public abstract Task<ResponseType> LIZJ(boolean z);

    public abstract void LIZLLL(long j, String str, String str2, String str3, String str4);

    public final void LJ() {
        boolean z;
        String str = this.LJFF;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendPredictAckHit failed, predict id is null, keyword: ");
            sb.append(this.LIZIZ);
            sb.append('.');
            CachalotALog.LIZJ("PrefetchContext", StringBuilderCache.release(sb), null);
            return;
        }
        if (this.LJII.compareAndSet(0, 1)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendPredictAckHit, keyword: ");
            sb2.append(this.LIZIZ);
            sb2.append(", predictId: ");
            sb2.append(this.LJFF);
            CachalotALog.LJ("PrefetchContext", StringBuilderCache.release(sb2));
            LIZLLL(SystemClock.uptimeMillis() - this.LJIIIIZZ, this.LJFF, "hit", this.LIZJ, null);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("sendPredictAckHit failed, already sent ack before, keyword: ");
        sb3.append(this.LIZIZ);
        sb3.append(", predictId: ");
        sb3.append(this.LJFF);
        CachalotALog.LJII("PrefetchContext", StringBuilderCache.release(sb3), null);
    }

    public C1172270gVC LIZIZ(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, String> mapEmptyMap = this.LJIIL;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Task.callInBackground(new ACallableS27S1200000_26(params, this.LJ, mapEmptyMap, 1));
        C1172410gVQ c1172410gVQ = new C1172410gVQ();
        for (String str : LJIILLIIL) {
            c1172410gVQ.LIZIZ(str, params.get(str), mapEmptyMap.get(str));
        }
        return c1172410gVQ.LIZ();
    }

    public final boolean LIZ(long j) {
        Task<ResponseType> task;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call, prefetchType: ");
        sb.append(this.LJ);
        sb.append(", predictId: ");
        sb.append(this.LJFF);
        CachalotALog.LJ("PrefetchContext", StringBuilderCache.release(sb));
        this.LJIIIIZZ = SystemClock.uptimeMillis();
        this.LJIIIZ = j;
        Task<ResponseType> taskLIZJ = LIZJ(false);
        if (taskLIZJ != null) {
            task = (Task<ResponseType>) taskLIZJ.continueWithTask(new AContinuationS674S0100000_26(this, 4));
        } else {
            task = null;
        }
        this.LJI = task;
        if (task == null) {
            return false;
        }
        return true;
    }

    public final void LJFF(String missReason) {
        boolean z;
        Intrinsics.checkNotNullParameter(missReason, "missReason");
        String str = this.LJFF;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendPredictAckMiss failed, predict id is null, keyword: ");
            sb.append(this.LIZIZ);
            sb.append('.');
            CachalotALog.LIZJ("PrefetchContext", StringBuilderCache.release(sb), null);
            return;
        }
        if (this.LJII.compareAndSet(0, 2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sendPredictAckMiss, keyword: ");
            sb2.append(this.LIZIZ);
            sb2.append(", predictId: ");
            sb2.append(this.LJFF);
            sb2.append(", reason: ");
            sb2.append(missReason);
            CachalotALog.LJ("PrefetchContext", StringBuilderCache.release(sb2));
            LIZLLL(SystemClock.uptimeMillis() - this.LJIIIIZZ, this.LJFF, "cancel", this.LIZJ, missReason);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("sendPredictAckMiss failed, already sent ack before, keyword: ");
        sb3.append(this.LIZIZ);
        sb3.append(", predictId: ");
        sb3.append(this.LJFF);
        CachalotALog.LJII("PrefetchContext", StringBuilderCache.release(sb3), null);
    }

    /* renamed from: X.0gVP$b */
    public final class b {
        public final long LIZ;
        public final long LIZIZ;
        public final long LIZJ;

        public b(long j, long j2, long j3) {
            this.LIZ = j;
            this.LIZIZ = j2;
            this.LIZJ = j3;
        }
    }

    public AbstractC1172400gVP(long j, String scene, String keyword, String searchSource, String prefetchType, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(prefetchType, "prefetchType");
        this.LIZ = scene;
        this.LIZIZ = keyword;
        this.LIZJ = searchSource;
        this.LIZLLL = j;
        this.LJ = prefetchType;
        this.LJFF = str;
        this.LJII = new AtomicInteger(0);
    }
}
