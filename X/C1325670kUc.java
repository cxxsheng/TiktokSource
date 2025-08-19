package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0kUc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325670kUc extends ViewOutlineProvider {
    public float LIZ;
    public final C1325690kUe LIZIZ = new C1325690kUe();

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outline, "outline");
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), RangesKt___RangesKt.coerceAtLeast(this.LIZIZ.getInterpolation(this.LIZ), 1.0f));
    }
}
