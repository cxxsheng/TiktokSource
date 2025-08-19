package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RW4, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RW4 {
    public final Effect LIZ;
    public final int LIZIZ;

    public C0RW4() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RW4)) {
            return false;
        }
        C0RW4 c0rw4 = (C0RW4) obj;
        return Intrinsics.areEqual(this.LIZ, c0rw4.LIZ) && this.LIZIZ == c0rw4.LIZIZ;
    }

    public final int hashCode() {
        Effect effect = this.LIZ;
        return ((effect == null ? 0 : effect.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiSticker(effect=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0RW4(int i) {
        this(-1, null);
    }

    public C0RW4(int i, Effect effect) {
        this.LIZ = effect;
        this.LIZIZ = i;
    }
}
