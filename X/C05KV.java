package X;

import Y.ACListenerS16S0200000_2;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05KV, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05KV {
    public final String LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final View.OnClickListener LIZLLL;
    public String LJ;
    public String LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C05KV() {
        this((String) null, false, (ACListenerS16S0200000_2) (0 == true ? 1 : 0), 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C05KV)) {
            return false;
        }
        C05KV c05kv = (C05KV) obj;
        return Intrinsics.areEqual(this.LIZ, c05kv.LIZ) && this.LIZIZ == c05kv.LIZIZ && this.LIZJ == c05kv.LIZJ && Intrinsics.areEqual(this.LIZLLL, c05kv.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        View.OnClickListener onClickListener = this.LIZLLL;
        return iHashCode + (onClickListener == null ? 0 : onClickListener.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushSwitchDialogItemData(title=");
        sb.append(this.LIZ);
        sb.append(", viewId=");
        sb.append(this.LIZIZ);
        sb.append(", isSwitchOn=");
        sb.append(this.LIZJ);
        sb.append(", itemOnClickListener=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C05KV(String str, boolean z, ACListenerS16S0200000_2 aCListenerS16S0200000_2, int i) {
        this(0, (i & 8) != 0 ? null : aCListenerS16S0200000_2, (i & 1) != 0 ? "" : str, (i & 4) != 0 ? true : z);
    }

    public C05KV(int i, View.OnClickListener onClickListener, String title, boolean z) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = onClickListener;
    }
}
