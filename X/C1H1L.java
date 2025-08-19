package X;

import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1H1L, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1H1L implements Cloneable {
    public boolean a;
    public Bitmap.Config b;
    public int c;

    public final int hashCode() {
        int iHashCode = this.b.hashCode() ^ this.c;
        if (!this.a) {
            return -iHashCode;
        }
        return iHashCode;
    }

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C1H1L clone() {
        try {
            return (C1H1L) super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.can.glc.upl30", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1H1L)) {
            return false;
        }
        C1H1L c1h1l = (C1H1L) obj;
        if (this.a != c1h1l.a || this.b != c1h1l.b || this.c != c1h1l.c) {
            return false;
        }
        return true;
    }
}
