package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewIconStyle;
import com.ss.android.ugc.aweme.api.popview.NativeDynamicPopViewStyle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CkS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243331CkS {
    public final NativeDynamicPopViewStyle LIZ;
    public final DynamicPopViewIconStyle LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final List<C12IG> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2243331CkS)) {
            return false;
        }
        C2243331CkS c2243331CkS = (C2243331CkS) obj;
        return this.LIZ == c2243331CkS.LIZ && this.LIZIZ == c2243331CkS.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2243331CkS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2243331CkS.LIZLLL) && Intrinsics.areEqual(this.LJ, c2243331CkS.LJ) && Intrinsics.areEqual(this.LJFF, c2243331CkS.LJFF) && Intrinsics.areEqual(this.LJI, c2243331CkS.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return ((((((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomDynamicPopViewConfig(dialogStyle=");
        sb.append(this.LIZ);
        sb.append(", dialogIconStyle=");
        sb.append(this.LIZIZ);
        sb.append(", dialogIconUrl=");
        sb.append(this.LIZJ);
        sb.append(", dialogDrawableResId=");
        sb.append(this.LIZLLL);
        sb.append(", dialogTitle=");
        sb.append(this.LJ);
        sb.append(", dialogContent=");
        sb.append(this.LJFF);
        sb.append(", dialogButtons=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2243331CkS(NativeDynamicPopViewStyle dialogStyle, DynamicPopViewIconStyle dialogIconStyle, Integer num, String dialogTitle, String dialogContent, List dialogButtons) {
        Intrinsics.checkNotNullParameter(dialogStyle, "dialogStyle");
        Intrinsics.checkNotNullParameter(dialogIconStyle, "dialogIconStyle");
        Intrinsics.checkNotNullParameter(dialogTitle, "dialogTitle");
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        Intrinsics.checkNotNullParameter(dialogButtons, "dialogButtons");
        this.LIZ = dialogStyle;
        this.LIZIZ = dialogIconStyle;
        this.LIZJ = null;
        this.LIZLLL = num;
        this.LJ = dialogTitle;
        this.LJFF = dialogContent;
        this.LJI = dialogButtons;
    }
}
