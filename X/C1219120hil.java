package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hil, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219120hil {
    public final int LIZ;
    public final InterfaceC537170KvI LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1219120hil)) {
            return false;
        }
        C1219120hil c1219120hil = (C1219120hil) obj;
        return this.LIZ == c1219120hil.LIZ && Intrinsics.areEqual(this.LIZIZ, c1219120hil.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        InterfaceC537170KvI interfaceC537170KvI = this.LIZIZ;
        return i + (interfaceC537170KvI == null ? 0 : interfaceC537170KvI.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetTaskDownloadInfoEvent(webViewHash=");
        sb.append(this.LIZ);
        sb.append(", iReturn=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1219120hil(int i, InterfaceC537170KvI interfaceC537170KvI) {
        this.LIZ = i;
        this.LIZIZ = interfaceC537170KvI;
    }
}
