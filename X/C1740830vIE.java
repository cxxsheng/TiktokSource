package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vIE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740830vIE {
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final Function1<Boolean, Unit> LJ;
    public long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1740830vIE)) {
            return false;
        }
        C1740830vIE c1740830vIE = (C1740830vIE) obj;
        return Intrinsics.areEqual(this.LIZ, c1740830vIE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1740830vIE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1740830vIE.LIZJ) && this.LIZLLL == c1740830vIE.LIZLLL && Intrinsics.areEqual(this.LJ, c1740830vIE.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Function1<Boolean, Unit> function1 = this.LJ;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LandingTabInfo(emojiType=");
        sb.append(this.LIZ);
        sb.append(", emojiTypeKey=");
        sb.append(this.LIZIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZJ);
        sb.append(", isEnsure=");
        sb.append(this.LIZLLL);
        sb.append(", afterAction=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage<?> r4) {
        /*
            r3 = this;
            java.lang.String r0 = "emoticonPage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Integer r0 = r3.LIZ
            r2 = 1
            if (r0 == 0) goto L14
            int r1 = r4.LIZIZ()
            int r0 = r0.intValue()
            if (r0 == r1) goto L2a
        L14:
            java.lang.String r0 = r3.LIZIZ
            if (r0 == 0) goto L2b
            int r0 = r0.length()
            if (r0 == 0) goto L2b
            java.lang.String r1 = r3.LIZIZ
            java.lang.String r0 = r4.LIZJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L2b
        L2a:
            return r2
        L2b:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1740830vIE.LIZ(com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage):boolean");
    }

    public C1740830vIE(boolean z, String str, Function1 function1, String str2, Integer num) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z;
        this.LJ = function1;
    }

    public /* synthetic */ C1740830vIE(Integer num, String str, String str2, Function1 function1, int i) {
        this(false, str, (i & 16) == 0 ? function1 : null, (i & 4) != 0 ? null : str2, num);
    }
}
