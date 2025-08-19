package X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableImage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sAX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620740sAX extends BitmapDrawable {
    public final Bitmap LIZ;
    public final CloseableReference<CloseableImage> LIZIZ;

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.LIZ;
        if (bitmap != null && !bitmap.isRecycled()) {
            try {
                super.draw(canvas);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.continuechat.log1.bit10", "dra", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public C1620740sAX(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
        this.LIZ = bitmap;
    }

    public C1620740sAX(Resources resources, Bitmap bitmap, CloseableReference<CloseableImage> closeableReference) {
        super(resources, bitmap);
        this.LIZ = bitmap;
        this.LIZIZ = closeableReference;
    }
}
