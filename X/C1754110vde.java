package X;

import android.util.SparseArray;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMRemindOpenPushTipHintSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.MessageNotFloatAndNotHintExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0vde, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1754110vde {
    public static final SparseArray<HashSet<Integer>> LIZ;
    public static final SparseArray<SparseArray<IMessageFilter>> LIZIZ;
    public static final C1754120vdf LIZJ;

    static {
        SparseArray<HashSet<Integer>> sparseArray = new SparseArray<>();
        LIZ = sparseArray;
        LIZIZ = new SparseArray<>();
        LIZJ = C1754120vdf.LIZ;
        LIZ((Map) MessageNotFloatAndNotHintExperiment.LIZLLL.getValue());
        LIZ(IMRemindOpenPushTipHintSetting.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("typeFilterMap=");
        sb.append(sparseArray);
        IMLog.i(StringBuilderCache.release(sb));
    }

    public static void LIZ(Map map) {
        for (String str : map.keySet()) {
            List list = (List) map.get(str);
            if (list != null) {
                int iLIZIZ = C522410KUa.LIZIZ(-1, str);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    SparseArray<HashSet<Integer>> sparseArray = LIZ;
                    if (sparseArray.get(iLIZIZ) == null) {
                        sparseArray.put(iLIZIZ, new HashSet<>());
                    }
                    HashSet<Integer> hashSet = sparseArray.get(iLIZIZ);
                    if (hashSet != null) {
                        hashSet.add(Integer.valueOf(iIntValue));
                    }
                }
            }
        }
    }
}
