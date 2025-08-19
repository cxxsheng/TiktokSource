package X;

import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345650l0q {
    public final int LIZ;
    public final int LIZIZ;
    public final Intent LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1345650l0q)) {
            return false;
        }
        C1345650l0q c1345650l0q = (C1345650l0q) obj;
        return this.LIZ == c1345650l0q.LIZ && this.LIZIZ == c1345650l0q.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1345650l0q.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Intent intent = this.LIZJ;
        return i + (intent == null ? 0 : intent.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnActivityResultEvent(requestCode=");
        sb.append(this.LIZ);
        sb.append(", resultCode=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1345650l0q(int i, int i2, Intent intent) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = intent;
    }
}
