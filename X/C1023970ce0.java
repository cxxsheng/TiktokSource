package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ce0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023970ce0 {
    public final Fragment LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1023970ce0)) {
            return false;
        }
        C1023970ce0 c1023970ce0 = (C1023970ce0) obj;
        return Intrinsics.areEqual(this.LIZ, c1023970ce0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1023970ce0.LIZIZ) && this.LIZJ == c1023970ce0.LIZJ;
    }

    public final int hashCode() {
        Fragment fragment = this.LIZ;
        int iHashCode = (fragment == null ? 0 : fragment.hashCode()) * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataProcessorParams(fragment=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", isStoryListSupported=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1023970ce0(Fragment fragment, String str, boolean z) {
        this.LIZ = fragment;
        this.LIZIZ = str;
        this.LIZJ = z;
    }
}
