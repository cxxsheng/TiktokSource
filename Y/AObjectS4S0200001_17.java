package Y;

import X.C0SVY;
import X.C712410RqG;
import X.C718760S1f;
import com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class AObjectS4S0200001_17 implements Function1 {
    public final int $t;
    public float f2;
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

    public static final Object invoke$0(AObjectS4S0200001_17 aObjectS4S0200001_17, Object obj) {
        float f;
        C718760S1f c718760S1f = (C718760S1f) aObjectS4S0200001_17.l0;
        C0SVY c0svy = (C0SVY) aObjectS4S0200001_17.l1;
        float f2 = aObjectS4S0200001_17.f2;
        C712410RqG c712410RqG = (C712410RqG) obj;
        c718760S1f.getClass();
        c712410RqG.LIZ();
        if (!c0svy.c.isSubtitleRule()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) c718760S1f.LIZ).iterator();
            float f3 = 0.0f;
            while (it.hasNext()) {
                C0SVY c0svy2 = (C0SVY) it.next();
                if (c0svy2.q) {
                    StickerItemModel stickerItemModel = c0svy2.c;
                    float f4 = stickerItemModel.currentOffsetY;
                    float f5 = c718760S1f.LIZLLL.d;
                    float f6 = (f2 / f5) + f4;
                    if (f2 >= 0.0f && f6 > 1.0f) {
                        f = (1.0f - f4) * f5;
                    } else if (f2 <= 0.0f && f6 < 0.0f) {
                        f = (0.0f - f4) * f5;
                    } else {
                        f = f2;
                    }
                    stickerItemModel.currentOffsetY = f4 + (f / f5);
                    c0svy2.LJIIZILJ(0.0f, f);
                    arrayList.add(c0svy2.c.uuid);
                    f3 = c0svy2.c.currentOffsetY;
                }
            }
            c712410RqG.LJII().LJJLIIIJL(arrayList, null, Float.valueOf(f3), true);
        }
        c712410RqG.LIZIZ();
        return null;
    }

    public static final Object invoke$1(AObjectS4S0200001_17 aObjectS4S0200001_17, Object obj) {
        C718760S1f c718760S1f = (C718760S1f) aObjectS4S0200001_17.l0;
        float f = aObjectS4S0200001_17.f2;
        C0SVY c0svy = (C0SVY) aObjectS4S0200001_17.l1;
        C712410RqG c712410RqG = (C712410RqG) obj;
        c718760S1f.getClass();
        c712410RqG.LIZ();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) c718760S1f.LIZ).iterator();
        while (it.hasNext()) {
            C0SVY c0svy2 = (C0SVY) it.next();
            if (c0svy2.q) {
                float f2 = c0svy2.a;
                float f3 = c0svy2.b;
                float f4 = c0svy2.c.scale * f;
                if (f4 >= f2 || f >= 1.0f) {
                    if (f4 <= f3 || f <= 1.0f) {
                        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c0svy2.c.uuid);
                        if (baseStickerParamsLJIJI != null) {
                            baseStickerParamsLJIJI.LJIIIZ *= f;
                        }
                        c0svy2.c.scale = f4;
                        c0svy2.LJIJJ(f);
                        c0svy2.c.stickerDrawScale = c0svy2.p;
                        arrayList.add(c0svy2.c.uuid);
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            c712410RqG.LJII().LJJJJZI(arrayList, c0svy.c.scale, true);
        }
        c712410RqG.LIZIZ();
        return null;
    }

    public AObjectS4S0200001_17(float f, C718760S1f c718760S1f, C0SVY c0svy, int i) {
        this.$t = i;
        if (i != 0) {
            this.l0 = c718760S1f;
            this.f2 = f;
            this.l1 = c0svy;
        } else {
            this.l0 = c718760S1f;
            this.l1 = c0svy;
            this.f2 = f;
        }
    }
}
