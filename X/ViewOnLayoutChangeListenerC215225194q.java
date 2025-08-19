package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.194q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class ViewOnLayoutChangeListenerC215225194q implements View.OnLayoutChangeListener {
    public final View a;
    public final float b;

    public ViewOnLayoutChangeListenerC215225194q(View view, float f) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = f;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.a.setClipToOutline(true);
        this.a.setOutlineProvider(new C10835045m(this.b, i3 - i, i4 - i2));
    }
}
