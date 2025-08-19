package X;

import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.07Z1, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07Z1 {
    public final String LIZ;

    public C07Z1(StackTraceElement[] stackTraceElementArr) {
        System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb.append("  at ");
            sb.append(stackTraceElement.getClassName());
            sb.append(".");
            sb.append(stackTraceElement.getMethodName());
            sb.append("(");
            sb.append(stackTraceElement.getFileName());
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(stackTraceElement.getLineNumber());
            sb.append(")\n");
        }
        this.LIZ = sb.toString();
    }
}
