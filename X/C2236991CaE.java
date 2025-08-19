package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;

/* renamed from: X.1CaE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2236991CaE {
    public final Map<String, C2236961CaB> LIZ = new ConcurrentHashMap();
    public final Random LIZIZ = RandomKt.Random(System.currentTimeMillis());

    public final boolean LIZ(C2236961CaB c2236961CaB, String str) {
        if (!Intrinsics.areEqual(str, c2236961CaB.LIZ()) || (c2236961CaB.LIZIZ() > 0 && this.LIZIZ.nextInt(100) + 1 <= c2236961CaB.LIZIZ())) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ(C2237141CaT event, InterfaceC2237001CaF context) {
        String[] strArr;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(context, "context");
        C2237341Can c2237341Can = event.LIZ;
        String str = c2237341Can.LJ;
        if (str == null) {
            str = "null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(c2237341Can.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append('-');
        sb2.append(c2237341Can.LIZ);
        String strRelease2 = StringBuilderCache.release(sb2);
        if (c2237341Can.LJFF == null) {
            strArr = new String[]{strRelease2, strRelease, str};
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append('-');
            sb3.append(c2237341Can.LJFF);
            strArr = new String[]{strRelease2, strRelease, StringBuilderCache.release(sb3), str};
        }
        List<C2236961CaB> listLJI = context.getConfig().LJI();
        if (listLJI == null) {
            listLJI = CollectionsKt__CollectionsKt.emptyList();
        }
        for (C2236961CaB c2236961CaB : listLJI) {
            for (String str2 : strArr) {
                if (!LIZ(c2236961CaB, str2)) {
                    return false;
                }
            }
        }
        for (String str3 : strArr) {
            C2236961CaB c2236961CaB2 = (C2236961CaB) ((ConcurrentHashMap) this.LIZ).get(str3);
            if (c2236961CaB2 != null && System.currentTimeMillis() < c2236961CaB2.LIZJ && c2236961CaB2 != null && !LIZ(c2236961CaB2, str3)) {
                return false;
            }
        }
        return true;
    }
}
