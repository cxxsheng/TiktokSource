package X;

import android.app.Application;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0idB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254100idB {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(SsResponse ssResponse) {
        Object next;
        List<Header> listHeaders = ssResponse.headers();
        Intrinsics.checkNotNullExpressionValue(listHeaders, "headers(...)");
        Iterator<T> it = listHeaders.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Header) next).getName(), "ug_traf_cfgs")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Header header = (Header) next;
        if (header == null) {
            return;
        }
        String value = header.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        for (String str : StringsKt__StringsKt.split$default((CharSequence) value, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "traf_cus_switch=", false, 2, null)) {
                String strSubstring = str.substring(16);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                boolean zAreEqual = Intrinsics.areEqual(strSubstring, "on");
                Application application = C1254020id3.LIZ;
                C1254020id3.LJIIJ = zAreEqual;
                C1254210idM.LIZIZ.storeBoolean("KEVA_KEY_ROUTE_OUT_CONTROL_SWITCH", zAreEqual);
                return;
            }
        }
    }
}
