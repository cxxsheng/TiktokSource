package X;

import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wjb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835680Wjb implements InterfaceC835660WjZ {
    public final GradientDrawable LIZ;

    @Override // X.InterfaceC835660WjZ
    public final void setCornerRadius(float f) {
        this.LIZ.setCornerRadius(f);
    }

    @Override // X.InterfaceC835660WjZ
    public final void setSolidColor(int i) {
        this.LIZ.setColor(i);
    }

    public C835680Wjb(GradientDrawable target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = target;
    }

    @Override // X.InterfaceC835660WjZ
    public final void setColors(int[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.setColors(value);
    }

    @Override // X.InterfaceC835660WjZ
    public final void setOrientation(GradientDrawable.Orientation value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.setOrientation(value);
    }
}
