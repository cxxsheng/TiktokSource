package Y;

import X.C0S8C;
import X.C0S8H;
import X.C0SVY;
import X.C0SVZ;
import X.C712410RqG;
import X.C713640RsF;
import com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class AObjectS41S0110000_17 implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS41S0110000_17 aObjectS41S0110000_17, Object obj) {
        C0SVY c0svy = (C0SVY) aObjectS41S0110000_17.l0;
        boolean z = aObjectS41S0110000_17.z1;
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c0svy.c.uuid);
        if (baseStickerParamsLJIJI != null) {
            if (z) {
                baseStickerParamsLJIJI.LJIIIIZZ = 0.3137255f;
            } else {
                baseStickerParamsLJIJI.LJIIIIZZ = 1.0f;
            }
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$2(AObjectS41S0110000_17 aObjectS41S0110000_17, Object obj) {
        C0SVZ c0svz = (C0SVZ) aObjectS41S0110000_17.l0;
        boolean z = aObjectS41S0110000_17.z1;
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c0svz.c.uuid);
        if (baseStickerParamsLJIJI != null) {
            if (z) {
                baseStickerParamsLJIJI.LJIIIIZZ = 0.3137255f;
            } else {
                baseStickerParamsLJIJI.LJIIIIZZ = 1.0f;
            }
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS41S0110000_17 aObjectS41S0110000_17, Object obj) {
        C713640RsF c713640RsF = (C713640RsF) aObjectS41S0110000_17.l0;
        boolean z = aObjectS41S0110000_17.z1;
        AwemeDraft awemeDraft = (AwemeDraft) obj;
        c713640RsF.LIZJ.v4();
        if (z) {
            C0S8H c0s8h = C0S8H.LIZ;
            VEVideoPublishEditActivity vEVideoPublishEditActivity = c713640RsF.LIZJ;
            C0S8C c0s8c = new C0S8C(vEVideoPublishEditActivity, vEVideoPublishEditActivity.r, vEVideoPublishEditActivity.z, vEVideoPublishEditActivity.o, awemeDraft, new AObjectS497S0100000_17(c713640RsF, 8));
            c0s8h.getClass();
            C0S8H.LIZ(c0s8c);
            c713640RsF.LIZJ.f12409Y.LIZIZ("save_draft");
            return null;
        }
        VEVideoPublishEditActivity vEVideoPublishEditActivity2 = c713640RsF.LIZJ;
        CreativeStyleToastFactory.LIZJ(vEVideoPublishEditActivity2, vEVideoPublishEditActivity2.getString(R.string.__res_0x7f11658b));
        return null;
    }

    public AObjectS41S0110000_17(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
