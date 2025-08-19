package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E0x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2278681E0x implements C1E26 {
    public final View LIZ;

    @Override // X.C1E26
    public final int getVisibility() {
        return this.LIZ.getVisibility();
    }

    @Override // X.C1E26
    public final void setAlpha(float f) {
        this.LIZ.setAlpha(f);
    }

    @Override // X.C1E26
    public final void setScaleX(float f) {
        this.LIZ.setScaleX(f);
    }

    @Override // X.C1E26
    public final void setScaleY(float f) {
        this.LIZ.setScaleY(f);
    }

    @Override // X.C1E26
    public final void setVisibility(int i) {
        this.LIZ.setVisibility(i);
    }

    public C2278681E0x(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
    }
}
