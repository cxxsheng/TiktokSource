package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.08JW, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08JW extends ViewOutlineProvider {
    public final int LIZ;

    public C08JW(int i) {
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
