package Y;

import X.C0GTH;
import X.C0R93;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C416000GCt;
import X.C428320Gk7;
import X.C500380Jd3;
import X.C756580TfJ;
import X.C756900Tfp;
import android.content.Intent;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.model.InfiniProjectDraftData;
import com.ss.android.ugc.aweme.services.external.draft.FunExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.images.thumbs.jumpalbum.ImagePublishChosenResultImpl;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VEUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS283S0300000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class AContinuationS182S0300000_9 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS182S0300000_9 aContinuationS182S0300000_9, Task task) {
        if (task.isCompleted() && task.getResult() != null) {
            HashMap map = (HashMap) aContinuationS182S0300000_9.l0;
            String fileLocalUriPath = ((MyMediaModel) aContinuationS182S0300000_9.l1).getFileLocalUriPath();
            Object result = task.getResult();
            Intrinsics.checkNotNull(result);
            map.put(fileLocalUriPath, result);
            ((MyMediaModel) aContinuationS182S0300000_9.l1).i = (VEUtils.VEVideoFileInfo) task.getResult();
            ((Function1) aContinuationS182S0300000_9.l2).invoke((MyMediaModel) aContinuationS182S0300000_9.l1);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS182S0300000_9 aContinuationS182S0300000_9, Task task) {
        ((ImagePublishChosenResultImpl) aContinuationS182S0300000_9.l0).getClass();
        C428320Gk7.LIZ = (VideoPublishEditModel) aContinuationS182S0300000_9.l1;
        C756900Tfp.LIZ().LIZLLL(((ImagePublishChosenResultImpl) aContinuationS182S0300000_9.l0).a, (Intent) aContinuationS182S0300000_9.l2, "album", null);
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS182S0300000_9 aContinuationS182S0300000_9, Task task) {
        final String str;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Object obj = ((List) task.getResult()).get(0);
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = ((List) task.getResult()).get(1);
        if (!(obj2 instanceof Boolean)) {
            obj2 = null;
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("customizedId=");
        sb.append(str);
        sb.append(" propExported=");
        sb.append(obj2);
        C1G59.LJII(c1776250wDM, "AICreationCustomizedPropTask", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            C0GTH c0gth = (C0GTH) aContinuationS182S0300000_9.l0;
            final CreationData creationData = (CreationData) aContinuationS182S0300000_9.l1;
            final ALambdaS283S0300000_9 aLambdaS283S0300000_9 = new ALambdaS283S0300000_9(c0gth, creationData, (C0R93) aContinuationS182S0300000_9.l2, 26);
            c0gth.getClass();
            InfiniEditEffectData editPageEffectData = creationData.getEditorData().getPackData().get(0).getEditPageEffectData();
            if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
                editPageSlideEffectMobModel.setCustomizedPropId(str);
            }
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
            C756580TfJ.LIZ.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.InfiniAICreationCustomizedPropTask$updateDraftCustomizedId$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InfiniProjectData infiniProjectData;
                    List<InfiniPackData> packData;
                    InfiniPackData infiniPackData;
                    InfiniEditEffectData editPageEffectData2;
                    EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
                    C2268221DjV.LIZ().LJJIIZ();
                    DraftServiceOld draftServiceOld2 = DraftServiceOld.LIZ;
                    String creationId = creationData.getEditContextModel().getCreationId();
                    if (creationId == null) {
                        creationId = C500380Jd3.LIZ();
                    }
                    AwemeDraft awemeDraftQueryDraft = draftServiceOld2.queryDraft(creationId);
                    if (awemeDraftQueryDraft != null) {
                        InfiniProjectDraftData infiniProjectDraftDataLJJLIIIIJ = awemeDraftQueryDraft.LJJLIIIIJ();
                        if (infiniProjectDraftDataLJJLIIIIJ instanceof InfiniProjectData) {
                            infiniProjectData = (InfiniProjectData) infiniProjectDraftDataLJJLIIIIJ;
                        } else {
                            infiniProjectData = null;
                        }
                        boolean zBooleanValue = false;
                        if (infiniProjectData != null && (packData = infiniProjectData.getPackData()) != null && (infiniPackData = packData.get(0)) != null && (editPageEffectData2 = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel2 = editPageEffectData2.getEditPageSlideEffectMobModel()) != null) {
                            editPageSlideEffectMobModel2.setCustomizedPropId(str);
                        }
                        if (C416000GCt.LIZ()) {
                            Boolean bool = (Boolean) FunExtKt.syncGet(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new InfiniAICreationCustomizedPropTask$updateDraftCustomizedId$1$isSuccess$1(awemeDraftQueryDraft, null));
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                            }
                        } else {
                            C2268221DjV.LIZ().LJJIIZ();
                            zBooleanValue = draftServiceOld2.LJJ(DraftSaveFrom.AI_CREATION, awemeDraftQueryDraft, false, null).getFirst().booleanValue();
                        }
                        if (zBooleanValue) {
                            C1G59.LJII(C1776250wDM.LIZIZ, "AICreationCustomizedPropTask", "updateDraft success");
                        } else {
                            C1G59.LJII(C1776250wDM.LIZIZ, "AICreationCustomizedPropTask", "updateDraft error");
                        }
                    }
                    aLambdaS283S0300000_9.invoke();
                }
            });
        } else {
            ((C0R93) aContinuationS182S0300000_9.l2).LIZIZ(null, false);
        }
        return Unit.INSTANCE;
    }

    public AContinuationS182S0300000_9(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
        this.l2 = obj3;
    }
}
