package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FUP, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0FUP {
    public final C0FUQ LIZ;
    public final C0FUV LIZIZ;

    public abstract int LIZ();

    public abstract void LIZIZ(View view);

    public C0FUP(C0FUQ panelContext, C0FUV panelParams) {
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        this.LIZ = panelContext;
        this.LIZIZ = panelParams;
    }
}
