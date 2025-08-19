package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AAE, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AAE {
    public final AbstractC2301711EwQ LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1AAE) && Intrinsics.areEqual(this.LIZ, ((C1AAE) obj).LIZ);
    }

    public final int hashCode() {
        AbstractC2301711EwQ abstractC2301711EwQ = this.LIZ;
        if (abstractC2301711EwQ == null) {
            return 0;
        }
        return abstractC2301711EwQ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomQuickUIData(cardData=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1AAE() {
        this(null);
    }

    public C1AAE(AbstractC2301711EwQ abstractC2301711EwQ) {
        this.LIZ = abstractC2301711EwQ;
    }
}
