package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0naf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444740naf {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public String LJ;
    public Long LJFF;
    public boolean LJI;
    public boolean LJII;
    public Map<String, String> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1444740naf)) {
            return false;
        }
        C1444740naf c1444740naf = (C1444740naf) obj;
        return this.LIZ == c1444740naf.LIZ && Intrinsics.areEqual(this.LIZIZ, c1444740naf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1444740naf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1444740naf.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewTopicUIModel(isUIHighlight=");
        sb.append(this.LIZ);
        sb.append(", shortTopicContent=");
        sb.append(this.LIZIZ);
        sb.append(", topicContent=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1444740naf(boolean z, String str, String str2, String str3) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
