package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925960a5v {
    public final String LIZ;
    public final OnMessageListener LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C925960a5v)) {
            return false;
        }
        C925960a5v c925960a5v = (C925960a5v) obj;
        return Intrinsics.areEqual(this.LIZ, c925960a5v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c925960a5v.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c925960a5v.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WRDSMessageStr(key=");
        sb.append(this.LIZ);
        sb.append(", listener=");
        sb.append(this.LIZIZ);
        sb.append(", subKey=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C925960a5v(String str, OnMessageListener listener, String str2) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = str;
        this.LIZIZ = listener;
        this.LIZJ = str2;
    }
}
