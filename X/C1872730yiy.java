package X;

import android.graphics.Paint;
import android.graphics.Path;
import androidx.core.view.ViewCompat;
import com.bytedance.ies.ugc.aweme.evil.view.DrawDecorator;

/* renamed from: X.0yiy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1872730yiy {
    public DrawDecorator.BorderStyle LIZJ;
    public final Paint LJFF;
    public final float[] LIZ = new float[8];
    public final Path LIZIZ = new Path();
    public float LIZLLL = C1868950ycs.LIZJ(Float.valueOf(1.0f));
    public int LJ = ViewCompat.MEASURED_STATE_MASK;

    public C1872730yiy() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        this.LJFF = paint;
    }
}
