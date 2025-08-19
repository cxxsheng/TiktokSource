package X;

import android.graphics.Canvas;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.drawable.PictureDrawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.component.svg.parser.SVG;
import com.lynx.tasm.base.LLog;

/* renamed from: X.1GZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338601GZj extends PictureDrawable {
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

    public C2338601GZj(SVG svg, C2338581GZh c2338581GZh, C1904790zYg c1904790zYg) {
        super(null);
        Picture pictureLJ = svg.LJ(c2338581GZh, c1904790zYg);
        if (pictureLJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("renderToPicture success.svgHashCode:");
            sb.append(svg.hashCode());
            sb.append(" picture hashCode:");
            sb.append(pictureLJ.hashCode());
            LLog.i("lynx_UISvg", StringBuilderCache.release(sb));
        }
        setPicture(pictureLJ);
    }
}
