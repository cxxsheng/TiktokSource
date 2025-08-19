package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04um, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1291704um {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final View.OnClickListener LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1291704um)) {
            return false;
        }
        C1291704um c1291704um = (C1291704um) obj;
        return Intrinsics.areEqual(this.LIZ, c1291704um.LIZ) && this.LIZIZ == c1291704um.LIZIZ && this.LIZJ == c1291704um.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1291704um.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        View.OnClickListener onClickListener = this.LIZLLL;
        return iHashCode + (onClickListener == null ? 0 : onClickListener.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushCheckDialogItemData(title=");
        sb.append(this.LIZ);
        sb.append(", viewId=");
        sb.append(this.LIZIZ);
        sb.append(", itemValue=");
        sb.append(this.LIZJ);
        sb.append(", itemOnClickListener=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1291704um() {
        this(0, "", -1, null);
    }

    public C1291704um(int i, String title, int i2, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = onClickListener;
    }
}
