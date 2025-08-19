package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0U8H, reason: invalid class name */
/* loaded from: classes11.dex */
public interface C0U8H extends InterfaceC383470Ety {
    MutableLiveData B8();

    void C0();

    void E9(List<AigcMedia> list, AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum, List<AigcMedia> list2, Function1<? super Effect, Unit> function1, List<UGCFusionPostProcessResource> list3, Effect effect, AICreationTaskInfo aICreationTaskInfo, Function1<? super Effect, Unit> function12);

    void F4(C771540U8f c771540U8f);

    void I8();

    void J2(boolean z);

    InterfaceC700130RRo K0();

    C694510R5y LJIIJ();

    boolean LJIILJJIL();

    void LJJJJL(float f, boolean z);

    List<InteractStickerStruct> LLD();

    void LLJJ(boolean z);

    void LLJLILLLLZIIL();

    void LLLLII(EditSlideSlipBottomStickerApi.HidePointEntranceReason hidePointEntranceReason);

    C694510R5y LLLLLLJ();

    void LLLLLLLZIL(String str, boolean z, boolean z2, boolean z3, int i);

    InterfaceC691960QyN LP();

    boolean Lh(Effect effect);

    boolean Nd();

    C692300Qyv O3();

    void R2();

    void W();

    C694510R5y e0();

    boolean e2();

    ArrayList<Asset> gN0();

    Effect getCurrentEffect();

    LiveData<Boolean> getShowStatus();

    C694510R5y o();

    boolean s8();

    void t9(boolean z);

    void v2(EditSlideSlipBottomStickerApi.HidePointEntranceReason hidePointEntranceReason);

    boolean w4();
}
