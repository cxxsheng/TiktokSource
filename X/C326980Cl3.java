package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cl3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326980Cl3 {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final boolean LIZLLL;

    public C326980Cl3() {
        this(null, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C326980Cl3)) {
            return false;
        }
        C326980Cl3 c326980Cl3 = (C326980Cl3) obj;
        return Intrinsics.areEqual(this.LIZ, c326980Cl3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c326980Cl3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c326980Cl3.LIZJ) && this.LIZLLL == c326980Cl3.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuestionnaireEntranceVO(lynxUrl=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", width=");
        sb.append(this.LIZJ);
        sb.append(", show=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C326980Cl3(String str, Integer num, Integer num2, int i) {
        boolean z;
        str = (i & 1) != 0 ? null : str;
        num = (i & 2) != 0 ? null : num;
        num2 = (i & 4) != 0 ? null : num2;
        if ((i & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = z;
    }
}
