package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LKt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C545480LKt {
    public final Effect LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C545480LKt)) {
            return false;
        }
        C545480LKt c545480LKt = (C545480LKt) obj;
        return Intrinsics.areEqual(this.LIZ, c545480LKt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c545480LKt.LIZIZ);
    }

    public final int hashCode() {
        Effect effect = this.LIZ;
        int iHashCode = (effect == null ? 0 : effect.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectOnNextResult(effect=");
        sb.append(this.LIZ);
        sb.append(", errorToast=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C545480LKt(Effect effect, String str) {
        this.LIZ = effect;
        this.LIZIZ = str;
    }
}
