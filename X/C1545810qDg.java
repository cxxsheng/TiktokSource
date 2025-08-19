package X;

import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qDg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545810qDg {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final DialogInterface.OnClickListener LJ;
    public final String LJFF;
    public final DialogInterface.OnClickListener LJI;
    public final DialogInterface.OnCancelListener LJII;
    public final boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1545810qDg)) {
            return false;
        }
        C1545810qDg c1545810qDg = (C1545810qDg) obj;
        return Intrinsics.areEqual(this.LIZ, c1545810qDg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1545810qDg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1545810qDg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1545810qDg.LIZLLL) && Intrinsics.areEqual(this.LJ, c1545810qDg.LJ) && Intrinsics.areEqual(this.LJFF, c1545810qDg.LJFF) && Intrinsics.areEqual(this.LJI, c1545810qDg.LJI) && Intrinsics.areEqual(this.LJII, c1545810qDg.LJII) && this.LJIIIIZZ == c1545810qDg.LJIIIIZZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        DialogInterface.OnClickListener onClickListener = this.LJ;
        int iHashCode5 = (iHashCode4 + (onClickListener == null ? 0 : onClickListener.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        DialogInterface.OnClickListener onClickListener2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (onClickListener2 == null ? 0 : onClickListener2.hashCode())) * 31;
        DialogInterface.OnCancelListener onCancelListener = this.LJII;
        int iHashCode8 = (iHashCode7 + (onCancelListener != null ? onCancelListener.hashCode() : 0)) * 31;
        boolean z = this.LJIIIIZZ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode8 + i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogBuilder(context=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", message=");
        sb.append(this.LIZJ);
        sb.append(", positiveBtnText=");
        sb.append(this.LIZLLL);
        sb.append(", positiveClickListener=");
        sb.append(this.LJ);
        sb.append(", negativeBtnText=");
        sb.append(this.LJFF);
        sb.append(", negativeClickListener=");
        sb.append(this.LJI);
        sb.append(", cancelListener=");
        sb.append(this.LJII);
        sb.append(", cancelOnTouchOutside=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1545810qDg(Context context, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, String str4, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = onClickListener;
        this.LJFF = str4;
        this.LJI = onClickListener2;
        this.LJII = onCancelListener;
        this.LJIIIIZZ = z;
    }
}
