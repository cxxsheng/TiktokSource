package X;

import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rLK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588990rLK {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final float LIZ;
    public final int LIZIZ;
    public final Typeface LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final float LJII;
    public float LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1588990rLK)) {
            return false;
        }
        C1588990rLK c1588990rLK = (C1588990rLK) obj;
        return Float.compare(this.LIZ, c1588990rLK.LIZ) == 0 && this.LIZIZ == c1588990rLK.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1588990rLK.LIZJ) && this.LIZLLL == c1588990rLK.LIZLLL && this.LJ == c1588990rLK.LJ && this.LJFF == c1588990rLK.LJFF && this.LJI == c1588990rLK.LJI && Float.compare(this.LJII, c1588990rLK.LJII) == 0 && Float.compare(this.LJIIIIZZ, c1588990rLK.LJIIIIZZ) == 0;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((Float.floatToIntBits(this.LIZ) * 31) + this.LIZIZ) * 31;
        Typeface typeface = this.LIZJ;
        return ((((((((((((iFloatToIntBits + (typeface == null ? 0 : typeface.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + Float.floatToIntBits(this.LJII)) * 31) + Float.floatToIntBits(this.LJIIIIZZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextConfig(textSizeInPx=");
        sb.append(this.LIZ);
        sb.append(", minHeight=");
        sb.append(this.LIZIZ);
        sb.append(", typeface=");
        sb.append(this.LIZJ);
        sb.append(", paddingLeft=");
        sb.append(this.LIZLLL);
        sb.append(", paddingTop=");
        sb.append(this.LJ);
        sb.append(", paddingRight=");
        sb.append(this.LJFF);
        sb.append(", paddingBottom=");
        sb.append(this.LJI);
        sb.append(", lineSpacing=");
        sb.append(this.LJII);
        sb.append(", fontSizeScale=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static void LIZIZ(C1588990rLK c1588990rLK, ImageView imageView) {
        c1588990rLK.getClass();
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        float f = c1588990rLK.LJIIIIZZ;
        if (f > 0.0f) {
            imageView.setScaleX(f);
            imageView.setScaleY(c1588990rLK.LJIIIIZZ);
        }
    }

    public final void LIZ(TextView textView, boolean z) {
        float fLIZ;
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (z) {
            fLIZ = C1589320rLr.LIZ(this.LIZ, this.LJIIIIZZ);
        } else {
            fLIZ = this.LIZ;
        }
        textView.setTextSize(0, fLIZ);
        textView.setMinHeight(this.LIZIZ);
        float f = this.LJII;
        if (f != -1.0f) {
            textView.setLineSpacing(f, textView.getLineSpacingMultiplier());
        }
        Typeface typeface = this.LIZJ;
        if (typeface != null) {
            textView.setTypeface(typeface);
        }
        int paddingLeft = this.LIZLLL;
        if (paddingLeft == -1) {
            paddingLeft = textView.getPaddingLeft();
        }
        int paddingTop = this.LJ;
        if (paddingTop == -1) {
            paddingTop = textView.getPaddingTop();
        }
        int paddingRight = this.LJFF;
        if (paddingRight == -1) {
            paddingRight = textView.getPaddingRight();
        }
        int paddingBottom = this.LJI;
        if (paddingBottom == -1) {
            paddingBottom = textView.getPaddingBottom();
        }
        textView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    public /* synthetic */ C1588990rLK(float f, int i, Typeface typeface, int i2, int i3, int i4, int i5) {
        this(f, i, typeface, i2, i3, i4, i5, -1.0f, 0.0f);
    }

    public C1588990rLK(float f, int i, Typeface typeface, int i2, int i3, int i4, int i5, float f2, float f3) {
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = typeface;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = i5;
        this.LJII = f2;
        this.LJIIIIZZ = f3;
    }
}
