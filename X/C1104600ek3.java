package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ek3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104600ek3 {
    public final List<String> LIZ;
    public final List<C1105170eky> LIZIZ;
    public final C0XV2 LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final C1104920ekZ LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104600ek3)) {
            return false;
        }
        C1104600ek3 c1104600ek3 = (C1104600ek3) obj;
        return Intrinsics.areEqual(this.LIZ, c1104600ek3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104600ek3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1104600ek3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1104600ek3.LIZLLL) && Intrinsics.areEqual(this.LJ, c1104600ek3.LJ) && Intrinsics.areEqual(this.LJFF, c1104600ek3.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<C1105170eky> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        C0XV2 c0xv2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0xv2 == null ? 0 : c0xv2.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1104920ekZ c1104920ekZ = this.LJFF;
        return iHashCode5 + (c1104920ekZ != null ? c1104920ekZ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubmitResp(schemas=");
        sb.append(this.LIZ);
        sb.append(", instances=");
        sb.append(this.LIZIZ);
        sb.append(", caption=");
        sb.append(this.LIZJ);
        sb.append(", toast=");
        sb.append(this.LIZLLL);
        sb.append(", audioUrl=");
        sb.append(this.LJ);
        sb.append(", provideTask=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1104600ek3(List list, List list2, C0XV2 c0xv2, String str, String str2) {
        this(list, list2, c0xv2, str, str2, null);
    }

    public C1104600ek3(List<String> schemas, List<C1105170eky> list, C0XV2 c0xv2, String str, String str2, C1104920ekZ c1104920ekZ) {
        Intrinsics.checkNotNullParameter(schemas, "schemas");
        this.LIZ = schemas;
        this.LIZIZ = list;
        this.LIZJ = c0xv2;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = c1104920ekZ;
    }
}
