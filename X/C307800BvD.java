package X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BvD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307800BvD implements InterfaceC307740Bv7 {
    public final Context LIZ;

    @Override // X.InterfaceC307740Bv7
    public final MetricAffectingSpan LIZ() {
        return new MetricAffectingSpan() { // from class: X.0BvE
            @Override // android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint paint) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                paint.setTypeface(Typeface.createFromAsset(this.a.LIZ.getAssets(), "fonts/clarity_mono_bold.otf"));
                paint.setFakeBoldText(false);
                paint.setTextSize(C1621630sBy.LIZJ(14.0f));
            }

            @Override // android.text.style.MetricAffectingSpan
            public final void updateMeasureState(TextPaint paint) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                paint.setTypeface(Typeface.createFromAsset(this.a.LIZ.getAssets(), "fonts/clarity_mono_bold.otf"));
                paint.setFakeBoldText(false);
                paint.setTextSize(C1621630sBy.LIZJ(14.0f));
            }
        };
    }

    public C307800BvD(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }
}
