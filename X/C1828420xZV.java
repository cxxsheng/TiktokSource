package X;

import android.content.Context;
import androidx.recyclerview.widget.LinearSmoothScroller;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xZV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1828420xZV extends LinearSmoothScroller {
    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int calculateDtToFit(int i, int i2, int i3, int i4, int i5) {
        return i3 - i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1828420xZV(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
