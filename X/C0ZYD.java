package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZYD, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZYD implements Comparable<C0ZYD> {
    public final InterfaceC905580ZXt a;

    public final int hashCode() {
        return this.a.hashCode();
    }

    public C0ZYD(InterfaceC905580ZXt listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C0ZYD c0zyd) {
        C0ZYD other = c0zyd;
        Intrinsics.checkNotNullParameter(other, "other");
        return this.a.hashCode() - other.a.hashCode();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C0ZYD.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.player.LivePlayerEventController.ListenerInfo");
        if (Intrinsics.areEqual(this.a, ((C0ZYD) obj).a)) {
            return true;
        }
        return false;
    }
}
