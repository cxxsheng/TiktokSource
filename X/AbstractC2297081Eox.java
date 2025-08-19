package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Eox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2297081Eox<T> {
    public final T LIZ;
    public float LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public float LJ;
    public float LJFF;
    public RectF LJI;
    public RectF LJII;
    public boolean LJIIIIZZ;

    public abstract void LIZ(Canvas canvas, TextPaint textPaint, Paint paint, CharSequence charSequence);

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DouSlice{t=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC2297081Eox(float f, int i, int i2, Object obj) {
        this.LIZ = obj;
        this.LIZIZ = f;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
