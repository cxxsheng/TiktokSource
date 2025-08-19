package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.NotificationLite;

/* renamed from: X.0sSP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631820sSP<T> {
    public static final C1631820sSP<Object> LIZIZ = new C1631820sSP<>(null);
    public final Object LIZ;

    public final boolean LIZLLL() {
        return NotificationLite.isError(this.LIZ);
    }

    public final Throwable LIZIZ() {
        Object obj = this.LIZ;
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    public final T LIZJ() {
        Object obj = this.LIZ;
        if (obj != null && !NotificationLite.isError(obj)) {
            return (T) this.LIZ;
        }
        return null;
    }

    public final boolean LJ() {
        Object obj = this.LIZ;
        if (obj != null && !NotificationLite.isError(obj)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.LIZ;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        Object obj = this.LIZ;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (NotificationLite.isError(obj)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OnErrorNotification[");
            sb.append(NotificationLite.getError(obj));
            sb.append("]");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("OnNextNotification[");
        sb2.append(this.LIZ);
        sb2.append("]");
        return StringBuilderCache.release(sb2);
    }

    public C1631820sSP(Object obj) {
        this.LIZ = obj;
    }

    public static <T> C1631820sSP<T> LIZ(Throwable th) {
        ObjectHelper.requireNonNull(th, "error is null");
        return new C1631820sSP<>(NotificationLite.error(th));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1631820sSP) {
            return ObjectHelper.LIZ(this.LIZ, ((C1631820sSP) obj).LIZ);
        }
        return false;
    }
}
