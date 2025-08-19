package X;

import android.view.View;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashMask;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18V8, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18V8 implements C18UI {
    public final String LIZ;
    public final AwemeSplashMask LIZIZ;
    public final View LIZJ;
    public final List<? extends View> LIZLLL;
    public final Integer LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18V8)) {
            return false;
        }
        C18V8 c18v8 = (C18V8) obj;
        return Intrinsics.areEqual(this.LIZ, c18v8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18v8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18v8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c18v8.LIZLLL) && Intrinsics.areEqual(this.LJ, c18v8.LJ) && Intrinsics.areEqual(this.LJFF, c18v8.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        AwemeSplashMask awemeSplashMask = this.LIZIZ;
        int iHashCode2 = (iHashCode + (awemeSplashMask == null ? 0 : awemeSplashMask.hashCode())) * 31;
        View view = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (view == null ? 0 : view.hashCode())) * 31;
        List<? extends View> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LJFF;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransitBundle(transitType=");
        sb.append(this.LIZ);
        sb.append(", awemeSplashMask=");
        sb.append(this.LIZIZ);
        sb.append(", quickRoot=");
        sb.append(this.LIZJ);
        sb.append(", frontViewList=");
        sb.append(this.LIZLLL);
        sb.append(", errorType=");
        sb.append(this.LJ);
        sb.append(", fastTransitType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C18V8(String transitType, AwemeSplashMask awemeSplashMask, View view, List<? extends View> list, Integer num, String str) {
        Intrinsics.checkNotNullParameter(transitType, "transitType");
        this.LIZ = transitType;
        this.LIZIZ = awemeSplashMask;
        this.LIZJ = view;
        this.LIZLLL = list;
        this.LJ = num;
        this.LJFF = str;
    }
}
