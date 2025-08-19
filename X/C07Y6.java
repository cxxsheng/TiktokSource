package X;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Y6, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07Y6 extends ViewOutlineProvider {
    public final float LIZ = C1621630sBy.LIZJ(8.0f);

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outline, "outline");
        outline.setRoundRect(new Rect(0, 0, view.getWidth(), view.getHeight()), this.LIZ);
    }
}
