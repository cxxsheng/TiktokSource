package X;

import android.content.Context;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WeR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832480WeR extends FrameLayout {
    public int a;
    public float b;
    public float c;
    public int d;
    public final boolean e;
    public InterfaceC832490WeS f;
    public boolean g;

    public final int getMaxBottom() {
        return this.a;
    }

    public final void setDragDetectThreshold(float f) {
        this.c = f;
    }

    public final void setTouchCallback(InterfaceC832490WeS callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C832480WeR(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 3.0f;
        this.e = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0081  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C832480WeR.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.d = i2;
    }
}
