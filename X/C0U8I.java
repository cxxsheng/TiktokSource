package X;

import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.SlideDataProcessSession;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0U8I, reason: invalid class name */
/* loaded from: classes11.dex */
public interface C0U8I extends InterfaceC383470Ety {
    void E9(List<AigcMedia> list, AiGenerationTaskMediaEnum aiGenerationTaskMediaEnum, List<AigcMedia> list2, Function1<? super Effect, Unit> function1, List<UGCFusionPostProcessResource> list3, Effect effect, AICreationTaskInfo aICreationTaskInfo, Function1<? super Effect, Unit> function12);

    void RI0(Effect effect);

    Effect TR();

    SlipEffect UL(SlideDataProcessSession<SlipEffect> slideDataProcessSession);

    C707460RiH kt();

    C428430GkI qw0();

    void yf1();
}
