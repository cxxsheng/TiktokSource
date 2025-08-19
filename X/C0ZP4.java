package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZP4, reason: invalid class name */
/* loaded from: classes16.dex */
public abstract class C0ZP4 {
    public static final C0ZP5 LIZ = C0ZP6.LIZ("preview");
    public static final C0ZP5 LIZIZ = C0ZP6.LIZ("inner_draw");

    public abstract String LIZ();

    public final String toString() {
        return LIZ();
    }

    public final int hashCode() {
        return LIZ().hashCode();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.roomplayer.PlayerScene");
        if (Intrinsics.areEqual(LIZ(), ((C0ZP5) obj).LIZJ)) {
            return true;
        }
        return false;
    }
}
