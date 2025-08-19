package X;

import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.Direction;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.09L5, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09L5 {
    public JSONObject LIZJ;
    public InterfaceC2383809Fp LIZLLL;
    public String LJ;
    public String LJFF;
    public float LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public float LJIILIIL;
    public float LJIILJJIL;
    public String LJIILL;
    public Float LJIILLIIL;
    public Float LJIIZILJ;
    public Float LJIJ;
    public Float LJIJI;
    public Float LJIJJ;
    public Float LJIJJLI;
    public int LJJI;
    public Object LJJII;
    public int LIZ = -1;
    public int LIZIZ = -1;
    public float LJI = -1.0f;
    public float LJII = -1.0f;
    public float LJIIIIZZ = 1.0f;
    public float LJIIIZ = -1.0f;
    public int LJIL = 1;
    public int LJJ = 1;
    public int LJJIFFI = -1;

    public final int LIZ(Direction direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        if (this.LJIIJ > 0.0f) {
            return UnitUtils.dp2px((int) r1);
        }
        int i = C2397709Ky.LIZ[direction.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return UnitUtils.dp2px((int) this.LJIILJJIL);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return UnitUtils.dp2px((int) this.LJIILIIL);
            }
            return UnitUtils.dp2px((int) this.LJIIL);
        }
        return UnitUtils.dp2px((int) this.LJIIJJI);
    }
}
