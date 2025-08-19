package X;

import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c62, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002910c62 {
    public static final /* synthetic */ int LJII = 0;
    public final String LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public GradientDrawable.Orientation LJ;
    public GradientDrawable LJFF;
    public Shader LJI;

    public final GradientDrawable LIZ() {
        GradientDrawable gradientDrawable = this.LJFF;
        if (gradientDrawable != null) {
            return gradientDrawable;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(0);
        gradientDrawable2.setGradientType(0);
        gradientDrawable2.setOrientation(this.LJ);
        gradientDrawable2.setColors(new int[]{this.LIZJ, this.LIZLLL});
        this.LJFF = gradientDrawable2;
        return gradientDrawable2;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{isGradient:");
        sb.append(this.LIZIZ);
        sb.append(", colorString:");
        sb.append(this.LIZ);
        sb.append(", startColor:");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1002910c62(String colorString) {
        Intrinsics.checkNotNullParameter(colorString, "colorString");
        this.LIZ = colorString;
        this.LJ = GradientDrawable.Orientation.LEFT_RIGHT;
    }
}
