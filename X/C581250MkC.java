package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MkC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581250MkC {
    public final C581460MkX LIZ;
    public final String LIZIZ;
    public final C581480MkZ LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C581250MkC)) {
            return false;
        }
        C581250MkC c581250MkC = (C581250MkC) obj;
        return Intrinsics.areEqual(this.LIZ, c581250MkC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c581250MkC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c581250MkC.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c581250MkC.LIZLLL) && Intrinsics.areEqual(this.LJ, c581250MkC.LJ) && Intrinsics.areEqual(this.LJFF, c581250MkC.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C581480MkZ c581480MkZ = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (c581480MkZ == null ? 0 : c581480MkZ.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartAssistantTipsData(tips=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", usage=");
        sb.append(this.LIZJ);
        sb.append(", targetSecUid=");
        sb.append(this.LIZLLL);
        sb.append(", conversationId=");
        sb.append(this.LJ);
        sb.append(", newAnswer=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C581250MkC(C581460MkX tips, String str, C581480MkZ c581480MkZ, String targetSecUid, String str2, String str3) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        Intrinsics.checkNotNullParameter(targetSecUid, "targetSecUid");
        this.LIZ = tips;
        this.LIZIZ = str;
        this.LIZJ = c581480MkZ;
        this.LIZLLL = targetSecUid;
        this.LJ = str2;
        this.LJFF = str3;
    }
}
