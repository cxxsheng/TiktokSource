package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317710kHm {
    public final TreeSet<C1317800kHv> LIZ;
    public TreeSet<C1317800kHv> LIZIZ;
    public final HashMap<String, C1317800kHv> LIZJ;

    public C1317710kHm(List<C1317800kHv> records) {
        Intrinsics.checkNotNullParameter(records, "records");
        this.LIZ = new TreeSet<>(new Comparator<C1317800kHv>() { // from class: X.0kHy
            @Override // java.util.Comparator
            public final int compare(C1317800kHv c1317800kHv, C1317800kHv c1317800kHv2) {
                C1317800kHv c1317800kHv3 = c1317800kHv;
                C1317800kHv c1317800kHv4 = c1317800kHv2;
                if (c1317800kHv3 == null) {
                    if (c1317800kHv4 == null) {
                        return 0;
                    }
                    return 1;
                }
                if (c1317800kHv4 == null) {
                    return -1;
                }
                return (int) (c1317800kHv4.LIZ() - c1317800kHv3.LIZ());
            }
        });
        this.LIZJ = new HashMap<>();
        for (C1317800kHv c1317800kHv : records) {
            if (c1317800kHv != null) {
                LIZ(c1317800kHv);
            }
        }
        this.LIZIZ = new TreeSet<>((SortedSet) this.LIZ);
    }

    public final void LIZ(C1317800kHv record) {
        Intrinsics.checkNotNullParameter(record, "record");
        if (this.LIZJ.containsKey(record.LIZJ())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("record already exist, ");
            sb.append(record);
            ALog.i("RecentRemindClickHistory", StringBuilderCache.release(sb));
            return;
        }
        this.LIZJ.put(record.LIZJ(), record);
        this.LIZ.add(record);
    }
}
