package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bkr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301380Bkr {
    public final int LIZ;
    public final Bundle LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C301380Bkr)) {
            return false;
        }
        C301380Bkr c301380Bkr = (C301380Bkr) obj;
        return this.LIZ == c301380Bkr.LIZ && Intrinsics.areEqual(this.LIZIZ, c301380Bkr.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Bundle bundle = this.LIZIZ;
        return i + (bundle == null ? 0 : bundle.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MirrorEvent(state=");
        sb.append(this.LIZ);
        sb.append(", bundle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C301380Bkr(int i, Bundle bundle) {
        this.LIZ = i;
        this.LIZIZ = bundle;
    }
}
