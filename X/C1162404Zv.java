package X;

import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Zv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1162404Zv {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(long j) {
        if (j > 0) {
            StringBuilder sb = new StringBuilder();
            if (j > 3600000) {
                long j2 = j / 3600000;
                j -= 3600000 * j2;
                if (j2 <= 9) {
                    sb.append(0);
                }
                sb.append(j2);
                sb.append(Constants.COLON_SEPARATOR);
            }
            long j3 = j / 60000;
            long j4 = j - (60000 * j3);
            if (j3 <= 9) {
                sb.append(0);
            }
            sb.append(j3);
            sb.append(Constants.COLON_SEPARATOR);
            long j5 = j4 / 1000;
            if (j5 <= 9) {
                sb.append(0);
            }
            sb.append(j5);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return "";
    }
}
