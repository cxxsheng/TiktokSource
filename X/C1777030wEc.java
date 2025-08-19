package X;

import android.content.Context;
import androidx.core.content.PermissionChecker;

/* renamed from: X.0wEc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777030wEc implements InterfaceC1777050wEe {
    @Override // X.InterfaceC1777050wEe
    public final boolean LIZ(Context context, String str) {
        if (PermissionChecker.LIZIZ(context, str) == 0) {
            return true;
        }
        return false;
    }
}
