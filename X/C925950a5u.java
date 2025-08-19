package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925950a5u {
    public final int LIZ;
    public final OnMessageListener LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C925950a5u)) {
            return false;
        }
        C925950a5u c925950a5u = (C925950a5u) obj;
        return this.LIZ == c925950a5u.LIZ && Intrinsics.areEqual(this.LIZIZ, c925950a5u.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c925950a5u.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WRDSMessageInt(key=");
        sb.append(this.LIZ);
        sb.append(", listener=");
        sb.append(this.LIZIZ);
        sb.append(", subKey=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C925950a5u(int i, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = i;
        this.LIZIZ = listener;
        this.LIZJ = null;
    }
}
