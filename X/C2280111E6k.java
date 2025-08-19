package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E6k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2280111E6k extends FrameLayout.LayoutParams {
    public InterfaceC2280151E6o LIZ;
    public Object LIZIZ;

    public C2280111E6k() {
        super(-2, -2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2280111E6k(ViewGroup.MarginLayoutParams source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2280111E6k(Context c, AttributeSet attributeSet) {
        super(c, attributeSet);
        Intrinsics.checkNotNullParameter(c, "c");
    }
}
