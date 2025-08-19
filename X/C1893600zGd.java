package X;

import android.graphics.drawable.Drawable;
import com.bytedance.xelement.markdown.MarkdownShadowNode;
import com.lynx.tasm.utils.UIThreadUtils;
import java.lang.ref.WeakReference;

/* renamed from: X.0zGd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893600zGd implements Drawable.Callback {
    public C2292761Ehz a;
    public WeakReference<MarkdownShadowNode> b;

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        C2292761Ehz c2292761Ehz = this.a;
        if (c2292761Ehz != null) {
            c2292761Ehz.postInvalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        UIThreadUtils.removeCallbacks(runnable, drawable);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        UIThreadUtils.runOnUiThreadAtTime(runnable, drawable, j);
    }
}
