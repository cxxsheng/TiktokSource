package X;

import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;

/* renamed from: X.0swQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650430swQ implements InterfaceC2285071EPm {
    public final WeakReference<Fragment> LIZ;

    @Override // X.InterfaceC2285071EPm
    public final boolean LIZ() {
        if (this.LIZ.get() == null) {
            return true;
        }
        return !r1.isVisible();
    }

    public C1650430swQ(Fragment fragment) {
        this.LIZ = new WeakReference<>(fragment);
    }
}
