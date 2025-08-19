package X;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0200, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0200<T> {
    public final WeakReference<T> LIZ;

    public final int hashCode() {
        T t2 = this.LIZ.get();
        if (t2 == null) {
            return 0;
        }
        return t2.hashCode();
    }

    public AnonymousClass0200(T t2) {
        this.LIZ = new WeakReference<>(t2);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            cls = null;
        } else {
            cls = obj.getClass();
        }
        if (!Intrinsics.areEqual(AnonymousClass0200.class, cls)) {
            return false;
        }
        if (obj != null) {
            if (Intrinsics.areEqual(this.LIZ.get(), ((AnonymousClass0200) obj).LIZ.get())) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.cut_imageloader_fresco_dmt.WeakWrapper<*>");
    }
}
