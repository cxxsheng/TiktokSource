package Y;

import X.C0SE6;
import X.C0SVY;
import X.C0SVZ;
import X.C712410RqG;
import X.C718760S1f;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class AObjectS0S0200004_17 implements Function1 {
    public final int $t;
    public float f2;
    public float f3;
    public float f4;
    public float f5;
    public Object l0;
    public Object l1;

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

    public static final Object invoke$0(AObjectS0S0200004_17 aObjectS0S0200004_17, Object obj) {
        C718760S1f c718760S1f = (C718760S1f) aObjectS0S0200004_17.l0;
        C0SVY c0svy = (C0SVY) aObjectS0S0200004_17.l1;
        float f = aObjectS0S0200004_17.f2;
        float f2 = aObjectS0S0200004_17.f3;
        float f3 = aObjectS0S0200004_17.f4;
        float f4 = aObjectS0S0200004_17.f5;
        C712410RqG c712410RqG = (C712410RqG) obj;
        c718760S1f.getClass();
        float[] fArrLJJIJIIJI = c712410RqG.LJII().LIZ().LJJIJIIJI(c0svy.c.uuid);
        StickerItemModel stickerItemModel = c0svy.c;
        stickerItemModel.currentOffsetX = fArrLJJIJIIJI[0];
        stickerItemModel.currentOffsetY = fArrLJJIJIIJI[1];
        float[] fArr = c718760S1f.LJIIJ;
        fArr[0] = fArr[0] + f;
        fArr[1] = fArr[1] + f2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c0svy.c.uuid);
        c712410RqG.LJII().LJIIL(arrayList, Float.valueOf(c718760S1f.LJIIJ[0]), Float.valueOf(c718760S1f.LJIIJ[1]));
        c0svy.LJIIZILJ(f3, f4);
        return null;
    }

    public static final Object invoke$1(AObjectS0S0200004_17 aObjectS0S0200004_17, Object obj) {
        C0SE6 c0se6 = (C0SE6) aObjectS0S0200004_17.l0;
        C0SVZ c0svz = (C0SVZ) aObjectS0S0200004_17.l1;
        float f = aObjectS0S0200004_17.f2;
        float f2 = aObjectS0S0200004_17.f3;
        float f3 = aObjectS0S0200004_17.f4;
        float f4 = aObjectS0S0200004_17.f5;
        C712410RqG c712410RqG = (C712410RqG) obj;
        c0se6.getClass();
        float[] fArrLJJIJIIJI = c712410RqG.LJII().LIZ().LJJIJIIJI(c0svz.c.uuid);
        StickerItemModel stickerItemModel = c0svz.c;
        stickerItemModel.currentOffsetX = fArrLJJIJIIJI[0];
        stickerItemModel.currentOffsetY = fArrLJJIJIIJI[1];
        float[] fArr = c0se6.LJIIJ;
        fArr[0] = fArr[0] + f;
        fArr[1] = fArr[1] + f2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c0svz.c.uuid);
        c712410RqG.LJII().LJIIL(arrayList, Float.valueOf(c0se6.LJIIJ[0]), Float.valueOf(c0se6.LJIIJ[1]));
        c0svz.LJIILIIL(f3, f4);
        return null;
    }

    public AObjectS0S0200004_17(Object obj, Object obj2, float f, float f2, float f3, float f4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.f2 = f;
        this.f3 = f2;
        this.f4 = f3;
        this.f5 = f4;
    }
}
