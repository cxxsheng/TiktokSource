package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZYE, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZYE {
    public String LIZ = "";
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public int LJ;

    public final int hashCode() {
        return this.LIZ.hashCode();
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
        if (!Intrinsics.areEqual(C0ZYE.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.player.monitor.PlayerExecuteCostInfo");
        if (Intrinsics.areEqual(this.LIZ, ((C0ZYE) obj).LIZ)) {
            return true;
        }
        return false;
    }
}
