package X;

import android.graphics.Typeface;
import android.text.TextPaint;
import com.ss.android.ugc.aweme.hotspot.ui.BrandView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wkq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836450Wkq {
    public final C01J7 LIZ;
    public float LIZIZ;
    public final /* synthetic */ BrandView LIZJ;

    public final TextPaint LIZ() {
        TextPaint textPaint = this.LIZJ.c;
        this.LIZ.getClass();
        textPaint.setTextSize(0.0f);
        Typeface typeface = textPaint.getTypeface();
        this.LIZ.getClass();
        if (!Intrinsics.areEqual(typeface, (Object) null)) {
            this.LIZ.getClass();
            textPaint.setTypeface(null);
        }
        return textPaint;
    }

    public final float LIZIZ() {
        this.LIZ.getClass();
        if (this.LIZIZ < 0.0f) {
            TextPaint textPaintLIZ = LIZ();
            this.LIZ.getClass();
            this.LIZIZ = textPaintLIZ.measureText(null);
        }
        float f = this.LIZIZ + 0.0f;
        this.LIZ.getClass();
        return f + 0.0f;
    }

    public C836450Wkq(BrandView brandView, C01J7 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.LIZJ = brandView;
        this.LIZ = item;
        this.LIZIZ = -1.0f;
    }
}
