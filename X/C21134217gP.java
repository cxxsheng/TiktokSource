package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.aio.channel.js.model.BytesContentType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17gP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21134217gP<T> extends AbstractC21134717gU<T> {
    public final String LIZ;
    public final T LIZIZ;
    public final BytesContentType LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21134217gP)) {
            return false;
        }
        C21134217gP c21134217gP = (C21134217gP) obj;
        return Intrinsics.areEqual(this.LIZ, c21134217gP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21134217gP.LIZIZ) && this.LIZJ == c21134217gP.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        T t2 = this.LIZIZ;
        return ((iHashCode + (t2 == null ? 0 : t2.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(channelId=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", contentType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC21135017gX
    public final String LIZ() {
        return this.LIZ;
    }

    public C21134217gP(String channelId, T t2, BytesContentType contentType) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.LIZ = channelId;
        this.LIZIZ = t2;
        this.LIZJ = contentType;
    }
}
