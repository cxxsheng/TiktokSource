package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rzT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1613880rzT extends FrameLayout.LayoutParams {
    public InterfaceC1613920rzX LIZ;
    public Object LIZIZ;

    public C1613880rzT() {
        super(-2, -2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1613880rzT(ViewGroup.MarginLayoutParams source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1613880rzT(Context c, AttributeSet attributeSet) {
        super(c, attributeSet);
        Intrinsics.checkNotNullParameter(c, "c");
    }
}
