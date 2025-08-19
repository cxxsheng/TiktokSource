package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MQN, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MQN {
    public final String LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public C0MQP LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MQN)) {
            return false;
        }
        C0MQN c0mqn = (C0MQN) obj;
        return Intrinsics.areEqual(this.LIZ, c0mqn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0mqn.LIZIZ) && this.LIZJ == c0mqn.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0mqn.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PickerSectionHeaderState(headId=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", isSelectAll=");
        sb.append(this.LIZJ);
        sb.append(", config=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0MQN(String headId, String str, boolean z, C0MQP config) {
        Intrinsics.checkNotNullParameter(headId, "headId");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = headId;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = config;
    }

    public /* synthetic */ C0MQN(String str, String str2, C0MQP c0mqp, int i) {
        this(str, (i & 2) != 0 ? null : str2, false, (i & 8) != 0 ? new C0MQP(false) : c0mqp);
    }
}
