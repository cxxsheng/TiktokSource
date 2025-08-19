package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.052F, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C052F {
    public final Long LIZ;
    public final String LIZIZ;

    public C052F() {
        this(0L, "");
    }

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZIZ;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        Long l = this.LIZ;
        if (l != null) {
            iHashCode2 = l.hashCode();
        }
        return i + iHashCode2;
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
        if (!Intrinsics.areEqual(C052F.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.room.api.draggablecomponent.DraggableScene");
        C052F c052f = (C052F) obj;
        if (Intrinsics.areEqual(this.LIZ, c052f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c052f.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C052F(Long l, String str) {
        this.LIZ = l;
        this.LIZIZ = str;
    }
}
