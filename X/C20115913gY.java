package X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.13gY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20115913gY {
    public static final List<String> LIZ;

    static {
        ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        Intrinsics.checkNotNull(arrayList);
        arrayList.add("TCP_HIT");
        Intrinsics.checkNotNull(arrayList);
        arrayList.add("TCP_MISS");
        Intrinsics.checkNotNull(arrayList);
        arrayList.add("HIT, HIT");
        Intrinsics.checkNotNull(arrayList);
        arrayList.add("HIT, MISS");
        Intrinsics.checkNotNull(arrayList);
        arrayList.add("MISS, HIT");
        Intrinsics.checkNotNull(arrayList);
        arrayList.add("MISS, MISS");
        Intrinsics.checkNotNull(arrayList);
        arrayList.add("HIT");
        Intrinsics.checkNotNull(arrayList);
        arrayList.add("MISS");
        Intrinsics.checkNotNull(arrayList);
        arrayList.add("TCP_MEM_HIT");
        Intrinsics.checkNotNull(arrayList);
        arrayList.add("TCP_REFRESH_HIT");
        Intrinsics.checkNotNull(arrayList);
        arrayList.add("TCP_REFRESH_MISS");
        Intrinsics.checkNotNull(arrayList);
        arrayList.add("TCP_REFRESH_FAIL_HIT");
        Intrinsics.checkNotNull(arrayList);
        arrayList.add("TCP_IMS_HIT");
        Intrinsics.checkNotNull(arrayList);
        arrayList.add("TCP_NEGATIVE_HIT");
    }

    public static int LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        List<String> list = LIZ;
        Intrinsics.checkNotNull(list);
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            Intrinsics.checkNotNull(str);
            if (StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
                List<String> list2 = LIZ;
                Intrinsics.checkNotNull(list2);
                return ((ArrayList) list2).indexOf(str2) + 1;
            }
        }
        return 0;
    }

    public static String LIZIZ(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Intrinsics.checkNotNull(str);
        if (str.length() > i) {
            String strSubstring = str.substring(0, i - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return str;
    }
}
