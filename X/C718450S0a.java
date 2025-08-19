package X;

import android.content.DialogInterface;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S0a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718450S0a {
    public String LIZ;
    public String LIZIZ;
    public View.OnClickListener LIZJ;
    public DialogInterface.OnDismissListener LIZLLL;
    public final List<C718470S0c> LJ;
    public int LJFF;

    public C718450S0a() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C718450S0a)) {
            return false;
        }
        C718450S0a c718450S0a = (C718450S0a) obj;
        return Intrinsics.areEqual(this.LIZ, c718450S0a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c718450S0a.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c718450S0a.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c718450S0a.LIZLLL) && Intrinsics.areEqual(this.LJ, c718450S0a.LJ) && this.LJFF == c718450S0a.LJFF;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        View.OnClickListener onClickListener = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (onClickListener == null ? 0 : onClickListener.hashCode())) * 31;
        DialogInterface.OnDismissListener onDismissListener = this.LIZLLL;
        return ((((iHashCode3 + (onDismissListener != null ? onDismissListener.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreativeStyleActionSheetConfig(title=");
        sb.append(this.LIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZIZ);
        sb.append(", cancelBtnClick=");
        sb.append(this.LIZJ);
        sb.append(", dismissListener=");
        sb.append(this.LIZLLL);
        sb.append(", sheetItemConfigList=");
        sb.append(this.LJ);
        sb.append(", showScene=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C718450S0a(Object obj) {
        ArrayList arrayList = new ArrayList();
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = arrayList;
        this.LJFF = -1;
    }
}
