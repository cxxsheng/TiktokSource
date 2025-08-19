package X;

import android.content.Context;
import androidx.recyclerview.widget.LinearSmoothScroller;

/* renamed from: X.0ZEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900660ZEv extends LinearSmoothScroller {
    public C0ZFX LIZ;

    public C900660ZEv(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int calculateDtToFit(int i, int i2, int i3, int i4, int i5) {
        int iLIZ;
        int i6 = i3 - i;
        C0ZFX c0zfx = this.LIZ;
        if (c0zfx != null) {
            iLIZ = c0zfx.LIZ(i6);
        } else {
            iLIZ = 0;
        }
        return i6 + iLIZ;
    }
}
