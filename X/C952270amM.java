package X;

import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0amM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C952270amM {
    static {
        new SimpleDateFormat("yyyy-MM-dd");
    }

    public static String LIZ(long j) {
        StringBuilder sb = new StringBuilder();
        long j2 = 3600000;
        long j3 = j / j2;
        long j4 = 60000;
        long j5 = (j / j4) % 60;
        long j6 = ((j % j2) % j4) / 1000;
        if (j3 > 0) {
            if (j3 >= 10) {
                sb.append(j3);
            } else {
                sb.append(0);
                sb.append(j3);
            }
            sb.append(Constants.COLON_SEPARATOR);
        } else {
            sb.append("00:");
        }
        if (j5 >= 10) {
            sb.append(j5);
        } else if (j5 > 0) {
            sb.append(0);
            sb.append(j5);
        } else {
            sb.append("00");
        }
        sb.append(Constants.COLON_SEPARATOR);
        if (j6 >= 10) {
            sb.append(j6);
        } else if (j6 > 0) {
            sb.append(0);
            sb.append(j6);
        } else {
            sb.append("00");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "finalTimerString.toString()");
        return string;
    }
}
