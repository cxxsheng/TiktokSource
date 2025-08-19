package X;

import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.grecorder.graphics.opengl.gles.Drawable2d;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wQL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784300wQL {
    public final Drawable2d LIZ;
    public C1784280wQJ LIZIZ;

    public C1784300wQL(C1784280wQJ c1784280wQJ, int i) {
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("FullFrameRect", "mProgram = program");
        }
        this.LIZIZ = c1784280wQJ;
        if (RecorderLog.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mRectDrawable = new Drawable2d(Drawable2d.Prefab.FULL_RECTANGLE, rotation); rotation:");
            sb.append(i);
            RecorderLog.LIZ("FullFrameRect", StringBuilderCache.release(sb));
        }
        this.LIZ = new Drawable2d(Drawable2d.Prefab.FULL_RECTANGLE, i);
    }
}
