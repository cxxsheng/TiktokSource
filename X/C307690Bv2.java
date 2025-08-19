package X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bv2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307690Bv2 implements InterfaceC307730Bv6 {
    public final Context LIZ;

    @Override // X.InterfaceC307730Bv6
    public final MetricAffectingSpan LIZ() {
        return new MetricAffectingSpan() { // from class: X.0Bv3
            @Override // android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint paint) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                paint.setTypeface(Typeface.createFromAsset(this.a.LIZ.getAssets(), "fonts/clarity_mono_bold.otf"));
                paint.setFakeBoldText(false);
                paint.setTextSize(C1621630sBy.LJJIJIIJIL(14.0f));
            }

            @Override // android.text.style.MetricAffectingSpan
            public final void updateMeasureState(TextPaint paint) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                paint.setTypeface(Typeface.createFromAsset(this.a.LIZ.getAssets(), "fonts/clarity_mono_bold.otf"));
                paint.setFakeBoldText(false);
                paint.setTextSize(C1621630sBy.LJJIJIIJIL(14.0f));
            }
        };
    }

    public C307690Bv2(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }
}
