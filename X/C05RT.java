package X;

import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function1;

/* renamed from: X.05RT, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05RT extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b = 1;
    public final boolean c;
    public final Paint d;
    public final float e;
    public final float f;
    public Function1<? super Integer, Boolean> g;

    public C05RT(int i, float f, int i2) {
        this.a = i2;
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setColor(i);
        paint.setStyle(Paint.Style.FILL);
        this.e = f;
        this.f = 0.0f;
        this.c = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDrawOver(android.graphics.Canvas r18, androidx.recyclerview.widget.RecyclerView r19, androidx.recyclerview.widget.RecyclerView.State r20) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C05RT.onDrawOver(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }
}
