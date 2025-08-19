package X;

import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yYY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866270yYY {
    public final int LIZ;
    public final int LIZIZ;
    public final Intent LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1866270yYY)) {
            return false;
        }
        C1866270yYY c1866270yYY = (C1866270yYY) obj;
        return this.LIZ == c1866270yYY.LIZ && this.LIZIZ == c1866270yYY.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1866270yYY.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Intent intent = this.LIZJ;
        return i + (intent == null ? 0 : intent.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityResultEvent(requestCode=");
        sb.append(this.LIZ);
        sb.append(", resultCode=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1866270yYY(int i, int i2, Intent intent) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = intent;
    }
}
