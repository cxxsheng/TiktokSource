package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.1IKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385781IKv {
    public static void LIZ(Set set, C2385751IKs c2385751IKs, C2385811IKy c2385811IKy, Set set2, String str) {
        if (!set.isEmpty()) {
            set2.add(str);
            List<C705910Rfm> list = c2385751IKs.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ipm_invalid_point_");
            sb.append(str);
            sb.append('_');
            sb.append(c2385811IKy.LIZ);
            list.add(new C705910Rfm(StringBuilderCache.release(sb), CollectionsKt___CollectionsKt.joinToString$default(set, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)));
        }
    }

    public static C1IL2 LIZIZ(C1IL3 c1il3, List list, List list2, boolean z, boolean z2) {
        final long j;
        final long j2;
        if (list != null && !list.isEmpty()) {
            if (!z2 && list.size() != 1) {
                int i = C0QRF.LIZ[c1il3.LIZ.LIZJ.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        return new C1IL5(-9000000000000000003L);
                    }
                    j = ((C1097050eXs) CollectionsKt___CollectionsKt.last(list)).LIZIZ;
                } else {
                    j = ((C1097050eXs) list.get(0)).LIZIZ;
                }
            } else {
                j = ((C1097050eXs) list.get(0)).LIZIZ;
            }
            if (list2 != null && !list2.isEmpty()) {
                if (!z2 && list2.size() != 1) {
                    int i2 = C0QRF.LIZ[c1il3.LIZIZ.LIZJ.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            return new C1IL5(-9000000000000000004L);
                        }
                        j2 = ((C1097050eXs) CollectionsKt___CollectionsKt.last(list2)).LIZIZ;
                    } else {
                        j2 = ((C1097050eXs) list2.get(0)).LIZIZ;
                    }
                } else {
                    j2 = ((C1097050eXs) list2.get(0)).LIZIZ;
                }
                if (j2 >= j) {
                    final long j3 = j2 - j;
                    return new C1IL2(j3, j, j2) { // from class: X.1IL6
                    };
                }
                if (z) {
                    final long j4 = j - j2;
                    return new C1IL2(j4, j, j2) { // from class: X.1IL6
                    };
                }
                if (!z2 && !c1il3.LIZJ) {
                    return new C1IL5(-9000000000000000005L, j, j2);
                }
                final long j5 = 0;
                return new C1IL2(j5, j, j2) { // from class: X.1IL6
                };
            }
            return new C1IL5(-9000000000000000002L);
        }
        return new C1IL5(-9000000000000000001L);
    }
}
