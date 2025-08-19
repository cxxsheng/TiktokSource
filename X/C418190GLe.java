package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueStateHandlerKt;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.QueueState;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.ALambdaS0S3100200_9;
import kotlin.jvm.internal.ALambdaS4S2100100_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0GLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418190GLe implements InterfaceC418280GLn {
    public final InterfaceC418200GLf LIZ;
    public final CreationData LIZIZ;
    public final EditPageSlideEffectMobModel LIZJ;

    public C418190GLe(InterfaceC418200GLf interfaceC418200GLf, CreationData creationData, EditPageSlideEffectMobModel editSlideModel) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(editSlideModel, "editSlideModel");
        this.LIZ = interfaceC418200GLf;
        this.LIZIZ = creationData;
        this.LIZJ = editSlideModel;
    }

    @Override // X.InterfaceC418280GLn
    public final void LIZ(long j, String str, String str2, String reqKey, String str3, String str4, boolean z) {
        boolean z2;
        String effectId;
        AICreationQueueInfo aiCreationQueueInfo;
        String effectId2;
        Intrinsics.checkNotNullParameter(reqKey, "reqKey");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAsyncResponse: ");
        sb.append(z);
        sb.append(", ");
        sb.append(j);
        sb.append(", ");
        sb.append(str2);
        sb.append(", ");
        sb.append(str3);
        sb.append(", ");
        sb.append(str4);
        sb.append(", ");
        sb.append(this.LIZIZ.getEditReportModel().getContentSource());
        C1G59.LJII(c1776250wDM, "AI_Creation_aigc_unify_old", StringBuilderCache.release(sb));
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Long lKY = null;
        if (!z2 && j >= 0 && this.LIZJ.getEffect() != null) {
            if (!z) {
                InterfaceC418200GLf interfaceC418200GLf = this.LIZ;
                if (interfaceC418200GLf != null) {
                    QueueState queueState = QueueState.Failed;
                    queueState.setCode(str3);
                    queueState.setDescription(str4);
                    interfaceC418200GLf.ib1(queueState, null);
                }
                Effect effect = this.LIZJ.getEffect();
                if (effect != null) {
                    effectId2 = effect.getEffectId();
                } else {
                    effectId2 = null;
                }
                InterfaceC418200GLf interfaceC418200GLf2 = this.LIZ;
                if (interfaceC418200GLf2 != null) {
                    lKY = interfaceC418200GLf2.kY();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("upload task failed: ");
                sb2.append(str3);
                sb2.append(", ");
                sb2.append(str4);
                AICreationQueueStateHandlerKt.LJFF(false, lKY, str2, effectId2, 1, -100020, StringBuilderCache.release(sb2), null);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(C2268221DjV.LIZ().LJJIJL().LIZIZ(this.LIZIZ.getEditContextModel().getCreationId(), DraftResourceType.ROOT));
            Effect effect2 = this.LIZJ.getEffect();
            Intrinsics.checkNotNull(effect2);
            sb3.append(effect2.getEffectId());
            sb3.append("/effect_cache/");
            String strRelease = StringBuilderCache.release(sb3);
            AICreationEditModel aiCreationEditModel = this.LIZJ.getAiCreationEditModel();
            if (aiCreationEditModel != null && (aiCreationQueueInfo = aiCreationEditModel.getAiCreationQueueInfo()) != null) {
                aiCreationQueueInfo.setStatus(1);
                aiCreationQueueInfo.setTaskId(str2);
                aiCreationQueueInfo.setWaitingTime(j);
                aiCreationQueueInfo.setWaitingTimeTip(str);
                aiCreationQueueInfo.setReqKey(reqKey);
                aiCreationQueueInfo.setSavePath(strRelease);
                aiCreationQueueInfo.setMediaType(1);
            }
            this.LIZIZ.getEditorData().getAudioData().getMusicModel().setMusicVolume(1.0d);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C2268221DjV.LIZ().LJJLIL().saveDraft(this.LIZIZ, new ALambdaS0S3100200_9(this, str2, strRelease, j, jCurrentTimeMillis, str, 0), new ALambdaS4S2100100_9(this, str2, jCurrentTimeMillis, str3, 1));
            return;
        }
        InterfaceC418200GLf interfaceC418200GLf3 = this.LIZ;
        if (interfaceC418200GLf3 != null) {
            QueueState queueState2 = QueueState.Failed;
            queueState2.setCode(str3);
            queueState2.setDescription(str4);
            interfaceC418200GLf3.ib1(queueState2, null);
        }
        Effect effect3 = this.LIZJ.getEffect();
        if (effect3 != null) {
            effectId = effect3.getEffectId();
        } else {
            effectId = null;
        }
        InterfaceC418200GLf interfaceC418200GLf4 = this.LIZ;
        if (interfaceC418200GLf4 != null) {
            lKY = interfaceC418200GLf4.kY();
        }
        AICreationQueueStateHandlerKt.LJFF(false, lKY, str2, effectId, 1, -100019, "upload task params error", null);
    }
}
