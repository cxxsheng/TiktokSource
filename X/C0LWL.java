package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LWL, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LWL {
    public static final <E> void LIZ(ArrayList<E> arrayList, List<? extends E> list) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        Intrinsics.checkNotNull(list);
        arrayList.addAll(list);
    }
}
