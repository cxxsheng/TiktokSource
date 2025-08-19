package X;

import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;

/* renamed from: X.1Htl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376501Htl {
    public final float LIZ;
    public final String LIZIZ;
    public final C1GTR LIZJ;
    public final short LIZLLL;
    public final ArrayList<C2376511Htm> LJ;
    public final RectF LJFF;
    public final RectF LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiWatermarkFileExtendInfo(version=");
        sb.append(this.LIZ);
        sb.append(", styleId=");
        sb.append(this.LIZIZ);
        sb.append(", background=");
        sb.append(this.LIZJ);
        sb.append(", bitmapNum=");
        sb.append((int) this.LIZLLL);
        sb.append(", bitmaps=");
        sb.append(this.LJ);
        sb.append(", imageDisplayRect=");
        sb.append(this.LJFF);
        sb.append(", videoDisplayRect=");
        sb.append(this.LJI);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public C2376501Htl(C2376521Htn c2376521Htn) {
        this.LIZIZ = "";
        this.LIZ = c2376521Htn.LIZ;
        this.LIZIZ = c2376521Htn.LIZIZ;
        this.LIZJ = c2376521Htn.LIZJ;
        this.LIZLLL = c2376521Htn.LIZLLL;
        this.LJ = c2376521Htn.LJ;
        this.LJFF = c2376521Htn.LJFF;
        this.LJI = c2376521Htn.LJI;
    }
}
