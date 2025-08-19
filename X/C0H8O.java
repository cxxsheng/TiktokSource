package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0H8O, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H8O {
    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/self/task/");
        int i = C0H7P.LIZ;
        sb.append(i);
        sb.append("/sched");
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("/proc/self/task/");
        sb2.append(i);
        sb2.append("/schedstat");
        StringBuilderCache.release(sb2);
    }

    public static List<Long> LIZ(int i) {
        String[] strArrSplit;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/self/task/");
        sb.append(i);
        sb.append("/schedstat");
        String strRelease = StringBuilderCache.release(sb);
        ArrayList arrayList = new ArrayList();
        String strLIZIZ = C0H8G.LIZIZ(strRelease);
        if (strLIZIZ != null && (strArrSplit = strLIZIZ.split(" ")) != null && strArrSplit.length >= 3) {
            arrayList.add(Long.valueOf(C0H8N.LIZIZ(strArrSplit[0]) / 1000000));
            arrayList.add(Long.valueOf(C0H8N.LIZIZ(strArrSplit[1]) / 1000000));
            arrayList.add(Long.valueOf(C0H8N.LIZIZ(strArrSplit[2])));
        }
        return arrayList;
    }
}
