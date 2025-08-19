package X;

import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ayb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284420Ayb {
    public static final String LIZ(List<String> list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    sb.append(list.get(i));
                    if (i != list.size() - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "";
    }

    public static final boolean LIZIZ(List<String> thisList, List<String> thatList) {
        Intrinsics.checkNotNullParameter(thisList, "thisList");
        Intrinsics.checkNotNullParameter(thatList, "thatList");
        CollectionsKt___CollectionsKt.sorted(thisList);
        CollectionsKt___CollectionsKt.sorted(thatList);
        if (thisList.size() != thatList.size()) {
            return false;
        }
        return thisList.containsAll(thatList);
    }
}
