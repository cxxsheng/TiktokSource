package X;

import android.net.Uri;
import android.text.TextUtils;

/* renamed from: X.05kP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1482205kP {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        return TextUtils.equals("microapp", Uri.parse(str).getHost());
    }

    public static boolean LIZ(String str) {
        if (str == null || str.length() <= 0) {
            return false;
        }
        String host = Uri.parse(str).getHost();
        if (!TextUtils.equals("microapp", host) && !TextUtils.equals("microgame", host)) {
            return false;
        }
        return true;
    }
}
