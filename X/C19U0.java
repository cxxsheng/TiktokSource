package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.style.ReplacementSpan;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.19U0, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19U0 extends ReplacementSpan {
    public final TextExtraStruct a;
    public final int b;
    public final int c;
    public final float d;
    public final Context e;
    public float f;
    public float g;
    public float h;
    public int i;
    public String j;
    public float k;
    public double l;

    /* renamed from: m, reason: collision with root package name */
    public double f4508m;
    public double n;
    public float o;
    public Path p;
    public Bitmap q;

    public C19U0(Context context, float f, int i, TextExtraStruct struct) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.a = struct;
        this.b = i;
        this.c = -1;
        this.d = f;
        this.e = context;
        this.f = -1.0f;
        this.j = "";
        this.l = 6.0d;
        this.f4508m = 14.0d;
        this.n = 4.0d;
        this.o = 10.0f;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (i + 1 >= i2) {
            return 0;
        }
        float f = this.f;
        if (f != -1.0f) {
            paint.setTextSize(f);
        }
        String strSubstring = String.valueOf(charSequence).substring(i, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        float fDip2Px = this.d;
        int iMeasureText = (int) (paint.measureText(strSubstring) + this.g);
        if (fDip2Px != 0.0f && iMeasureText > fDip2Px) {
            if (fDip2Px > UIUtils.dip2Px(this.e, 5.0f)) {
                fDip2Px -= UIUtils.dip2Px(this.e, 5.0f);
            }
            while (true) {
                strSubstring = StringsKt__StringsKt.removeRange((CharSequence) strSubstring, strSubstring.length() - 1, strSubstring.length()).toString();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSubstring);
                sb.append("…");
                if (((int) (paint.measureText(StringBuilderCache.release(sb)) + r2)) <= fDip2Px && !Character.isHighSurrogate(strSubstring.charAt(strSubstring.length() - 1))) {
                    break;
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strSubstring);
            sb2.append("…");
            strSubstring = StringBuilderCache.release(sb2);
        }
        this.j = strSubstring;
        int iMeasureText2 = (int) (paint.measureText(strSubstring) + this.g);
        this.i = iMeasureText2;
        return iMeasureText2;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x01be  */
    @Override // android.text.style.ReplacementSpan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r15, java.lang.CharSequence r16, int r17, int r18, float r19, int r20, int r21, int r22, android.graphics.Paint r23) {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19U0.draw(android.graphics.Canvas, java.lang.CharSequence, int, int, float, int, int, int, android.graphics.Paint):void");
    }
}
