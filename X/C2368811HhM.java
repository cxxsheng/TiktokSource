package X;

import android.graphics.Paint;
import android.graphics.Typeface;
import com.lynx.component.svg.parser.SVG;

/* renamed from: X.1HhM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2368811HhM {
    public final SVG.Style LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final Paint LIZLLL;
    public final Paint LJ;
    public C2338591GZi LJFF;
    public C2338591GZi LJI;

    public C2368811HhM() {
        Paint paint = new Paint();
        this.LIZLLL = paint;
        paint.setFlags(193);
        paint.setHinting(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setTypeface(Typeface.DEFAULT);
        Paint paint2 = new Paint();
        this.LJ = paint2;
        paint2.setFlags(193);
        paint2.setHinting(0);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setTypeface(Typeface.DEFAULT);
        this.LIZ = SVG.Style.LIZ();
    }

    public C2368811HhM(C2368811HhM c2368811HhM) {
        this.LIZIZ = c2368811HhM.LIZIZ;
        this.LIZJ = c2368811HhM.LIZJ;
        this.LIZLLL = new Paint(c2368811HhM.LIZLLL);
        this.LJ = new Paint(c2368811HhM.LJ);
        C2338591GZi c2338591GZi = c2368811HhM.LJFF;
        if (c2338591GZi != null) {
            this.LJFF = new C2338591GZi(c2338591GZi);
        }
        C2338591GZi c2338591GZi2 = c2368811HhM.LJI;
        if (c2338591GZi2 != null) {
            this.LJI = new C2338591GZi(c2338591GZi2);
        }
        try {
            this.LIZ = (SVG.Style) c2368811HhM.LIZ.clone();
        } catch (CloneNotSupportedException unused) {
            this.LIZ = SVG.Style.LIZ();
        }
    }
}
