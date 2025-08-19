package X;

import android.graphics.Bitmap;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s5h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1617740s5h {
    public final Bitmap LIZ;
    public final Function2<? super View, ? super Bitmap, Unit> LIZIZ;

    public C1617740s5h(Bitmap bitmap, Function2<? super View, ? super Bitmap, Unit> loadAction) {
        Intrinsics.checkNotNullParameter(loadAction, "loadAction");
        this.LIZ = bitmap;
        this.LIZIZ = loadAction;
    }
}
