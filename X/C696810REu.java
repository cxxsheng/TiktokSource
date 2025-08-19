package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0REu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696810REu {
    public final Effect LIZ;
    public final Integer LIZIZ;

    public C696810REu() {
        this((Integer) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C696810REu)) {
            return false;
        }
        C696810REu c696810REu = (C696810REu) obj;
        return Intrinsics.areEqual(this.LIZ, c696810REu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c696810REu.LIZIZ);
    }

    public final int hashCode() {
        Effect effect = this.LIZ;
        int iHashCode = (effect == null ? 0 : effect.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChangeDuetLayoutState(effect=");
        sb.append(this.LIZ);
        sb.append(", layoutDirection=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C696810REu(Integer num, int i) {
        this((Effect) null, (i & 2) != 0 ? null : num);
    }

    public C696810REu(Effect effect, Integer num) {
        this.LIZ = effect;
        this.LIZIZ = num;
    }
}
