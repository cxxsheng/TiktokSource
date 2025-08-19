package X;

import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HVg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446290HVg {
    public final int LIZ;
    public final Intent LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C446290HVg)) {
            return false;
        }
        C446290HVg c446290HVg = (C446290HVg) obj;
        return this.LIZ == c446290HVg.LIZ && Intrinsics.areEqual(this.LIZIZ, c446290HVg.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Intent intent = this.LIZIZ;
        return i + (intent == null ? 0 : intent.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LaunchComponent(componentType=");
        sb.append(this.LIZ);
        sb.append(", intent=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C446290HVg(int i, Intent intent) {
        this.LIZ = i;
        this.LIZIZ = intent;
    }
}
