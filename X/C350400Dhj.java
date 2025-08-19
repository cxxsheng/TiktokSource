package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dhj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350400Dhj implements InterfaceC337280D3z {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C350400Dhj)) {
            return false;
        }
        C350400Dhj c350400Dhj = (C350400Dhj) obj;
        return Intrinsics.areEqual(this.LIZ, c350400Dhj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c350400Dhj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c350400Dhj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c350400Dhj.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UltimateBuyCacheKey(promotionId=");
        sb.append(this.LIZ);
        sb.append(", productId=");
        sb.append(this.LIZIZ);
        sb.append(", sceneType=");
        sb.append(this.LIZJ);
        sb.append(", firstSpecId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C350400Dhj(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
