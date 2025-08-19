package X;

import android.os.Build;
import java.util.Locale;

/* renamed from: X.0jVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1288080jVz {
    public static final Locale LIZ = Locale.getDefault();

    public String LIZ() {
        String str = Build.DISPLAY;
        if (str == null) {
            return "unknown";
        }
        return str;
    }
}
