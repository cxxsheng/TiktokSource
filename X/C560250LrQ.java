package X;

import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LrQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560250LrQ {
    public static final Drawable LIZ(int i, Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, i);
        return drawableMutate;
    }
}
