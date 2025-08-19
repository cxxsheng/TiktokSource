package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lqA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377470lqA {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1377470lqA)) {
            return false;
        }
        C1377470lqA c1377470lqA = (C1377470lqA) obj;
        return Intrinsics.areEqual(this.LIZ, c1377470lqA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1377470lqA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1377470lqA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1377470lqA.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkylightData(conversationId=");
        sb.append(this.LIZ);
        sb.append(", otherUid=");
        sb.append(this.LIZIZ);
        sb.append(", otherSecUid=");
        sb.append(this.LIZJ);
        sb.append(", enableWish=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1377470lqA(String str, String str2, String str3, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = bool;
    }
}
