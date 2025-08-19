package X;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.045d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10826045d extends ViewOutlineProvider {
    public float LIZ;
    public int LIZIZ;
    public int LIZJ;

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(new Rect(0, 0, this.LIZIZ, this.LIZJ), this.LIZ);
    }
}
