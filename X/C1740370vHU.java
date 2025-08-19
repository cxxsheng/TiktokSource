package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0vHU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740370vHU {
    public static void LIZIZ(List list) {
        if (list != null && !list.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Resources) it.next()).setLastFetchTimeMs(jCurrentTimeMillis);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_resources_");
        sb.append("STORE");
        C2177331A3c.LJ(StringBuilderCache.release(sb), list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List<com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources>] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.ArrayList] */
    public static List<Resources> LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_resources_");
        sb.append(str);
        ?? LIZJ = C2177331A3c.LIZJ(Resources.class, StringBuilderCache.release(sb));
        ArrayList arrayList = (ArrayList) LIZJ;
        if (!arrayList.isEmpty()) {
            LIZJ = new ArrayList();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Resources resources = (Resources) it.next();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("");
                sb2.append(jCurrentTimeMillis);
                sb2.append(", ");
                sb2.append(resources.getLastFetchTimeMs());
                sb2.append(", ");
                sb2.append(259200000L);
                sb2.append(", ");
                sb2.append(3);
                IMLog.i(StringBuilderCache.release(sb2));
                if (jCurrentTimeMillis - resources.getLastFetchTimeMs() < 259200000) {
                    LIZJ.add(resources);
                }
            }
        }
        return LIZJ;
    }
}
