package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yCq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1852810yCq {
    public final List<BaseInfo> LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1852810yCq)) {
            return false;
        }
        C1852810yCq c1852810yCq = (C1852810yCq) obj;
        return Intrinsics.areEqual(this.LIZ, c1852810yCq.LIZ) && this.LIZIZ == c1852810yCq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1852810yCq.LIZJ) && this.LIZLLL == c1852810yCq.LIZLLL && Intrinsics.areEqual(this.LJ, c1852810yCq.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31;
        String str2 = this.LJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkylightRequest(datas=");
        sb.append(this.LIZ);
        sb.append(", forceScrollToTop=");
        sb.append(this.LIZIZ);
        sb.append(", from=");
        sb.append(this.LIZJ);
        sb.append(", priority=");
        sb.append(this.LIZLLL);
        sb.append(", failText=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1852810yCq(String str, int i, boolean z, List datas, String str2) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        this.LIZ = datas;
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LIZLLL = i;
        this.LJ = str2;
    }
}
