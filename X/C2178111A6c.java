package X;

import android.text.TextUtils;

/* renamed from: X.1A6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178111A6c implements InterfaceC1291920jcB {
    public boolean LIZ;
    public String LIZIZ;

    public final void LIZ(String str) {
        if (this.LIZ && TextUtils.equals(this.LIZIZ, str)) {
            C2178161A6h c2178161A6h = C2178181A6j.LIZ;
            if (c2178161A6h.LIZIZ.decrementAndGet() == 0) {
                c2178161A6h.LIZJ.sendEmptyMessage(2);
            }
            this.LIZ = false;
        }
    }
}
