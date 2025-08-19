package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T84, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T84 {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZIZ(List packs) {
        Intrinsics.checkNotNullParameter(packs, "packs");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = packs.iterator();
        while (it.hasNext()) {
            InfiniPackData infiniPackData = (InfiniPackData) it.next();
            if (InfiniPackDataReviewerExtKt.LJJJLZIJ(infiniPackData)) {
                if (InfiniPackDataReviewerExtKt.LJJLIIIJJI(infiniPackData)) {
                    if (infiniPackData.getMode() == InfiniPackMode.SINGLE_VIDEO) {
                        arrayList.add(C0T83.LIZIZ(infiniPackData));
                    } else {
                        arrayList2.add(C0T83.LIZ(infiniPackData));
                    }
                } else {
                    arrayList.add(C0T83.LIZIZ(infiniPackData));
                    if (!InfiniPackDataReviewerExtKt.LJJIJ(infiniPackData)) {
                        arrayList2.add(C0T83.LIZ(infiniPackData));
                    }
                }
            } else {
                int i = C0T7P.LIZ[infiniPackData.getMode().ordinal()];
                if (i != 1 && i != 2) {
                    if (i != 3) {
                        arrayList.add(C0T83.LIZIZ(infiniPackData));
                    } else {
                        arrayList2.add(C0T83.LIZ(infiniPackData));
                    }
                } else {
                    arrayList.add(C0T83.LIZIZ(infiniPackData));
                }
            }
        }
        return TuplesKt.to(arrayList, arrayList2);
    }

    public static List LIZ(int i, List packs) {
        Intrinsics.checkNotNullParameter(packs, "packs");
        ArrayList arrayList = new ArrayList();
        int size = packs.size() - 1;
        if (i > 0) {
            int i2 = 0;
            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, size, i);
            if (progressionLastElement >= 0) {
                while (true) {
                    int i3 = i2 + i;
                    arrayList.add(packs.subList(i2, Math.min(i3, packs.size())));
                    if (i2 == progressionLastElement) {
                        break;
                    }
                    i2 = i3;
                }
            }
            return arrayList;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Step must be positive, was: ");
        sb.append(i);
        sb.append('.');
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
