package X;

import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q9y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670070Q9y {
    public final long LIZ;
    public final int LIZIZ;
    public final ClientUIInfo LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C670070Q9y)) {
            return false;
        }
        C670070Q9y c670070Q9y = (C670070Q9y) obj;
        return this.LIZ == c670070Q9y.LIZ && this.LIZIZ == c670070Q9y.LIZIZ && Intrinsics.areEqual(this.LIZJ, c670070Q9y.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        ClientUIInfo clientUIInfo = this.LIZJ;
        return i + (clientUIInfo == null ? 0 : clientUIInfo.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLinkClientUIInfoChangeEvent(roomId=");
        sb.append(this.LIZ);
        sb.append(", uiLayout=");
        sb.append(this.LIZIZ);
        sb.append(", clientUIInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C670070Q9y(long j, int i, ClientUIInfo clientUIInfo) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = clientUIInfo;
    }
}
