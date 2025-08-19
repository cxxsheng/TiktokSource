package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UMU, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UMU {
    public final int hashCode() {
        throw null;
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
        if (!Intrinsics.areEqual(C0UMU.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.xr.business.effect.data.PropsEffectModel");
        obj.getClass();
        if (Intrinsics.areEqual((Object) null, (Object) null)) {
            return true;
        }
        return false;
    }
}
