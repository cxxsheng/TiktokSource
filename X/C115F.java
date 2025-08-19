package X;

import android.text.TextUtils;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.115F, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C115F {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String s) {
        int i;
        boolean z;
        Intrinsics.checkNotNullParameter(s, "s");
        if (TextUtils.isEmpty(s)) {
            return "";
        }
        int length = s.length() - 1;
        int i2 = 0;
        boolean z2 = false;
        while (i2 <= length) {
            if (!z2) {
                i = i2;
            } else {
                i = length;
            }
            if (Intrinsics.compare((int) s.charAt(i), 32) <= 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z2) {
                if (!z) {
                    z2 = true;
                } else {
                    i2++;
                }
            } else {
                if (!z) {
                    break;
                }
                length--;
            }
        }
        String string = s.subSequence(i2, length + 1).toString();
        StringBuilder sb = new StringBuilder();
        int length2 = string.length();
        for (int i3 = 0; i3 < length2; i3++) {
            sb.append(C2385271IIw.LIZJ(string.charAt(i3)));
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public static String LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < str.length(); i++) {
            String strLIZJ = C2385271IIw.LIZJ(str.charAt(i));
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "toPinyin(...)");
            Character chFirstOrNull = StringsKt___StringsKt.firstOrNull(strLIZJ);
            if (chFirstOrNull != null) {
                arrayList.add(chFirstOrNull);
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, "", null, null, 0, null, null, 62, null);
    }
}
