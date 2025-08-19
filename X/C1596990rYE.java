package X;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.bytedance.android.live.core.setting.SettingKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rYE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1596990rYE extends C1602220rgf {

    /* renamed from: m, reason: collision with root package name */
    public final Boolean f3481m;
    public C961640b1T n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1596990rYE(Drawable drawable) {
        super(drawable);
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.f3481m = new SettingKey<Boolean>() { // from class: X.082c
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    @Override // X.C1602220rgf, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        int size = super.getSize(paint, charSequence, i, i2, fontMetricsInt);
        if (fontMetricsInt != null && this.f3481m.booleanValue()) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            Intrinsics.checkNotNullExpressionValue(fontMetricsInt2, "getFontMetricsInt(...)");
            int iLJIIIZ = LJIIIZ(fontMetricsInt2);
            fontMetricsInt.top = iLJIIIZ;
            fontMetricsInt.ascent = iLJIIIZ;
            int i3 = this.b;
            fontMetricsInt.bottom = i3 + iLJIIIZ;
            fontMetricsInt.descent = i3 + iLJIIIZ;
        }
        return size;
    }
}
