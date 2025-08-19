package X;

import android.app.Activity;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964250b5g {
    public final WeakReference<Activity> LIZ;
    public final int LIZIZ;

    public final int hashCode() {
        return this.LIZIZ;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C964250b5g)) {
            return false;
        }
        C964250b5g c964250b5g = (C964250b5g) obj;
        if (this.LIZIZ != c964250b5g.LIZIZ || this.LIZ.get() != c964250b5g.LIZ.get()) {
            return false;
        }
        return true;
    }

    public C964250b5g(Activity activity, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = new WeakReference<>(activity);
        this.LIZIZ = i;
    }
}
