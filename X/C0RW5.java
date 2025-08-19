package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RW5, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RW5 {
    public final Effect LIZ;
    public final Effect LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RW5)) {
            return false;
        }
        C0RW5 c0rw5 = (C0RW5) obj;
        return Intrinsics.areEqual(this.LIZ, c0rw5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0rw5.LIZIZ);
    }

    public final int hashCode() {
        Effect effect = this.LIZ;
        int iHashCode = (effect == null ? 0 : effect.hashCode()) * 31;
        Effect effect2 = this.LIZIZ;
        return iHashCode + (effect2 != null ? effect2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerChangeEvent(from=");
        sb.append(this.LIZ);
        sb.append(", to=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0RW5() {
        this(null, null);
    }

    public C0RW5(Effect effect, Effect effect2) {
        this.LIZ = effect;
        this.LIZIZ = effect2;
    }
}
