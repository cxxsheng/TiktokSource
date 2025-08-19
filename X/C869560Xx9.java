package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.0Xx9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C869560Xx9 extends ViewOutlineProvider {
    public final int LIZ;

    public C869560Xx9(int i) {
        this.LIZ = i;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        if (view == null || outline == null) {
            return;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        int i = this.LIZ;
        outline.setRoundRect(0, 0, width, height + i, i);
    }
}
