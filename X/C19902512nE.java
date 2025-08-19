package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.common.utils.DiversionFromAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12nE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19902512nE {
    public final DiversionFromAction LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19902512nE)) {
            return false;
        }
        C19902512nE c19902512nE = (C19902512nE) obj;
        return this.LIZ == c19902512nE.LIZ && Intrinsics.areEqual(this.LIZIZ, c19902512nE.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(fromAction=");
        sb.append(this.LIZ);
        sb.append(", miniPage=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19902512nE(DiversionFromAction fromAction, String str) {
        Intrinsics.checkNotNullParameter(fromAction, "fromAction");
        this.LIZ = fromAction;
        this.LIZIZ = str;
    }
}
