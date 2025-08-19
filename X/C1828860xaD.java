package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.0xaD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1828860xaD extends ViewOutlineProvider {
    public final int LIZ;

    public C1828860xaD(int i) {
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
