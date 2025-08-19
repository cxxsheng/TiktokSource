package X;

import android.util.Pair;
import android.view.View;
import com.bytedance.ies.ugc.aweme.classroom.player.ScaleType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2282951EHi {
    public final View LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public ScaleType LJII;
    public float LJIIIIZZ;

    public final float LIZ() {
        int i;
        float f;
        int iIntValue;
        int i2 = this.LJFF;
        if (i2 != 0 && (i = this.LIZIZ) != 0) {
            float f2 = this.LJI / i2;
            float f3 = this.LIZJ / i;
            Pair<Integer, Integer> pairLIZIZ = LIZIZ();
            Integer num = (Integer) pairLIZIZ.first;
            Integer num2 = (Integer) pairLIZIZ.second;
            if (f3 > f2) {
                f = this.LJFF * 1.0f;
                Intrinsics.checkNotNull(num);
                iIntValue = num.intValue();
            } else {
                f = this.LJI * 1.0f;
                Intrinsics.checkNotNull(num2);
                iIntValue = num2.intValue();
            }
            return f / iIntValue;
        }
        return 0.0f;
    }

    public final Pair<Integer, Integer> LIZIZ() {
        int i;
        int i2 = this.LIZIZ;
        if (i2 > 0 && (i = this.LIZJ) > 0) {
            int i3 = this.LJFF;
            int i4 = this.LJI;
            int i5 = (int) (i * ((i3 * 1.0f) / i2));
            if (i5 > i4) {
                i3 = (int) (i2 * ((i4 * 1.0f) / i));
            } else {
                i4 = i5;
            }
            return new Pair<>(Integer.valueOf(i3), Integer.valueOf(i4));
        }
        return new Pair<>(0, 0);
    }

    public final float LIZJ() {
        return this.LIZ.getLeft() + ((this.LIZ.getWidth() - (this.LIZ.getWidth() * this.LIZ.getScaleX())) / 2.0f) + this.LIZ.getTranslationX();
    }

    public final float LIZLLL() {
        return this.LIZ.getTop() + ((this.LIZ.getHeight() - (this.LIZ.getHeight() * this.LIZ.getScaleY())) / 2.0f) + this.LIZ.getTranslationY();
    }

    public C2282951EHi(View videoContainer, InterfaceC2282991EHm gestureView) {
        Intrinsics.checkNotNullParameter(videoContainer, "videoContainer");
        Intrinsics.checkNotNullParameter(gestureView, "gestureView");
        this.LIZ = videoContainer;
        this.LJII = ScaleType.CENTER_INSIDE;
        this.LJIIIIZZ = Float.MAX_VALUE;
    }
}
