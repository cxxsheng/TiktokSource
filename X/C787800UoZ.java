package X;

import android.net.Uri;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0UoZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787800UoZ {
    public static final Map<String, WeakReference<InterfaceC1885680z3r>> LIZ = new HashMap();

    public static boolean isEnableBlurHash() {
        return false;
    }

    public static WeakReference<InterfaceC1885680z3r> getListener(Uri uri) {
        if (uri == null) {
            return null;
        }
        return (WeakReference) ((HashMap) LIZ).get(uri.toString());
    }

    public static void removeListener(Uri uri) {
        if (isEnableBlurHash() && uri != null) {
            ((HashMap) LIZ).remove(uri.toString());
        }
    }

    public static synchronized void putListener(Uri uri, WeakReference<InterfaceC1885680z3r> weakReference) {
        if (uri != null) {
            ((HashMap) LIZ).put(uri.toString(), weakReference);
        }
    }
}
