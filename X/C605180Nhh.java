package X;

import com.bytedance.android.ec.store.repository.vo.ECTagContainerDTO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Nhh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605180Nhh {
    public static final List<Map<String, String>> LIZ(List<ECTagContainerDTO> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ECTagContainerDTO) it.next()).getExtraInfo());
        }
        return arrayList;
    }

    public static final List<String> LIZIZ(List<ECTagContainerDTO> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String str = ((ECTagContainerDTO) it.next()).getExtraInfo().get("label_name");
            if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
                arrayList.add(str);
            }
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }
}
