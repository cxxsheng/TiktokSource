package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317720kHn {
    public final TreeSet<C1317780kHt> LIZ;
    public TreeSet<C1317780kHt> LIZIZ;
    public final HashMap<String, C1317780kHt> LIZJ;

    public C1317720kHn(List<C1317780kHt> records) {
        Intrinsics.checkNotNullParameter(records, "records");
        this.LIZ = new TreeSet<>(new Comparator<C1317780kHt>() { // from class: X.0kHz
            @Override // java.util.Comparator
            public final int compare(C1317780kHt c1317780kHt, C1317780kHt c1317780kHt2) {
                C1317780kHt c1317780kHt3 = c1317780kHt;
                C1317780kHt c1317780kHt4 = c1317780kHt2;
                if (c1317780kHt3 == null) {
                    if (c1317780kHt4 == null) {
                        return 0;
                    }
                    return 1;
                }
                if (c1317780kHt4 == null) {
                    return -1;
                }
                return (int) (c1317780kHt4.LIZLLL() - c1317780kHt3.LIZLLL());
            }
        });
        this.LIZJ = new HashMap<>();
        for (C1317780kHt c1317780kHt : records) {
            if (c1317780kHt != null) {
                LIZIZ(c1317780kHt);
            }
        }
        this.LIZIZ = new TreeSet<>((SortedSet) this.LIZ);
    }

    public final synchronized void LIZ(C1317780kHt record) {
        Intrinsics.checkNotNullParameter(record, "record");
        LIZIZ(record);
        this.LIZIZ = new TreeSet<>((SortedSet) this.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add record ");
        sb.append(record);
        ALog.i("RecentRemindHistory", StringBuilderCache.release(sb));
    }

    public final void LIZIZ(C1317780kHt record) {
        Intrinsics.checkNotNullParameter(record, "record");
        if (this.LIZJ.containsKey(record.LIZIZ())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("record already exist, ");
            sb.append(record);
            ALog.i("RecentRemindHistory", StringBuilderCache.release(sb));
            return;
        }
        this.LIZJ.put(record.LIZIZ(), record);
        this.LIZ.add(record);
    }
}
