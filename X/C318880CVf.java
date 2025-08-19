package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318880CVf {
    public final String LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318880CVf)) {
            return false;
        }
        C318880CVf c318880CVf = (C318880CVf) obj;
        return Intrinsics.areEqual(this.LIZ, c318880CVf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c318880CVf.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebViewClearDataEvent(scene=");
        sb.append(this.LIZ);
        sb.append(", activityHashCode=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318880CVf() {
        this(null, null);
    }

    public C318880CVf(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
