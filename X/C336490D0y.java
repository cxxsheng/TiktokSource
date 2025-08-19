package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D0y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336490D0y {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C336490D0y)) {
            return false;
        }
        C336490D0y c336490D0y = (C336490D0y) obj;
        return Intrinsics.areEqual(this.LIZ, c336490D0y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c336490D0y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c336490D0y.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TriggerMarketingServiceActionHandlerParam(action=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", pageId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C336490D0y() {
        this(null, null, null);
    }

    public C336490D0y(String str, Integer num, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
    }
}
