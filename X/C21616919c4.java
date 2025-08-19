package X;

import android.app.Application;
import androidx.core.content.ContextCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19c4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21616919c4 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String... permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        for (String str : permissions) {
            Application application = C440190H7u.LIZ;
            if (application == null || ContextCompat.checkSelfPermission(application, str) != 0) {
                return false;
            }
        }
        return true;
    }
}
