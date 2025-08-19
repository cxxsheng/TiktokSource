package X;

import Y.AUListenerS226S0100000_43;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17so, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21211117so extends ValueAnimator {
    public final View a;
    public final C1478970oTs b;
    public C1478970oTs c;

    public C21211117so(View view, C1478970oTs startPos, long j) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(startPos, "startPos");
        this.a = view;
        this.b = startPos;
        setFloatValues(0.0f, 1.0f);
        setInterpolator(new AccelerateDecelerateInterpolator());
        setDuration(j);
        addUpdateListener(new AUListenerS226S0100000_43(this, 4));
        this.c = new C1478970oTs(0.0f, 0.0f);
    }
}
