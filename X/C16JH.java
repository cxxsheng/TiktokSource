package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16JH, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16JH {
    public final int LIZ;
    public final int LIZIZ;
    public final Bundle LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16JH)) {
            return false;
        }
        C16JH c16jh = (C16JH) obj;
        return this.LIZ == c16jh.LIZ && this.LIZIZ == c16jh.LIZIZ && Intrinsics.areEqual(this.LIZJ, c16jh.LIZJ);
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

    public C16JH() {
        this(-1, -1, null);
    }

    public C16JH(int i, int i2, Bundle bundle) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = bundle;
    }
}
