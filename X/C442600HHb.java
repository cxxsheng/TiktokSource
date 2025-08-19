package X;

import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0HHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442600HHb {
    public static String LIZ(SsResponse ssResponse, String name, boolean z, int i) {
        String defaultValue;
        Object next;
        String value;
        if ((i & 2) != 0) {
            defaultValue = "";
        } else {
            defaultValue = null;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        Intrinsics.checkNotNullParameter(ssResponse, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        List<Header> listHeaders = ssResponse.headers();
        Intrinsics.checkNotNullExpressionValue(listHeaders, "headers()");
        Iterator<T> it = listHeaders.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.equals(name, ((Header) next).getName(), z)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Header header = (Header) next;
        if (header != null && (value = header.getValue()) != null) {
            return value;
        }
        return defaultValue;
    }
}
