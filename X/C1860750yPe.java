package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.experiment.IMPrintStackLogAB;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860750yPe {

    @SerializedName("is_sticky_top")
    public final boolean LIZ;

    @SerializedName("use_image")
    public final boolean LIZIZ;

    @SerializedName("bg_res_id")
    public final Integer LIZJ;

    @SerializedName("bg_color_id")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1860750yPe)) {
            return false;
        }
        C1860750yPe c1860750yPe = (C1860750yPe) obj;
        return this.LIZ == c1860750yPe.LIZ && this.LIZIZ == c1860750yPe.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1860750yPe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1860750yPe.LIZLLL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Integer num = this.LIZJ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickyTopState(isStickyTop=");
        sb.append(this.LIZ);
        sb.append(", useImage=");
        sb.append(this.LIZIZ);
        sb.append(", _bgResId=");
        sb.append(this.LIZJ);
        sb.append(", bgColorId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public C1860750yPe() {
        this(false, false, null, null);
    }

    public final Integer LIZIZ() {
        if (!((Boolean) IMPrintStackLogAB.LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("got sticky top resId ");
            sb.append(this.LIZJ);
            sb.append(", stacktrace: ");
            sb.append(Log.getStackTraceString(new RuntimeException()));
            IMLog.i("StickyTopState", StringBuilderCache.release(sb));
        }
        return this.LIZJ;
    }

    public C1860750yPe(boolean z, boolean z2, Integer num, Integer num2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = num;
        this.LIZLLL = num2;
        if (!((Boolean) IMPrintStackLogAB.LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("new sticky top resId ");
            sb.append(num);
            sb.append(", stacktrace: ");
            sb.append(Log.getStackTraceString(new RuntimeException()));
            IMLog.i("StickyTopState", StringBuilderCache.release(sb));
        }
    }
}
