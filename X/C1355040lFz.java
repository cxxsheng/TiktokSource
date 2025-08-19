package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355040lFz {
    public final boolean LIZ;
    public Effect LIZIZ;
    public Effect LIZJ;

    public C1355040lFz() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1355040lFz)) {
            return false;
        }
        C1355040lFz c1355040lFz = (C1355040lFz) obj;
        return this.LIZ == c1355040lFz.LIZ && Intrinsics.areEqual(this.LIZIZ, c1355040lFz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1355040lFz.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Effect effect = this.LIZIZ;
        int iHashCode = (i + (effect == null ? 0 : effect.hashCode())) * 31;
        Effect effect2 = this.LIZJ;
        return iHashCode + (effect2 != null ? effect2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextTemplateShowConfig(enableGif=");
        sb.append(this.LIZ);
        sb.append(", delaySelect=");
        sb.append(this.LIZIZ);
        sb.append(", delayAutoSelect=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1355040lFz(int i) {
        this.LIZ = true;
        this.LIZIZ = null;
        this.LIZJ = null;
    }
}
