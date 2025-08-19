package Y;

import X.C0B8V;
import X.C1347300l3V;
import android.app.Activity;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment;
import java.util.Map;

/* loaded from: classes2.dex */
public class ACListenerS63S0400000_9 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$1(ACListenerS63S0400000_9 aCListenerS63S0400000_9, DialogInterface dialogInterface, int i) {
        C1347300l3V c1347300l3V = (C1347300l3V) aCListenerS63S0400000_9.l0;
        IExternalService iExternalService = (IExternalService) aCListenerS63S0400000_9.l1;
        final Activity activity = (Activity) aCListenerS63S0400000_9.l2;
        final AwemeDraft awemeDraft = (AwemeDraft) aCListenerS63S0400000_9.l3;
        c1347300l3V.getClass();
        iExternalService.asyncService(activity, "RecordParamMethod#checkDraft", new SimpleServiceLoadCallback() { // from class: X.0Gb5
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j) {
                asyncAVService.uiService().draftBoxService().enterEditDraftPage(activity, awemeDraft);
            }
        });
    }

    public static final void onClick$0(ACListenerS63S0400000_9 aCListenerS63S0400000_9, DialogInterface dialogInterface, int i) {
        IExternalService orNull;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        ((DraftBoxFragment) aCListenerS63S0400000_9.l0).vV((C0B8V) aCListenerS63S0400000_9.l1);
        if ((!((Map) aCListenerS63S0400000_9.l2).isEmpty()) && (orNull = IExternalService.Companion.getOrNull()) != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
            iAICreationQueueServiceAiCreationQueueService.cancelRunningTasks((Map) aCListenerS63S0400000_9.l2, (Map) aCListenerS63S0400000_9.l3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS63S0400000_9(Object obj, DraftBoxFragment draftBoxFragment, C0B8V c0b8v, Map<String, Integer> map, Map<String, String> map2) {
        this.$t = map2;
        this.l0 = obj;
        this.l1 = draftBoxFragment;
        this.l2 = c0b8v;
        this.l3 = map;
    }
}
