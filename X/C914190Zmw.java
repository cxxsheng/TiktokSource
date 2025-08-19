package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zmw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914190Zmw {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Bundle LIZLLL;

    public C914190Zmw() {
        this(null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C914190Zmw)) {
            return false;
        }
        C914190Zmw c914190Zmw = (C914190Zmw) obj;
        return Intrinsics.areEqual(this.LIZ, c914190Zmw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c914190Zmw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c914190Zmw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c914190Zmw.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Bundle bundle = this.LIZLLL;
        return iHashCode3 + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomEnterConfig(eventParams=");
        sb.append(this.LIZ);
        sb.append(", businessLiveParams=");
        sb.append(this.LIZIZ);
        sb.append(", businessExtra=");
        sb.append(this.LIZJ);
        sb.append(", enterBundleParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C914190Zmw(String str, Bundle bundle, int i) {
        str = (i & 4) != 0 ? null : str;
        bundle = (i & 8) != 0 ? null : bundle;
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = str;
        this.LIZLLL = bundle;
    }
}
