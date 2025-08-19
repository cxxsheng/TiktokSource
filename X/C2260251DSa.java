package X;

import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DSa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2260251DSa {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final DialogInterface.OnClickListener LJ;
    public final String LJFF;
    public final DialogInterface.OnClickListener LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final AbstractC1777840wFv LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2260251DSa)) {
            return false;
        }
        C2260251DSa c2260251DSa = (C2260251DSa) obj;
        return Intrinsics.areEqual(this.LIZ, c2260251DSa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2260251DSa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2260251DSa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2260251DSa.LIZLLL) && Intrinsics.areEqual(this.LJ, c2260251DSa.LJ) && Intrinsics.areEqual(this.LJFF, c2260251DSa.LJFF) && Intrinsics.areEqual(this.LJI, c2260251DSa.LJI) && this.LJII == c2260251DSa.LJII && this.LJIIIIZZ == c2260251DSa.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c2260251DSa.LJIIIZ);
    }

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
        return ((((((iHashCode6 + (onClickListener2 != null ? onClickListener2.hashCode() : 0)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentDialogConfig(context=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", message=");
        sb.append(this.LIZJ);
        sb.append(", negativeButtonText=");
        sb.append(this.LIZLLL);
        sb.append(", negativeButtonClickListener=");
        sb.append(this.LJ);
        sb.append(", positiveButtonText=");
        sb.append(this.LJFF);
        sb.append(", positiveButtonClickListener=");
        sb.append(this.LJI);
        sb.append(", cancelable=");
        sb.append(this.LJII);
        sb.append(", canceledOnTouchOutside=");
        sb.append(this.LJIIIIZZ);
        sb.append(", dialogScene=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2260251DSa(Context context, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener, C1777830wFu dialogScene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogScene, "dialogScene");
        this.LIZ = context;
        this.LIZIZ = null;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = null;
        this.LJFF = str3;
        this.LJI = onClickListener;
        this.LJII = false;
        this.LJIIIIZZ = false;
        this.LJIIIZ = dialogScene;
    }
}
