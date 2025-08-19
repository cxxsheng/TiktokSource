package X;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.Arrays;

/* renamed from: X.1EcR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2289321EcR {
    public int LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public int[] LJFF;
    public final /* synthetic */ StaggeredGridLayoutManager LJI;

    public final void LIZ() {
        this.LIZ = -1;
        this.LIZIZ = Integer.MIN_VALUE;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = false;
        int[] iArr = this.LJFF;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }

    public C2289321EcR(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.LJI = staggeredGridLayoutManager;
        LIZ();
    }
}
