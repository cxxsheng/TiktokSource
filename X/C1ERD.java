package X;

import android.graphics.Matrix;
import android.graphics.Shader;
import java.util.Map;

/* renamed from: X.1ERD, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1ERD {
    public final C1ERH LIZ;
    public final C1ERG LIZIZ;
    public final C1ERF LIZJ;
    public final Matrix LIZLLL;
    public final float[] LJ = new float[9];
    public boolean LJFF;
    public Shader[] LJI;
    public Shader LJII;
    public final /* synthetic */ C1ERC LJIIIIZZ;

    public C1ERD(C1ERC c1erc, C1ERH c1erh) {
        C2280421E7p c2280421E7p;
        this.LJIIIIZZ = c1erc;
        this.LIZ = c1erh;
        Map<String, C2280421E7p> map = c1erc.l;
        if (map != null && (c2280421E7p = map.get(c1erh.LJIIL)) != null && c2280421E7p.LIZ != null) {
            this.LIZIZ = null;
            this.LIZJ = null;
            this.LIZLLL = new Matrix();
        } else {
            this.LIZIZ = new C1ERG();
            this.LIZJ = new C1ERF();
            this.LIZLLL = c1erc.f;
        }
    }
}
