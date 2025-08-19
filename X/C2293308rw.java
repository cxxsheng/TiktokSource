package X;

import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08rw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2293308rw {
    @JvmStatic
    public static final String LIZ(int i) {
        StringBuilder sb = new StringBuilder();
        int i2 = i / 3600000;
        int i3 = (i / 60000) % 60;
        int i4 = ((i % 3600000) % 60000) / 1000;
        if (i2 > 0) {
            if (i2 >= 10) {
                sb.append(i2);
            } else {
                sb.append(0);
                sb.append(i2);
            }
            sb.append(Constants.COLON_SEPARATOR);
        }
        if (i3 >= 10) {
            sb.append(i3);
        } else if (i3 > 0) {
            sb.append(0);
            sb.append(i3);
        } else {
            sb.append("00");
        }
        sb.append(Constants.COLON_SEPARATOR);
        if (i4 >= 10) {
            sb.append(i4);
        } else if (i4 > 0) {
            sb.append(0);
            sb.append(i4);
        } else {
            sb.append("00");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
