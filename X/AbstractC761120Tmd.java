package X;

import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;

/* renamed from: X.0Tmd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC761120Tmd {
    public Effect LIZ;
    public final C761110Tmc LIZIZ = new InterfaceC700170RRs() { // from class: X.0Tmc
        @Override // X.InterfaceC700170RRs
        public final int getPriority() {
            return C700190RRu.LIZ();
        }

        /* JADX WARN: Removed duplicated region for block: B:210:0x0467  */
        /* JADX WARN: Removed duplicated region for block: B:220:0x0485  */
        @Override // X.InterfaceC700170RRs
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse LJJIJLIJ(X.C0RFV r36, X.C0R8K r37) {
            /*
                Method dump skipped, instructions count: 1332
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C761110Tmc.LJJIJLIJ(X.0RFV, X.0R8K):com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse");
        }
    };

    public abstract InfiniEditEffectData LIZ();

    public abstract EditPageSlideEffectMobModel LIZIZ();

    public abstract SlideGenericTemplateModel LIZJ();

    public abstract List<String> LIZLLL();

    public abstract List<String> LJ();

    public abstract List<String> LJFF();

    public abstract List<String> LJI();

    public abstract List<String> LJII();

    public abstract void LJIIIZ(String str, String str2, String str3, String str4, String str5);

    public abstract boolean LJIIJ(Effect effect);

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Tmc] */
    public AbstractC761120Tmd(Effect effect) {
        this.LIZ = effect;
    }

    public static void LJIIIIZZ(int i, List list) {
        if (i < list.size() && i >= 0) {
            list.remove(i);
        }
    }
}
