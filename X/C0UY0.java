package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.ixigua.videomanage.entity.CreateVideoItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0UY0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UY0 {
    public static List<CreateVideoItem> LIZ(List<CreateVideoItem> list, List<CreateVideoItem> list2) {
        ArrayList arrayList = new ArrayList();
        if (CollectionUtils.isEmpty(list2)) {
            return arrayList;
        }
        if (CollectionUtils.isEmpty(list)) {
            if (!CollectionUtils.isEmpty(list2)) {
                HashMap map = new HashMap();
                ArrayList arrayList2 = new ArrayList();
                for (CreateVideoItem createVideoItem : list2) {
                    long j = createVideoItem.mGroupId;
                    if (j <= 0) {
                        arrayList2.add(createVideoItem);
                    } else if (!map.containsKey(Long.valueOf(j))) {
                        map.put(Long.valueOf(j), createVideoItem);
                        arrayList2.add(createVideoItem);
                    }
                }
                return arrayList2;
            }
            return list2;
        }
        if (!CollectionUtils.isEmpty(list) && !CollectionUtils.isEmpty(list2)) {
            HashMap map2 = new HashMap();
            ArrayList arrayList3 = new ArrayList();
            for (CreateVideoItem createVideoItem2 : list) {
                if (createVideoItem2 != null) {
                    long j2 = createVideoItem2.mGroupId;
                    if (j2 > 0) {
                        map2.put(Long.valueOf(j2), createVideoItem2);
                    }
                }
            }
            for (CreateVideoItem createVideoItem3 : list2) {
                long j3 = createVideoItem3.mGroupId;
                if (j3 <= 0) {
                    arrayList3.add(createVideoItem3);
                } else if (!map2.containsKey(Long.valueOf(j3))) {
                    map2.put(Long.valueOf(j3), createVideoItem3);
                    arrayList3.add(createVideoItem3);
                }
            }
            return arrayList3;
        }
        return list2;
    }
}
