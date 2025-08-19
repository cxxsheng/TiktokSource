package X;

import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AiGenerationTaskMediaEnum;
import com.ss.android.ugc.aweme.aicreation.ProcessType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SaveLocalMedias;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;

/* renamed from: X.0GJ3, reason: invalid class name */
/* loaded from: classes2.dex */
public interface C0GJ3 {
    Effect LIZ();

    String LIZIZ();

    UGCFusionResultAlgorithmLabel LIZJ();

    String LIZLLL();

    List<UGCFusionPostProcessResource> LJ();

    String LJFF();

    AICreationTaskInfo LJI();

    String LJII();

    Effect LJIIIIZZ();

    String LJIIIZ();

    SaveLocalMedias LJIIJ();

    List<AigcMedia> LJIIJJI();

    boolean LJIIL();

    List<String> LJIILIIL();

    AiGenerationTaskMediaEnum getMediaType();

    ProcessType processType();
}
