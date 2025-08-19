package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l6r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349380l6r {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1349380l6r() {
        String str = null;
        this(str, str, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1349380l6r)) {
            return false;
        }
        C1349380l6r c1349380l6r = (C1349380l6r) obj;
        return Intrinsics.areEqual(this.LIZ, c1349380l6r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1349380l6r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1349380l6r.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateCardMvInfoModel(isAigcMv=");
        sb.append(this.LIZ);
        sb.append(", mvId=");
        sb.append(this.LIZIZ);
        sb.append(", mvType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1349380l6r(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }

    public /* synthetic */ C1349380l6r(String str, String str2, int i) {
        this((i & 1) != 0 ? null : str, (String) null, (i & 4) != 0 ? null : str2);
    }
}
