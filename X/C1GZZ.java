package X;

import android.graphics.Canvas;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.drawable.PictureDrawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.component.svg.UISvg;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1GZZ, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1GZZ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ UISvg c;

    /* JADX WARN: Type inference failed for: r1v3, types: [X.1GZk] */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.c.mSVGRender != null) {
                final Picture pictureRenderPicture = this.c.mSVGRender.renderPicture(this.a, new Rect(0, 0, this.c.getWidth(), this.c.getHeight()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setServalSVGDrawable, width is ");
                sb.append(this.c.getWidth());
                sb.append(" height is ");
                sb.append(this.c.getHeight());
                sb.append(" ui-svg hashCode:");
                sb.append(this.c);
                LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
                final ?? r1 = new PictureDrawable(pictureRenderPicture) { // from class: X.1GZk
                    @Override // android.graphics.drawable.PictureDrawable, android.graphics.drawable.Drawable
                    public final void draw(Canvas canvas) {
                        Rect bounds = getBounds();
                        canvas.save();
                        if (getPicture() != null) {
                            canvas.translate(bounds.left, bounds.top);
                            canvas.drawPicture(getPicture());
                        }
                        canvas.restore();
                    }
                };
                UIThreadUtils.runOnUiThread(new Runnable() { // from class: X.1GZb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((C834320WhP) this.b.c.mView).setImageDrawable(r1);
                        this.b.c.invalidate();
                        C1GZZ c1gzz = this.b;
                        if (c1gzz.b) {
                            c1gzz.c.onLoadSuccess(null);
                        }
                    }
                });
            }
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setDrawable: the content: ");
            sb2.append(this.c.mContent);
            sb2.append(", the error message: ");
            sb2.append(e.getMessage());
            LLog.e("lynx_UISvg", StringBuilderCache.release(sb2));
        }
    }

    public C1GZZ(UISvg uISvg, String str, boolean z) {
        this.c = uISvg;
        this.a = str;
        this.b = z;
    }
}
