package X;

import com.ss.ugc.aweme.DanmakuAcivityStruct;
import com.ss.ugc.aweme.DanmakuControlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0X9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848290X9k {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(DanmakuControlStruct danmakuControlStruct) {
        List<DanmakuAcivityStruct> list;
        if (danmakuControlStruct != null && (list = danmakuControlStruct.activities) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if ((((DanmakuAcivityStruct) obj).type | (-2)) == -1) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Integer.valueOf(((DanmakuAcivityStruct) it.next()).id));
            }
            return arrayList2;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
