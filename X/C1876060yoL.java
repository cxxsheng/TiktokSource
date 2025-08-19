package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yoL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876060yoL {
    public final Effect LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1876060yoL)) {
            return false;
        }
        C1876060yoL c1876060yoL = (C1876060yoL) obj;
        return Intrinsics.areEqual(this.LIZ, c1876060yoL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1876060yoL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1876060yoL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1876060yoL.LIZLLL) && Intrinsics.areEqual(this.LJ, c1876060yoL.LJ) && Intrinsics.areEqual(this.LJFF, c1876060yoL.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PropMobData(effect=");
        sb.append(this.LIZ);
        sb.append(", clickContent=");
        sb.append(this.LIZIZ);
        sb.append(", pictureSource=");
        sb.append(this.LIZJ);
        sb.append(", videoSource=");
        sb.append(this.LIZLLL);
        sb.append(", picCnt=");
        sb.append(this.LJ);
        sb.append(", videoCnt=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1876060yoL(Effect effect, String str, String str2) {
        this(effect, str, str2, "", "");
    }

    public C1876060yoL(Effect effect, String clickContent, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(clickContent, "clickContent");
        this.LIZ = effect;
        this.LIZIZ = clickContent;
        this.LIZJ = "upload";
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
    }
}
