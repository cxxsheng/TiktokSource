package X;

import android.content.Context;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.AIType;
import com.ss.android.ugc.aweme.aicreation.lora.AiGenerationTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.AIGCTaskProcessor;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc.LocalAigcResource;
import com.ss.android.ugc.aweme.aigc.error.UploadTaskException;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcRetryDetail;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcTaskCodeInfo;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GEx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416560GEx extends AbstractC753930Tb2 {
    public final Function2<String, C0R93, Boolean> a;
    public final C416540GEv b;
    public final C409580Fuz c;
    public final String d;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        boolean z;
        Effect effect;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (this.a.invoke(this.d, nodeCallback).booleanValue()) {
            C417920GKd.LJII("skip download resource node");
            return;
        }
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof AICreationTaskInfo) {
                if (next != null) {
                    AICreationTaskInfo aICreationTaskInfo = (AICreationTaskInfo) next;
                    if (this.b.LIZ.getTaskStatusImpl() == AiGenerationTaskStatusEnum.AiGenerationTaskGeneratedButNotReviewed.getValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String draftId = aICreationTaskInfo.getDraftId();
                    String effectId = aICreationTaskInfo.getEffectId();
                    if (effectId == null) {
                        effectId = "";
                    }
                    String strLIZ = C0GHL.LIZ(draftId, effectId);
                    Lazy lazy = AIGCTaskProcessor.LIZ;
                    Context applicationContext = C2317371Fga.LIZ.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    String taskId = aICreationTaskInfo.getTaskId();
                    String effectId2 = aICreationTaskInfo.getEffectId();
                    AigcProcessResponse aigcProcessResponse = new AigcProcessResponse(0, "", aICreationTaskInfo.getTaskId(), (String) null, this.b.LIZ.getResourceMapImpl(), (Map<String, Double>) null, (AigcRetryDetail) null, (AigcTaskCodeInfo) null);
                    String strLJJL = C418540GMn.LJJL(Integer.valueOf(aICreationTaskInfo.getAigcType()));
                    if (strLJJL == null && ((effect = aICreationTaskInfo.LJIIL) == null || (strLJJL = C418540GMn.LJIIJ(effect)) == null)) {
                        strLJJL = AIType.AIUGCLora.getValue();
                    }
                    final WaveNode.StartNodeCallback startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
                    AIGCTaskProcessor.LIZLLL(applicationContext, taskId, strLIZ, effectId2, aigcProcessResponse, z, strLJJL, false, null, false, new C0GF6() { // from class: X.0GEw
                        @Override // X.C0GF6
                        public final void LIZ() {
                        }

                        @Override // X.C0GF6
                        public final void LIZJ(AigcProcessRequest aigcProcessRequest) {
                        }

                        @Override // X.C0GF6
                        public final void LJ(AigcProcessResponse aigcProcessResponse2) {
                        }

                        @Override // X.C0GF6
                        public final void LJFF() {
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
                        @Override // X.C0GF6
                        public final void LIZLLL(int i, LocalAigcProcessResponse localAigcProcessResponse, Exception exc) {
                            int errorCode;
                            UploadTaskException uploadTaskException;
                            Map<AIGCResourceMapKey, List<LocalAigcResource>> downloadResourceMap;
                            C417920GKd.LJII("[processDownloadAndReview] onAllTaskResult");
                            if (i == 0 && localAigcProcessResponse != null && (downloadResourceMap = localAigcProcessResponse.getDownloadResourceMap()) != null && (!downloadResourceMap.isEmpty())) {
                                if (localAigcProcessResponse.getQueryResponse() == null) {
                                    localAigcProcessResponse.setQueryResponse(this.LIZ.b.LIZ);
                                }
                                C416560GEx c416560GEx = this.LIZ;
                                C0R93 c0r93 = startNodeCallback;
                                c416560GEx.c.LIZ.invoke(0, localAigcProcessResponse, null);
                                c0r93.LIZIZ(null, false);
                                return;
                            }
                            C416560GEx c416560GEx2 = this.LIZ;
                            C0R93 c0r932 = startNodeCallback;
                            Exception th = exc;
                            if (exc == null) {
                                th = new Throwable("[processDownloadAndReview] download error");
                            }
                            c416560GEx2.getClass();
                            if ((th instanceof UploadTaskException) && (uploadTaskException = (UploadTaskException) th) != null) {
                                errorCode = uploadTaskException.getErrorCode();
                            } else {
                                errorCode = -100005;
                            }
                            c0r932.LIZJ(errorCode, th);
                        }
                    });
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C416560GEx(Function2<? super String, ? super C0R93, Boolean> checkSkipNode, C416540GEv input, C409580Fuz output) {
        Intrinsics.checkNotNullParameter(checkSkipNode, "checkSkipNode");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        this.a = checkSkipNode;
        this.b = input;
        this.c = output;
        this.d = "AIGCDownloadTask";
    }
}
