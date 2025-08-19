package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554480qRf {
    public final C1554000qQt LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Map<String, Object> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1554480qRf() {
        this((C1554000qQt) null, (String) (0 == true ? 1 : 0), 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1554480qRf)) {
            return false;
        }
        C1554480qRf c1554480qRf = (C1554480qRf) obj;
        return Intrinsics.areEqual(this.LIZ, c1554480qRf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1554480qRf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1554480qRf.LIZJ);
    }

    public final int hashCode() {
        C1554000qQt c1554000qQt = this.LIZ;
        int iHashCode = (c1554000qQt == null ? 0 : c1554000qQt.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdLynxPageModel(nativeSiteConfig=");
        sb.append(this.LIZ);
        sb.append(", nativeSiteAdInfo=");
        sb.append(this.LIZIZ);
        sb.append(", appData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1554480qRf(C1554000qQt c1554000qQt, String str, int i) {
        this((i & 1) != 0 ? null : c1554000qQt, (i & 2) != 0 ? null : str, (String) null);
    }

    public C1554480qRf(C1554000qQt c1554000qQt, String str, String str2) {
        this.LIZ = c1554000qQt;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = new LinkedHashMap();
    }
}
