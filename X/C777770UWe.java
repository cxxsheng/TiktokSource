package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.teen.profile.intro.viewmodel.Status;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777770UWe<Resp> {
    public final Resp LIZ;
    public final Status LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777770UWe)) {
            return false;
        }
        C777770UWe c777770UWe = (C777770UWe) obj;
        return Intrinsics.areEqual(this.LIZ, c777770UWe.LIZ) && this.LIZIZ == c777770UWe.LIZIZ;
    }

    public final int hashCode() {
        Resp resp = this.LIZ;
        return ((resp == null ? 0 : resp.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenAgeRespMsg(resp=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777770UWe(Resp resp, Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = resp;
        this.LIZIZ = status;
    }
}
