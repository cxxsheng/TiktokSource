package X;

import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Ty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1911507Ty {
    public static final SimpleDateFormat LIZ = new SimpleDateFormat("yyyy-MM-dd");

    public static boolean LIZ(long j) {
        SimpleDateFormat simpleDateFormat = LIZ;
        return Intrinsics.areEqual(simpleDateFormat.format(new Date(j)), simpleDateFormat.format(new Date()));
    }

    public static String LIZIZ(long j) {
        StringBuilder sb = new StringBuilder();
        long j2 = 60000;
        long j3 = j / j2;
        long j4 = ((j % 3600000) % j2) / 1000;
        if (j3 >= 10) {
            sb.append(j3);
        } else if (j3 > 0) {
            sb.append(0);
            sb.append(j3);
        } else {
            sb.append("00");
        }
        sb.append(Constants.COLON_SEPARATOR);
        if (j4 >= 10) {
            sb.append(j4);
        } else if (j4 > 0) {
            sb.append(0);
            sb.append(j4);
        } else {
            sb.append("00");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String LIZJ(long j) {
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
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
