package X;

import android.content.Context;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GL9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GL9 extends C0GL4<Unit> {
    public final Context LIZIZ;
    public final ShortVideoContext LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final LoraUgcPrompt LJFF;
    public final String LJI;
    public final Effect LJII;
    public final AiPortraitModelListResponse LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final List<AigcRefImageResource> LJIIL;
    public final AiProfileModelResponse LJIILIIL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GL9(C0GL0 commonData) {
        boolean zAreEqual;
        LoraUgcPrompt ugcPrompts;
        String aiTabName;
        super(commonData);
        C0GLK bizData = C0GLJ.LIZ;
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.LIZIZ = commonData.LIZ;
        this.LIZJ = commonData.LIZIZ;
        AIGCUGCLORAData ugcLoraData = commonData.LIZJ.getUgcLoraData();
        if (ugcLoraData != null) {
            zAreEqual = Intrinsics.areEqual(ugcLoraData.getNeedGenerateSticker(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        this.LIZLLL = zAreEqual;
        this.LJ = commonData.LJFF;
        AIGCUGCLORAData ugcLoraData2 = commonData.LIZJ.getUgcLoraData();
        if (ugcLoraData2 != null) {
            ugcPrompts = ugcLoraData2.getUgcPrompts();
        } else {
            ugcPrompts = null;
        }
        this.LJFF = ugcPrompts;
        this.LJI = commonData.LIZJ.getEffectList();
        this.LJII = commonData.LIZJ.getEffect();
        this.LJIIIIZZ = commonData.LIZJ.getMultiPortraitModel();
        AIGCUGCLORAData ugcLoraData3 = commonData.LIZJ.getUgcLoraData();
        if (ugcLoraData3 != null) {
            aiTabName = ugcLoraData3.getAiTabName();
        } else {
            aiTabName = null;
        }
        this.LJIIIZ = aiTabName;
        this.LJIIJ = commonData.LJI;
        this.LJIIJJI = commonData.LIZJ.getAiEntrance();
        AIGCUGCLORAData ugcLoraData4 = commonData.LIZJ.getUgcLoraData();
        this.LJIIL = ugcLoraData4 != null ? ugcLoraData4.getRefImageResources() : null;
        this.LJIILIIL = commonData.LIZJ.getLoraModel();
    }
}
