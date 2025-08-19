package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.LoadStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ddc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264571Ddc<T> {
    public final T LIZ;
    public final LoadStatus LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2264571Ddc)) {
            return false;
        }
        C2264571Ddc c2264571Ddc = (C2264571Ddc) obj;
        return Intrinsics.areEqual(this.LIZ, c2264571Ddc.LIZ) && this.LIZIZ == c2264571Ddc.LIZIZ;
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        return ((t2 == null ? 0 : t2.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StepResult(data=");
        sb.append(this.LIZ);
        sb.append(", loadStatus=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2264571Ddc(T t2, LoadStatus loadStatus) {
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        this.LIZ = t2;
        this.LIZIZ = loadStatus;
    }
}
