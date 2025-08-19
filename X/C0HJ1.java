package X;

import android.os.Build;

/* renamed from: X.0HJ1, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HJ1 {
    public static final String LIZ;

    static {
        boolean z;
        StringBuilder sb = new StringBuilder("(Linux; Android ");
        sb.append(Build.VERSION.RELEASE);
        String str = Build.MODEL;
        if (!str.isEmpty() && "REL".equals(Build.VERSION.CODENAME)) {
            sb.append("; ");
            sb.append(str);
            z = true;
        } else {
            z = false;
        }
        if (!Build.ID.isEmpty()) {
            if (!z) {
                sb.append("; ");
            }
            sb.append(" Build/");
            sb.append(Build.ID);
        }
        sb.append(") Mobile PIA/2.0.0");
        LIZ = sb.toString();
    }
}
