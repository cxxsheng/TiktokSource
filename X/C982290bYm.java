package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982290bYm {
    public final UrlStruct LIZ;
    public final UrlStruct LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C982290bYm)) {
            return false;
        }
        C982290bYm c982290bYm = (C982290bYm) obj;
        return Intrinsics.areEqual(this.LIZ, c982290bYm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c982290bYm.LIZIZ) && this.LIZJ == c982290bYm.LIZJ && this.LIZLLL == c982290bYm.LIZLLL;
    }

    public final int hashCode() {
        UrlStruct urlStruct = this.LIZ;
        int iHashCode = (urlStruct == null ? 0 : urlStruct.hashCode()) * 31;
        UrlStruct urlStruct2 = this.LIZIZ;
        return ((((iHashCode + (urlStruct2 != null ? urlStruct2.hashCode() : 0)) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbySkylightBg(bgImage=");
        sb.append(this.LIZ);
        sb.append(", bgActivity=");
        sb.append(this.LIZIZ);
        sb.append(", bgImagePlaceholder=");
        sb.append(this.LIZJ);
        sb.append(", bgDefault=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C982290bYm(UrlStruct urlStruct, UrlStruct urlStruct2, int i, int i2) {
        this.LIZ = urlStruct;
        this.LIZIZ = urlStruct2;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
