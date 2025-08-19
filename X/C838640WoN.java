package X;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WoN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838640WoN implements InterfaceC838660WoP {
    @Override // X.InterfaceC838660WoP
    public final Matrix LIZ(Rect fromRect, RectF previewBaseRect) {
        Intrinsics.checkNotNullParameter(previewBaseRect, "previewBaseRect");
        Intrinsics.checkNotNullParameter(fromRect, "fromRect");
        Matrix matrix = new Matrix();
        float fMin = 1.0f / Math.min(previewBaseRect.width() / fromRect.width(), previewBaseRect.height() / fromRect.height());
        matrix.setScale(fMin, fMin, previewBaseRect.centerX(), previewBaseRect.centerY());
        matrix.postTranslate(fromRect.centerX() - previewBaseRect.centerX(), fromRect.centerY() - previewBaseRect.centerY());
        return matrix;
    }
}
