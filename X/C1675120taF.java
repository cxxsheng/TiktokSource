package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0taF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675120taF extends BitmapDrawable {
    public final Bitmap LIZ;

    public C1675120taF(Bitmap bitmap) {
        super(bitmap);
        this.LIZ = bitmap;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap bitmap = this.LIZ;
        if (bitmap == null) {
            return;
        }
        if (bitmap.isRecycled()) {
            C1271630j5S.monitorCommonLog("bitmap_draw_after_recycled", "bitmap recycled", null);
            return;
        }
        try {
            super.draw(canvas);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new20.ui.bit10", "dra", "java/lang/Exception", ProfileManager.VERSION);
            C1271630j5S.monitorCommonLog("bitmap_draw_after_recycled", e.getMessage(), null);
        }
    }
}
