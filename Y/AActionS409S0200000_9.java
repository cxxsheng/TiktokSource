package Y;

import X.C426640GhP;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import io.reactivex.functions.Action;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public class AActionS409S0200000_9 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public static final void run$0(AActionS409S0200000_9 aActionS409S0200000_9) {
        C426640GhP c426640GhP = (C426640GhP) aActionS409S0200000_9.l0;
        AwemeDraft awemeDraft = (AwemeDraft) aActionS409S0200000_9.l1;
        c426640GhP.getClass();
        C426640GhP.LLLLLILLIL(awemeDraft);
    }

    public static final void run$2(AActionS409S0200000_9 aActionS409S0200000_9) {
        Continuation continuation = (Continuation) aActionS409S0200000_9.l0;
        AwemeDraft awemeDraft = (AwemeDraft) aActionS409S0200000_9.l1;
        Result.m1866constructorimpl(awemeDraft);
        continuation.resumeWith(awemeDraft);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008d A[PHI: r1
      0x008d: PHI (r1v6 java.util.List<java.lang.Integer>) = (r1v3 java.util.List<java.lang.Integer>), (r1v7 java.util.List<java.lang.Integer>) binds: [B:25:0x008b, B:23:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099 A[PHI: r1
      0x0099: PHI (r1v4 java.util.List<java.lang.Integer>) = 
      (r1v3 java.util.List<java.lang.Integer>)
      (r1v6 java.util.List<java.lang.Integer>)
      (r1v6 java.util.List<java.lang.Integer>)
     binds: [B:25:0x008b, B:27:0x0091, B:29:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$1(Y.AActionS409S0200000_9 r5) {
        /*
            java.lang.Object r3 = r5.l0
            X.0GhP r3 = (X.C426640GhP) r3
            java.lang.Object r2 = r5.l1
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r2 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r2
            r3.LLLLLJIL(r2)
            com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld r0 = com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld.LIZ
            com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher r1 = r0.getDataWatcher()
            r5 = 1
            com.ss.android.ugc.aweme.draft.model.AwemeDraft[] r0 = new com.ss.android.ugc.aweme.draft.model.AwemeDraft[r5]
            r4 = 0
            r0[r4] = r2
            java.util.List r0 = java.util.Arrays.asList(r0)
            r1.notifyDraftDelete(r0, r4)
            Y.AObjectS186S0200000_9 r1 = new Y.AObjectS186S0200000_9
            r0 = 1
            r1.<init>(r2, r3, r0)
            java.lang.String r0 = "delete_drafts"
            com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment.LJII(r0, r1)
            java.lang.String r0 = "selectedDraft"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = r0.getOrNull()
            if (r0 == 0) goto La0
            com.ss.android.ugc.aweme.aicreation.IAICreationQueueService r3 = r0.aiCreationQueueService()
            if (r3 == 0) goto La0
            boolean r1 = r2 instanceof com.ss.android.ugc.aweme.draft.model.AwemeDraft
            r0 = 0
            if (r1 == 0) goto L42
            r0 = r2
        L42:
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r3.getAICreationModel(r0)
            if (r0 == 0) goto La1
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo r0 = r0.getAiCreationQueueInfo()
            if (r0 == 0) goto La1
            int r0 = r0.getStatus()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto La1
            int r0 = r1.intValue()
            if (r0 == r5) goto L67
            int r1 = r1.intValue()
            r0 = -1
            if (r1 != r0) goto La1
            r4 = 1
            r5 = 0
        L67:
            java.lang.String r0 = r2.LIZIZ()
            com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo r2 = r3.getAICreationTaskInfoByDraftId(r0)
            if (r2 == 0) goto L87
            int r0 = r2.getAigcType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = com.ss.android.ugc.aweme.aicreation.IAICreationQueueServiceKt.getAITypeScene(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r0)
            if (r1 != 0) goto L8d
        L87:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            if (r2 == 0) goto L99
        L8d:
            java.lang.String r0 = r2.getEffectId()
            if (r0 == 0) goto L99
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            if (r0 != 0) goto L9d
        L99:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L9d:
            r3.mobDeleteTask(r5, r4, r1, r0)
        La0:
            return
        La1:
            r5 = 0
            goto L67
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AActionS409S0200000_9.run$1(Y.AActionS409S0200000_9):void");
    }

    public AActionS409S0200000_9(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
