package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.0YDZ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YDZ extends ViewOutlineProvider {
    public final int LIZ;

    public C0YDZ(int i) {
        this.LIZ = i;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        if (view == null || outline == null) {
            return;
        }
        outline.setRoundRect(0, -this.LIZ, view.getWidth(), view.getHeight(), this.LIZ);
    }
}
