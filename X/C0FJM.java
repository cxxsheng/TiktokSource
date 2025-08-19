package X;

import android.graphics.Paint;
import android.graphics.PathEffect;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FJM, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FJM extends CharacterStyle implements UpdateAppearance {
    public final AbstractC390430FCk a;

    public C0FJM(AbstractC390430FCk abstractC390430FCk) {
        this.a = abstractC390430FCk;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        boolean z;
        Paint.Join join;
        Paint.Cap cap;
        PathEffect pathEffect;
        if (textPaint != null) {
            AbstractC390430FCk abstractC390430FCk = this.a;
            if (Intrinsics.areEqual(abstractC390430FCk, C390410FCi.LIZ)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(abstractC390430FCk instanceof C390400FCh)) {
                return;
            }
            textPaint.setStyle(Paint.Style.STROKE);
            textPaint.setStrokeWidth(((C390400FCh) this.a).LIZ);
            textPaint.setStrokeMiter(((C390400FCh) this.a).LIZIZ);
            int i = ((C390400FCh) this.a).LIZLLL;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                join = Paint.Join.MITER;
            } else if (i == 1) {
                join = Paint.Join.ROUND;
            } else if (i == 2) {
                join = Paint.Join.BEVEL;
            } else {
                join = Paint.Join.MITER;
            }
            textPaint.setStrokeJoin(join);
            int i2 = ((C390400FCh) this.a).LIZJ;
            if (i2 == 0) {
                cap = Paint.Cap.BUTT;
            } else if (i2 == 1) {
                cap = Paint.Cap.ROUND;
            } else if (i2 == 2) {
                cap = Paint.Cap.SQUARE;
            } else {
                cap = Paint.Cap.BUTT;
            }
            textPaint.setStrokeCap(cap);
            InterfaceC369410ETo interfaceC369410ETo = ((C390400FCh) this.a).LJ;
            if (interfaceC369410ETo != null) {
                Intrinsics.checkNotNull(interfaceC369410ETo, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect");
                pathEffect = ((C369400ETn) interfaceC369410ETo).LIZIZ;
            } else {
                pathEffect = null;
            }
            textPaint.setPathEffect(pathEffect);
        }
    }
}
