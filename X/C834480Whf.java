package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.0Whf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834480Whf extends ViewOutlineProvider {
    public final int LIZ;

    public C834480Whf(int i) {
        this.LIZ = i;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.LIZ);
    }
}
