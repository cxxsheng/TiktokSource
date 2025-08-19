package androidx.compose.ui.text.platform.style;

import X.C0F4T;
import X.C385960Exz;
import X.C387000Ezf;
import X.C388910F6o;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class ShaderBrushSpan extends CharacterStyle implements UpdateAppearance {
    public final C0F4T a;
    public final float b;
    public final ParcelableSnapshotMutableState c;
    public final DerivedSnapshotState d;

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        float f = this.b;
        if (!Float.isNaN(f)) {
            textPaint.setAlpha(MathKt__MathJVMKt.roundToInt(RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f) * 255));
        }
        textPaint.setShader((Shader) this.d.getValue());
    }

    public ShaderBrushSpan(C0F4T c0f4t, float f) {
        this.a = c0f4t;
        this.b = f;
        C387000Ezf c387000Ezf = new C387000Ezf(C387000Ezf.LIZJ);
        C388910F6o.LJIILIIL();
        this.c = C388910F6o.LJ(c387000Ezf, C385960Exz.LIZ);
        this.d = C388910F6o.LIZJ(new ALambdaS839S0100000_8(this, 61));
    }
}
