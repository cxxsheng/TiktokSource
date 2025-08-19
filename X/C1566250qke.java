package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566250qke {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final List<String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1566250qke)) {
            return false;
        }
        C1566250qke c1566250qke = (C1566250qke) obj;
        return Intrinsics.areEqual(this.LIZ, c1566250qke.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1566250qke.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1566250qke.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1566250qke.LIZLLL) && Intrinsics.areEqual(this.LJ, c1566250qke.LJ) && Intrinsics.areEqual(this.LJFF, c1566250qke.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.LJFF;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdBaseLogModel(tag=");
        sb.append(this.LIZ);
        sb.append(", label=");
        sb.append(this.LIZIZ);
        sb.append(", creativeId=");
        sb.append(this.LIZJ);
        sb.append(", logExtra=");
        sb.append(this.LIZLLL);
        sb.append(", groupId=");
        sb.append(this.LJ);
        sb.append(", clickTrackUrlList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1566250qke(String tag, String label, String creativeId, String str, String str2, List<String> list) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        this.LIZ = tag;
        this.LIZIZ = label;
        this.LIZJ = creativeId;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1566250qke(String str, String str2, String str3, String str4, List list, int i) {
        String str5;
        String str6 = str3;
        String str7 = (i & 1) != 0 ? "" : str;
        if ((i & 2) != 0) {
            str5 = "";
        } else {
            str5 = null;
        }
        this(str7, str5, (i & 4) == 0 ? str2 : "", (i & 8) != 0 ? null : str6, (i & 16) == 0 ? str4 : null, (List<String>) list);
    }
}
