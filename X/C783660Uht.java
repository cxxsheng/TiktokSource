package X;

import android.os.Looper;
import com.GlobalProxyLancet;

/* renamed from: X.0Uht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783660Uht {
    public static void LIZ() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
        } else {
            throw new IllegalStateException("Must be called from the main thread.");
        }
    }
}
