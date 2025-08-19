package X;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.045t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10842045t extends ViewOutlineProvider {
    public float LIZ;
    public int LIZIZ;
    public int LIZJ;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outline, "outline");
        outline.setRoundRect(new Rect(0, 0, this.LIZIZ, (int) (this.LIZJ + this.LIZ)), this.LIZ);
    }
}
