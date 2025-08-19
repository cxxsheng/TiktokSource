package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16JI, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16JI {
    public final int LIZ;
    public final int LIZIZ;
    public final Bundle LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16JI)) {
            return false;
        }
        C16JI c16ji = (C16JI) obj;
        return this.LIZ == c16ji.LIZ && this.LIZIZ == c16ji.LIZIZ && Intrinsics.areEqual(this.LIZJ, c16ji.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Bundle bundle = this.LIZJ;
        return i + (bundle == null ? 0 : bundle.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoRouterConfig(enterAnim=");
        sb.append(this.LIZ);
        sb.append(", exitAnim=");
        sb.append(this.LIZIZ);
        sb.append(", args=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C16JI() {
        this(-1, -1, null);
    }

    public C16JI(int i, int i2, Bundle bundle) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = bundle;
    }
}
