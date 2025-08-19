package X;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01tC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C517501tC {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(List list) {
        if (list != null && !list.isEmpty()) {
            HashSet hashSet = new HashSet();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                for (String str : (String[]) StringsKt__StringsKt.split$default((CharSequence) list.get(i), new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null).toArray(new String[0])) {
                    if (str.length() != 0) {
                        hashSet.add(Integer.valueOf(str));
                    }
                }
            }
            if (hashSet.isEmpty()) {
                return "";
            }
            ArrayList arrayList = new ArrayList(hashSet);
            Collections.sort(arrayList);
            StringBuilder sb = new StringBuilder();
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                sb.append(((Number) arrayList.get(i2)).intValue());
                if (i2 != arrayList.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            return sb.toString();
        }
        return null;
    }
}
