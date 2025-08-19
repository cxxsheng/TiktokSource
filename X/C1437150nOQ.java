package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0nOQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1437150nOQ {
    public final View LIZ;
    public final View LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public C1434120nJX LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1437150nOQ(View view, View view2, int i) {
        int i2;
        view = (i & 1) != 0 ? null : view;
        view2 = (i & 2) != 0 ? null : view2;
        if ((i & 4) != 0) {
            i2 = R.layout.__res_0x7f0d3b19;
        } else {
            i2 = 0;
        }
        this(view, view2, i2, (i & 8) != 0 ? R.layout.__res_0x7f0d3b17 : 0);
    }

    public C1437150nOQ(View view, View view2, int i, int i2) {
        this.LIZ = view;
        this.LIZIZ = view2;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
