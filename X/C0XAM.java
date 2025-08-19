package X;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* renamed from: X.0XAM, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0XAM extends CharacterStyle implements UpdateAppearance {
    public final float a;
    public final float b = 0.0f;
    public final float c = 0.0f;
    public final int d = 0;

    public C0XAM(float f) {
        this.a = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.a, this.b, this.c, this.d);
    }
}
