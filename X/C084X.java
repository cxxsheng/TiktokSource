package X;

import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084X, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C084X {
    public final int LIZ;
    public final Intent LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C084X)) {
            return false;
        }
        C084X c084x = (C084X) obj;
        return this.LIZ == c084x.LIZ && Intrinsics.areEqual(this.LIZIZ, c084x.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Intent intent = this.LIZIZ;
        return i + (intent == null ? 0 : intent.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChooseMusicResult(resultCode=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C084X(int i, Intent intent) {
        this.LIZ = i;
        this.LIZIZ = intent;
    }
}
