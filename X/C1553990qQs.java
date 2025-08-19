package X;

import android.content.Intent;

/* renamed from: X.0qQs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553990qQs {
    public static final void LIZ(C1554520qRj c1554520qRj, Intent intent) {
        if (c1554520qRj.LIZIZ.LJIJI) {
            intent.putExtra("commerce_enter_from", "splash");
            if (AnonymousClass0151.LIZ(16)) {
                intent.putExtra("bundle_auto_play_audio", true);
                return;
            }
            return;
        }
        intent.putExtra("commerce_enter_from", "feedad");
        if (!AnonymousClass0151.LIZ(1)) {
            return;
        }
        intent.putExtra("bundle_auto_play_audio", true);
    }
}
