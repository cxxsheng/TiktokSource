package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423000GbX {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Map params, String host) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(host, "host");
        StringBuilder sb = new StringBuilder(host);
        if (!params.isEmpty()) {
            sb.append("?");
            int i = 0;
            for (Map.Entry entry : params.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (!C1020003s3.LIZIZ(str) && !C1020003s3.LIZIZ(str2)) {
                    if (i == 0) {
                        sb.append(str);
                        sb.append("=");
                        sb.append(str2);
                    } else {
                        sb.append("&");
                        sb.append(str);
                        sb.append("=");
                        sb.append(str2);
                    }
                }
                i++;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "urlBuilder.toString()");
        return string;
    }
}
