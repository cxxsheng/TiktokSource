package Y;

import X.C0SVY;
import X.C0SVZ;
import X.C712410RqG;
import com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class AObjectS13S0102000_17 implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS13S0102000_17 aObjectS13S0102000_17, Object obj) {
        C0SVY c0svy = (C0SVY) aObjectS13S0102000_17.l0;
        int i = aObjectS13S0102000_17.i1;
        int i2 = aObjectS13S0102000_17.i2;
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c0svy.c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LIZLLL = i;
            baseStickerParamsLJIJI.LJ = i2;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS13S0102000_17 aObjectS13S0102000_17, Object obj) {
        C0SVZ c0svz = (C0SVZ) aObjectS13S0102000_17.l0;
        int i = aObjectS13S0102000_17.i1;
        int i2 = aObjectS13S0102000_17.i2;
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c0svz.c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LIZLLL = i;
            baseStickerParamsLJIJI.LJ = i2;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public AObjectS13S0102000_17(Object obj, int i, int i2, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.i1 = i;
        this.i2 = i2;
    }
}
