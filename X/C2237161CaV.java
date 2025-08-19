package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;

/* renamed from: X.1CaV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237161CaV {
    public final Map<String, C2236981CaD> LIZ = new ConcurrentHashMap();
    public final Random LIZIZ = RandomKt.Random(System.currentTimeMillis());

    public static String LIZJ(C2237351Cao c2237351Cao) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("productId=");
        sb.append(c2237351Cao.LJ);
        sb.append(" businessType=");
        sb.append(c2237351Cao.LIZIZ);
        sb.append(" eventType=");
        sb.append(c2237351Cao.LIZ);
        sb.append(" traceId=");
        sb.append(c2237351Cao.LIZJ);
        sb.append(" step=");
        sb.append(c2237351Cao.LJFF);
        sb.append(" logId=");
        sb.append(c2237351Cao.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZIZ(C2237181CaX event, InterfaceC2237251Cae context) {
        String[] strArr;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(context, "context");
        C2237351Cao c2237351Cao = event.LIZ;
        String str = c2237351Cao.LJ;
        if (str == null) {
            str = "null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(c2237351Cao.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append('-');
        sb2.append(c2237351Cao.LIZ);
        String strRelease2 = StringBuilderCache.release(sb2);
        if (c2237351Cao.LJFF == null) {
            strArr = new String[]{strRelease2, strRelease, str};
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append('-');
            sb3.append(c2237351Cao.LJFF);
            strArr = new String[]{strRelease2, strRelease, StringBuilderCache.release(sb3), str};
        }
        List<C2236981CaD> filterRules = context.getConfig().getFilterRules();
        if (filterRules == null) {
            filterRules = CollectionsKt__CollectionsKt.emptyList();
        }
        for (C2236981CaD c2236981CaD : filterRules) {
            for (String str2 : strArr) {
                if (!LIZ(c2236981CaD, c2237351Cao, str2)) {
                    return false;
                }
            }
        }
        for (String str3 : strArr) {
            C2236981CaD c2236981CaD2 = (C2236981CaD) ((ConcurrentHashMap) this.LIZ).get(str3);
            if (c2236981CaD2 != null && System.currentTimeMillis() < c2236981CaD2.LIZJ && c2236981CaD2 != null && !LIZ(c2236981CaD2, c2237351Cao, str3)) {
                return false;
            }
        }
        return true;
    }

    public final boolean LIZ(C2236981CaD c2236981CaD, C2237351Cao c2237351Cao, String str) {
        if (Intrinsics.areEqual(str, c2236981CaD.LIZ())) {
            if (c2236981CaD.LIZIZ() <= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("filter ");
                sb.append(LIZJ(c2237351Cao));
                sb.append(" with key ");
                sb.append(c2236981CaD.LIZ());
                ALogger.i("FuseEventFilter", StringBuilderCache.release(sb));
                return false;
            }
            if (this.LIZIZ.nextInt(100) + 1 > c2236981CaD.LIZIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("filter ");
                sb2.append(LIZJ(c2237351Cao));
                sb2.append(" with key ");
                sb2.append(c2236981CaD.LIZ());
                sb2.append(" and rate ");
                sb2.append(c2236981CaD.LIZIZ());
                ALogger.i("FuseEventFilter", StringBuilderCache.release(sb2));
                return false;
            }
        }
        return true;
    }
}
