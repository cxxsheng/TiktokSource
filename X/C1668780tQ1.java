package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tQ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1668780tQ1 extends AbstractC1330410kcG {
    public View i;
    public final View j;
    public final View k;

    @Override // X.AbstractC1330410kcG
    public final AbstractC550510Lbi LJIJJLI(View view) {
        return new ViewOnClickListenerC1674600tZP(view, this.i, this.j, this.k);
    }

    public C1668780tQ1(View view, View introView, View lynxTopLabelFrame) {
        Intrinsics.checkNotNullParameter(introView, "introView");
        Intrinsics.checkNotNullParameter(lynxTopLabelFrame, "lynxTopLabelFrame");
        this.i = view;
        this.j = introView;
        this.k = lynxTopLabelFrame;
    }
}
