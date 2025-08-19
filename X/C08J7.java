package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08J7, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08J7 extends ViewOutlineProvider {
    public final /* synthetic */ float LIZ;

    public C08J7(float f) {
        this.LIZ = f;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (outline != null) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.LIZ);
        }
    }
}
