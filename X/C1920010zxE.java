package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920010zxE {
    public final UrlStruct LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;

    public C1920010zxE() {
        this(null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1920010zxE)) {
            return false;
        }
        C1920010zxE c1920010zxE = (C1920010zxE) obj;
        return Intrinsics.areEqual(this.LIZ, c1920010zxE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1920010zxE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1920010zxE.LIZJ);
    }

    public final int hashCode() {
        UrlStruct urlStruct = this.LIZ;
        int iHashCode = (urlStruct == null ? 0 : urlStruct.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlWrapper(urlStruct=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", resId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1920010zxE(UrlStruct urlStruct, int i) {
        this.LIZ = (i & 1) != 0 ? null : urlStruct;
        this.LIZIZ = null;
        this.LIZJ = null;
    }
}
