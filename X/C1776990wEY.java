package X;

import android.content.Context;
import androidx.core.content.PermissionChecker;

/* renamed from: X.0wEY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776990wEY implements InterfaceC1777000wEZ {
    @Override // X.InterfaceC1777000wEZ
    public final boolean LIZ(Context context, String str) {
        if (PermissionChecker.LIZIZ(context, str) == 0) {
            return true;
        }
        return false;
    }
}
