package X;

import com.bytedance.android.shopping.api.mall.model.SkinConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MoQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583870MoQ {
    public final SkinConfig LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C583870MoQ)) {
            return false;
        }
        C583870MoQ c583870MoQ = (C583870MoQ) obj;
        return Intrinsics.areEqual(this.LIZ, c583870MoQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c583870MoQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c583870MoQ.LIZJ) && this.LIZLLL == c583870MoQ.LIZLLL && Intrinsics.areEqual(this.LJ, c583870MoQ.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Boolean bool = this.LJ;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkinConfigModel(config=");
        sb.append(this.LIZ);
        sb.append(", configStr=");
        sb.append(this.LIZIZ);
        sb.append(", configHashVal=");
        sb.append(this.LIZJ);
        sb.append(", isCacheData=");
        sb.append(this.LIZLLL);
        sb.append(", isDarkMode=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C583870MoQ(SkinConfig config, String str, String str2, boolean z, Boolean bool) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z;
        this.LJ = bool;
    }
}
