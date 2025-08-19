package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FQF, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FQF {
    public final String LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public final Map<String, String> LJFF;

    public final void LIZ() {
        this.LIZJ = System.currentTimeMillis();
    }

    public final void LIZIZ(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIJJLI(jCurrentTimeMillis, "time");
        long j = this.LIZLLL;
        if (j > 0) {
            c1849320y7D.LJIJJLI(j - this.LIZJ, "handle_data_time");
        }
        long j2 = this.LJ;
        if (j2 > 0) {
            c1849320y7D.LJIJJLI(j2 - this.LIZJ, "fast_show_time");
        }
        c1849320y7D.LJJIFFI("tag", this.LIZ);
        c1849320y7D.LJJIFFI("source", this.LIZIZ);
        c1849320y7D.LJIL(i, "count");
        c1849320y7D.LJI(Boolean.valueOf(C0FQG.LIZ), "is_first");
        c1849320y7D.LJIIZILJ(this.LJFF);
        final Map<String, String> mapBuilder = c1849320y7D.builder();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load share imcontact info:");
        sb.append(mapBuilder);
        IMLog.i(StringBuilderCache.release(sb));
        ImTask.callInBackground("LoadTimeMonitor_stopRecord", new Callable() { // from class: X.01yy
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C1866710yZG.LJFF("rd_load_relation_time", mapBuilder);
                return Unit.INSTANCE;
            }
        });
        C0FQG.LIZ = false;
    }

    public C0FQF(String tag, String source) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = tag;
        this.LIZIZ = source;
        this.LJFF = new LinkedHashMap();
    }
}
