package X;

import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Dtb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357760Dtb {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(SsResponse ssResponse) {
        Object next;
        if (ssResponse == null) {
            return null;
        }
        List<Header> listHeaders = ssResponse.headers();
        Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
        Iterator<T> it = listHeaders.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.equals(((Header) next).getName(), "X-Tt-Logid", true)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Header header = (Header) next;
        if (header == null) {
            return null;
        }
        return header.getValue();
    }
}
