package X;

import Y.ARunnableS0S0310100_27;
import android.app.Dialog;
import java.lang.ref.WeakReference;

/* renamed from: X.0ipK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261630ipK extends AbstractC1261450ip2<Dialog> {
    public final void LIZ(Dialog dialog, boolean z) {
        if (C1261570ipE.LIZIZ() && C1261510ip8.LJ) {
            C440490H8y.LIZJ().post(new ARunnableS0S0310100_27(this, System.currentTimeMillis(), new WeakReference(dialog), z, 2));
        }
    }
}
