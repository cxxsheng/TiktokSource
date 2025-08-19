package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C759050TjI {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final List<TextExtraStruct> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C759050TjI)) {
            return false;
        }
        C759050TjI c759050TjI = (C759050TjI) obj;
        return Intrinsics.areEqual(this.LIZ, c759050TjI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c759050TjI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c759050TjI.LIZJ) && this.LIZLLL == c759050TjI.LIZLLL && Intrinsics.areEqual(this.LJ, c759050TjI.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleContent(title=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", fixChain=");
        sb.append(this.LIZJ);
        sb.append(", disableDeleteChain=");
        sb.append(this.LIZLLL);
        sb.append(", textExtras=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C759050TjI(String str, String str2, String str3, List textExtras, boolean z) {
        Intrinsics.checkNotNullParameter(textExtras, "textExtras");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = z;
        this.LJ = textExtras;
    }
}
