package X;

import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0224, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0224 {
    public static final <T> String LIZ(List<? extends T> list, Function1<? super T, String> getId) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(getId, "getId");
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String strInvoke = getId.invoke(list.get(i));
            if (strInvoke == null) {
                strInvoke = "";
            }
            sb.append(strInvoke);
            if (i != list.size() - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
