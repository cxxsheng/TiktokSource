package X;

import android.graphics.Bitmap;
import com.ss.ugc.aweme.ChapterPoint;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.19UQ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19UQ extends C19UR {
    public Bitmap LIZJ;
    public int LIZLLL;
    public int LJFF;
    public List<ChapterPoint> LJIIIZ;
    public final C19US LIZIZ = C19US.LIZIZ;
    public String LJ = "";
    public int LJI = -1;
    public String LJII = "";
    public String LJIIIIZZ = "";
    public final HashMap<Integer, Boolean> LJIIJ = new HashMap<>();

    @Override // X.C19UR
    public final C19UT LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ(int i) {
        Boolean bool = this.LJIIJ.get(Integer.valueOf(i));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void LIZJ(int i, boolean z) {
        this.LJIIJ.put(Integer.valueOf(i), Boolean.valueOf(z));
    }
}
