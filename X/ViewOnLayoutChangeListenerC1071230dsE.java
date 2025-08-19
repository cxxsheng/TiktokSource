package X;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dsE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class ViewOnLayoutChangeListenerC1071230dsE implements View.OnLayoutChangeListener {
    public final Function1<View, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public ViewOnLayoutChangeListenerC1071230dsE(Function1<? super View, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.a = block;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.a.invoke(view);
    }
}
