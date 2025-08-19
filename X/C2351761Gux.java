package X;

import android.util.Printer;
import android.view.View;
import androidx.gridlayout.widget.GridLayout;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Gux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2351761Gux {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;

    public C2351761Gux() {
        LIZJ();
    }

    public void LIZJ() {
        this.LIZ = Integer.MIN_VALUE;
        this.LIZIZ = Integer.MIN_VALUE;
        this.LIZJ = 2;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bounds{before=");
        sb.append(this.LIZ);
        sb.append(", after=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public int LIZLLL(boolean z) {
        if (!z) {
            int i = this.LIZJ;
            Printer printer = GridLayout.i;
            if ((i & 2) != 0) {
                return 100000;
            }
        }
        return this.LIZ + this.LIZIZ;
    }

    public void LIZIZ(int i, int i2) {
        this.LIZ = Math.max(this.LIZ, i);
        this.LIZIZ = Math.max(this.LIZIZ, i2);
    }

    public int LIZ(GridLayout gridLayout, View view, AbstractC2351801Gv1 abstractC2351801Gv1, int i, boolean z) {
        return this.LIZ - abstractC2351801Gv1.LIZ(i, C1EVD.LIZ(gridLayout), view);
    }
}
