package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C772130UAm {
    public final Effect LIZ;
    public final boolean LIZIZ = true;
    public final boolean LIZJ = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C772130UAm)) {
            return false;
        }
        C772130UAm c772130UAm = (C772130UAm) obj;
        return Intrinsics.areEqual(this.LIZ, c772130UAm.LIZ) && this.LIZIZ == c772130UAm.LIZIZ && this.LIZJ == c772130UAm.LIZJ;
    }

    public final int hashCode() {
        Effect effect = this.LIZ;
        return ((((effect == null ? 0 : effect.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateEntranceEvent(selectedEffect=");
        sb.append(this.LIZ);
        sb.append(", show=");
        sb.append(this.LIZIZ);
        sb.append(", forceUpdate=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C772130UAm(Effect effect) {
        this.LIZ = effect;
    }
}
