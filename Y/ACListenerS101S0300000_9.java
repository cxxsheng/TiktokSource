package Y;

import X.C0B8V;
import X.C0GQV;
import X.C0GQX;
import X.C1DRD;
import X.C2268221DjV;
import X.C426640GhP;
import X.C426770Ghc;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.poi.rate.ui.PoiRateDialog;
import com.ss.android.ugc.aweme.port.in.common.model.AigcInspirationStruct;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.RedPacketRestoreHandler;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment;
import io.reactivex.SingleEmitter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ACListenerS101S0300000_9 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS101S0300000_9 aCListenerS101S0300000_9, DialogInterface dialogInterface, int i) {
        final Context context = (Context) aCListenerS101S0300000_9.l0;
        if (context == null) {
            return;
        }
        IExternalService iExternalService = (IExternalService) aCListenerS101S0300000_9.l1;
        final AwemeDraft awemeDraft = (AwemeDraft) aCListenerS101S0300000_9.l2;
        iExternalService.asyncService(context, "RecordParamMethod#checkDraft", new SimpleServiceLoadCallback() { // from class: X.0Gb6
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                service.uiService().draftBoxService().enterEditDraftPage(context, awemeDraft);
            }
        });
    }

    public static final void onClick$1(ACListenerS101S0300000_9 aCListenerS101S0300000_9, DialogInterface dialogInterface, int i) {
        IExternalService iExternalService = (IExternalService) aCListenerS101S0300000_9.l0;
        Context mContext = ((PoiRateDialog) aCListenerS101S0300000_9.l1).getMContext();
        final PoiRateDialog poiRateDialog = (PoiRateDialog) aCListenerS101S0300000_9.l1;
        final AwemeDraft awemeDraft = (AwemeDraft) aCListenerS101S0300000_9.l2;
        iExternalService.asyncService(mContext, "PoiRateDialog#checkDraft", new SimpleServiceLoadCallback() { // from class: X.0Gb7
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                service.uiService().draftBoxService().enterEditDraftPage(poiRateDialog.getMContext(), awemeDraft);
            }
        });
    }

    public static final void onClick$4(ACListenerS101S0300000_9 aCListenerS101S0300000_9, DialogInterface dialogInterface, int i) {
        RedPacketInfo redPacketInfoLJLLILLLL = ((AwemeDraft) aCListenerS101S0300000_9.l0).LJLLILLLL();
        if (redPacketInfoLJLLILLLL != null) {
            redPacketInfoLJLLILLLL.setRedPacketId(null);
        }
        ((RedPacketRestoreHandler) aCListenerS101S0300000_9.l1).LJI((AwemeDraft) aCListenerS101S0300000_9.l0, (SingleEmitter) aCListenerS101S0300000_9.l2);
    }

    public static final void onClick$5(ACListenerS101S0300000_9 aCListenerS101S0300000_9, DialogInterface dialogInterface, int i) {
        ((AwemeDraft) aCListenerS101S0300000_9.l0).LLLLLZIL(null);
        ((RedPacketRestoreHandler) aCListenerS101S0300000_9.l1).LJI((AwemeDraft) aCListenerS101S0300000_9.l0, (SingleEmitter) aCListenerS101S0300000_9.l2);
    }

    public static final void onClick$3(ACListenerS101S0300000_9 aCListenerS101S0300000_9, DialogInterface dialogInterface, int i) {
        RedPacketInfo redPacketInfoLJLLILLLL = ((AwemeDraft) aCListenerS101S0300000_9.l0).LJLLILLLL();
        if (redPacketInfoLJLLILLLL != null) {
            redPacketInfoLJLLILLLL.setRedPacketOrderId(null);
        }
        RedPacketInfo redPacketInfoLJLLILLLL2 = ((AwemeDraft) aCListenerS101S0300000_9.l0).LJLLILLLL();
        if (redPacketInfoLJLLILLLL2 != null) {
            redPacketInfoLJLLILLLL2.setRedPacketId(null);
        }
        ((RedPacketRestoreHandler) aCListenerS101S0300000_9.l1).LJI((AwemeDraft) aCListenerS101S0300000_9.l0, (SingleEmitter) aCListenerS101S0300000_9.l2);
    }

    public static final void onClick$6(ACListenerS101S0300000_9 aCListenerS101S0300000_9, DialogInterface dialogInterface, int i) {
        IExternalService orNull;
        IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
        ((DraftBoxFragment) aCListenerS101S0300000_9.l0).vV((C0B8V) aCListenerS101S0300000_9.l1);
        if ((!((Map) aCListenerS101S0300000_9.l2).isEmpty()) && (orNull = IExternalService.Companion.getOrNull()) != null && (iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService()) != null) {
            iAICreationQueueServiceAiCreationQueueService.cancelRunningTasks((Map) aCListenerS101S0300000_9.l2, null);
        }
    }

    public static final void onClick$2(ACListenerS101S0300000_9 aCListenerS101S0300000_9, DialogInterface dialogInterface, int i) {
        if (((DuxCheckBox) aCListenerS101S0300000_9.l0).isChecked()) {
            Keva keva = C0GQX.LIZ;
            String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
            Keva keva2 = C0GQX.LIZ;
            if (keva2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inspiration_recommend_agreement");
                sb.append(currentUserID);
                keva2.storeBoolean(StringBuilderCache.release(sb), true);
            }
        }
        dialogInterface.dismiss();
        ((AIGCUgcFusionToolsUIComponent) aCListenerS101S0300000_9.l1).f12237t.set((AigcInspirationStruct) aCListenerS101S0300000_9.l2);
        C0GQV c0gqvU0 = ((AIGCUgcFusionToolsUIComponent) aCListenerS101S0300000_9.l1).u0();
        AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent = (AIGCUgcFusionToolsUIComponent) aCListenerS101S0300000_9.l1;
        AigcInspirationStruct aigcInspirationStruct = (AigcInspirationStruct) aCListenerS101S0300000_9.l2;
        aIGCUgcFusionToolsUIComponent.getClass();
        c0gqvU0.Ik0(AIGCUgcFusionToolsUIComponent.Z0(aigcInspirationStruct));
    }

    public static final void onClick$7(ACListenerS101S0300000_9 aCListenerS101S0300000_9, DialogInterface dialogInterface, int i) {
        RedPacketInfo redPacketInfoLJLLILLLL;
        C426640GhP c426640GhP = (C426640GhP) aCListenerS101S0300000_9.l0;
        AwemeDraft awemeDraft = (AwemeDraft) aCListenerS101S0300000_9.l1;
        View view = (View) aCListenerS101S0300000_9.l2;
        c426640GhP.getClass();
        RedPacketInfo redPacketInfoLJLLILLLL2 = awemeDraft.LJLLILLLL();
        boolean z = false;
        if (redPacketInfoLJLLILLLL2 != null && (redPacketInfoLJLLILLLL = awemeDraft.LJLLILLLL()) != null && redPacketInfoLJLLILLLL.isSimpleRp() && (!TextUtils.isEmpty(redPacketInfoLJLLILLLL2.getCouponId()) || !TextUtils.isEmpty(redPacketInfoLJLLILLLL2.getRedPacketId()))) {
            z = true;
        }
        if (z) {
            Context context = view.getContext();
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZIZ = view.getContext().getResources().getString(R.string.__res_0x7f1138c8);
            c1drd.LIZ.LIZ = C426770Ghc.LIZ(R.string.__res_0x7f112336);
            c1drd.LIZ(view.getContext().getResources().getString(R.string.__res_0x7f112664), null);
            c1drd.LIZIZ(view.getContext().getResources().getString(R.string.__res_0x7f112663), new ACListenerS244S0200000_9(c426640GhP, awemeDraft, 8));
            CreativeStyleDialogFactory.LIZ(context, 1502, c1drd).show();
        } else {
            Context context2 = view.getContext();
            C1DRD c1drd2 = new C1DRD();
            c1drd2.LIZ.LIZ = view.getContext().getResources().getQuantityString(R.plurals.__res_0x7f100006, 1);
            c1drd2.LIZ(view.getContext().getResources().getString(R.string.__res_0x7f112664), null);
            c1drd2.LIZIZ(view.getContext().getResources().getString(R.string.__res_0x7f112663), new ACListenerS244S0200000_9(c426640GhP, awemeDraft, 9));
            CreativeStyleDialogFactory.LIZ(context2, 1502, c1drd2).show();
        }
        dialogInterface.dismiss();
    }

    public ACListenerS101S0300000_9(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
