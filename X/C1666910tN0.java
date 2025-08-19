package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.ss.android.ugc.aweme.feed.quick.presenter.photos.TagView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tN0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666910tN0 {
    public final Paint LIZ;
    public float LIZIZ;
    public final Paint LIZJ;
    public final /* synthetic */ TagView LIZLLL;

    public final float LIZIZ() {
        TagView tagView = this.LIZLLL;
        if (tagView.h) {
            return tagView.getMeasuredWidth() - this.LIZLLL.LIZ(8.0f);
        }
        return tagView.LIZ(8.0f);
    }

    public C1666910tN0(TagView tagView) {
        this.LIZLLL = tagView;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        this.LIZ = paint;
        this.LIZIZ = 1.0f;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(1459617792);
        paint2.setStyle(Paint.Style.FILL);
        this.LIZJ = paint2;
    }

    public final void LIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = 2;
        canvas.drawCircle(LIZIZ(), this.LIZLLL.getHeight() / 2.0f, (this.LIZLLL.b.LJFF() * this.LIZIZ) / f, this.LIZJ);
        canvas.drawCircle(LIZIZ(), this.LIZLLL.getHeight() / 2.0f, this.LIZLLL.b.LJ() / f, this.LIZ);
    }
}
