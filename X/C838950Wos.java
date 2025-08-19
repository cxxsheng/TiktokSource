package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.0Wos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C838950Wos extends ViewOutlineProvider {
    public float LIZ;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), Math.min((Math.min(r4, r5) / 2) + 1, this.LIZ));
    }
}
