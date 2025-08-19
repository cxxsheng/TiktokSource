package Y;

import X.C0S11;
import X.C0SE6;
import X.C0SVY;
import X.C0SVZ;
import X.C712410RqG;
import X.C718760S1f;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.InfoStickerEditView;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class AObjectS0S0200002_17 implements Function1 {
    public final int $t;
    public float f2;
    public float f3;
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

    public static final Object invoke$0(AObjectS0S0200002_17 aObjectS0S0200002_17, Object obj) {
        C718760S1f c718760S1f = (C718760S1f) aObjectS0S0200002_17.l0;
        C0SVY c0svy = (C0SVY) aObjectS0S0200002_17.l1;
        float f = aObjectS0S0200002_17.f2;
        float f2 = aObjectS0S0200002_17.f3;
        c718760S1f.getClass();
        StickerItemModel stickerItemModel = c0svy.c;
        float f3 = stickerItemModel.currentOffsetX;
        InfoStickerEditView infoStickerEditView = c718760S1f.LIZLLL;
        stickerItemModel.currentOffsetX = f3 + (f / infoStickerEditView.c);
        stickerItemModel.currentOffsetY += f2 / infoStickerEditView.d;
        c0svy.LJIIZILJ(f, f2);
        C0S11 c0s11LJII = ((C712410RqG) obj).LJII();
        StickerItemModel stickerItemModel2 = c0svy.c;
        c0s11LJII.LJIIJJI(stickerItemModel2.uuid, Float.valueOf(stickerItemModel2.currentOffsetX), Float.valueOf(c0svy.c.currentOffsetY));
        return null;
    }

    public static final Object invoke$1(AObjectS0S0200002_17 aObjectS0S0200002_17, Object obj) {
        C0SE6 c0se6 = (C0SE6) aObjectS0S0200002_17.l0;
        C0SVZ c0svz = (C0SVZ) aObjectS0S0200002_17.l1;
        float f = aObjectS0S0200002_17.f2;
        float f2 = aObjectS0S0200002_17.f3;
        c0se6.getClass();
        StickerItemModel stickerItemModel = c0svz.c;
        float f3 = stickerItemModel.currentOffsetX;
        com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.InfoStickerEditView infoStickerEditView = c0se6.LIZLLL;
        stickerItemModel.currentOffsetX = f3 + (f / infoStickerEditView.c);
        stickerItemModel.currentOffsetY += f2 / infoStickerEditView.d;
        c0svz.LJIILIIL(f, f2);
        C0S11 c0s11LJII = ((C712410RqG) obj).LJII();
        StickerItemModel stickerItemModel2 = c0svz.c;
        c0s11LJII.LJIIJJI(stickerItemModel2.uuid, Float.valueOf(stickerItemModel2.currentOffsetX), Float.valueOf(c0svz.c.currentOffsetY));
        return null;
    }

    public AObjectS0S0200002_17(Object obj, Object obj2, float f, float f2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.f2 = f;
        this.f3 = f2;
    }
}
