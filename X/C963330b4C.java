package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963330b4C implements InterfaceC374110Ees {
    public final Drawable LIZ;
    public final boolean LIZIZ;

    public C963330b4C() {
        this((Drawable) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963330b4C)) {
            return false;
        }
        C963330b4C c963330b4C = (C963330b4C) obj;
        return Intrinsics.areEqual(this.LIZ, c963330b4C.LIZ) && this.LIZIZ == c963330b4C.LIZIZ;
    }

    public final int hashCode() {
        Drawable drawable = this.LIZ;
        return ((drawable == null ? 0 : drawable.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomInputState(background=");
        sb.append(this.LIZ);
        sb.append(", resetKeyListener=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C963330b4C(Drawable drawable, int i) {
        this((i & 1) != 0 ? null : drawable, false);
    }

    public C963330b4C(Drawable drawable, boolean z) {
        this.LIZ = drawable;
        this.LIZIZ = z;
    }
}
