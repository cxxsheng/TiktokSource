package X;

import com.ss.android.ugc.aweme.im.sdk.notification.reform.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.notification.reform.NotificationWindow;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cpl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246621Cpl {
    public static volatile boolean LIZ;

    public static void LIZ(boolean z, String id, InterfaceC2246661Cpp callback) {
        NotificationWindow notificationWindow;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (z) {
            notificationWindow = NotificationManager.LIZIZ;
        } else {
            notificationWindow = NotificationManager.LIZJ;
        }
        NotificationManager.LIZ = new WeakReference<>(notificationWindow);
        if (notificationWindow != null) {
            notificationWindow.LJ(callback, id);
        } else {
            callback.LIZ();
        }
        if (z) {
            NotificationManager.LIZIZ = null;
        } else {
            NotificationManager.LIZJ = null;
        }
    }
}
