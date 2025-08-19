package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317700kHl {
    public final TreeSet<C1317790kHu> LIZ;
    public TreeSet<C1317790kHu> LIZIZ;
    public final HashMap<String, C1317790kHu> LIZJ;

    public C1317700kHl(List<C1317790kHu> records) {
        Intrinsics.checkNotNullParameter(records, "records");
        this.LIZ = new TreeSet<>(new Comparator<C1317790kHu>() { // from class: X.0kHx
            @Override // java.util.Comparator
            public final int compare(C1317790kHu c1317790kHu, C1317790kHu c1317790kHu2) {
                C1317790kHu c1317790kHu3 = c1317790kHu;
                C1317790kHu c1317790kHu4 = c1317790kHu2;
                if (c1317790kHu3 == null) {
                    if (c1317790kHu4 == null) {
                        return 0;
                    }
                    return 1;
                }
                if (c1317790kHu4 == null) {
                    return -1;
                }
                return (int) (c1317790kHu4.LIZLLL() - c1317790kHu3.LIZLLL());
            }
        });
        this.LIZJ = new HashMap<>();
        for (C1317790kHu c1317790kHu : records) {
            if (c1317790kHu != null) {
                LIZ(c1317790kHu);
            }
        }
        this.LIZIZ = new TreeSet<>((SortedSet) this.LIZ);
    }

    public final void LIZ(C1317790kHu record) {
        Intrinsics.checkNotNullParameter(record, "record");
        if (this.LIZJ.containsKey(record.LIZIZ())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("record already exist, ");
            sb.append(record);
            ALog.i("AccurateRemindRecordHistory", StringBuilderCache.release(sb));
            return;
        }
        this.LIZJ.put(record.LIZIZ(), record);
        this.LIZ.add(record);
    }
}
