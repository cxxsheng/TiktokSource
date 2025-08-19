package X;

import android.graphics.Canvas;
import android.text.StaticLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WiV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835000WiV {
    public static final void LIZ(StaticLayout staticLayout, Canvas canvas, float f, float f2) {
        Intrinsics.checkNotNullParameter(staticLayout, "<this>");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int iSave = canvas.save();
        canvas.translate(f, f2);
        try {
            staticLayout.draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }
}
