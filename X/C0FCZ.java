package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FCZ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FCZ implements InterfaceC390350FCc {
    public final int LIZIZ;

    public final int hashCode() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AndroidPointerIcon(type=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FCZ(int i) {
        this.LIZIZ = i;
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
        if (!Intrinsics.areEqual(C0FCZ.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        if (this.LIZIZ == ((C0FCZ) obj).LIZIZ) {
            return true;
        }
        return false;
    }
}
