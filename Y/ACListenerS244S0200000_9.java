package Y;

import X.C0B8V;
import X.C0TQ4;
import X.C423290Gc0;
import X.C426640GhP;
import X.C432640Gr5;
import X.InterfaceC21600519Yq;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorEditActivity;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.ICoCreatorEditActivityLauncher$PageParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.util.CoCreateMob;
import com.ss.android.ugc.aweme.shortvideo.cocreate.util.CoCreatorUtil;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.RedPacketRestoreHandler;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.DraftBoxFragment;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import io.reactivex.SingleEmitter;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS2S3000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ACListenerS244S0200000_9 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS244S0200000_9(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onClick$5(ACListenerS244S0200000_9 aCListenerS244S0200000_9, DialogInterface dialogInterface, int i) {
        ((DraftBoxFragment) aCListenerS244S0200000_9.l0).zV((C0B8V) aCListenerS244S0200000_9.l1);
    }

    public static final void onClick$6(ACListenerS244S0200000_9 aCListenerS244S0200000_9, DialogInterface dialogInterface, int i) {
        ((DraftBoxFragment) aCListenerS244S0200000_9.l0).zV((C0B8V) aCListenerS244S0200000_9.l1);
    }

    public static final void onClick$7(ACListenerS244S0200000_9 aCListenerS244S0200000_9, DialogInterface dialogInterface, int i) {
        ((DraftBoxFragment) aCListenerS244S0200000_9.l0).zV((C0B8V) aCListenerS244S0200000_9.l1);
    }

    public static final void onClick$8(ACListenerS244S0200000_9 aCListenerS244S0200000_9, DialogInterface dialogInterface, int i) {
        ((C426640GhP) aCListenerS244S0200000_9.l0).LLLLLJLJLL((AwemeDraft) aCListenerS244S0200000_9.l1, dialogInterface);
    }

    public static final void onClick$9(ACListenerS244S0200000_9 aCListenerS244S0200000_9, DialogInterface dialogInterface, int i) {
        ((C426640GhP) aCListenerS244S0200000_9.l0).LLLLLJLJLL((AwemeDraft) aCListenerS244S0200000_9.l1, dialogInterface);
    }

    public static final void onClick$2(ACListenerS244S0200000_9 aCListenerS244S0200000_9, DialogInterface dialogInterface, int i) {
        Keva keva = C432640Gr5.LIZ;
        C432640Gr5.LIZ.storeBoolean(String.valueOf(((NewMvItem) aCListenerS244S0200000_9.l0).getId()), true);
        Function0 function0 = (Function0) aCListenerS244S0200000_9.l1;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$3(ACListenerS244S0200000_9 aCListenerS244S0200000_9, DialogInterface dialogInterface, int i) {
        RedPacketRestoreHandler redPacketRestoreHandler = (RedPacketRestoreHandler) aCListenerS244S0200000_9.l0;
        SingleEmitter singleEmitter = (SingleEmitter) aCListenerS244S0200000_9.l1;
        redPacketRestoreHandler.getClass();
        singleEmitter.onSuccess(C423290Gc0.LIZIZ(-800, false));
    }

    public static final void onClick$4(ACListenerS244S0200000_9 aCListenerS244S0200000_9, DialogInterface dialogInterface, int i) {
        ((RedPacketInfo) aCListenerS244S0200000_9.l0).setCouponId(null);
        ((RedPacketInfo) aCListenerS244S0200000_9.l0).setRedPacketId(null);
        ((RedPacketInfo) aCListenerS244S0200000_9.l0).setRedPacketOrderId(null);
        ((Function2) aCListenerS244S0200000_9.l1).invoke(null, Boolean.TRUE);
    }

    public static final void onClick$0(ACListenerS244S0200000_9 aCListenerS244S0200000_9, DialogInterface dialogInterface, int i) {
        C0TQ4.LIZ.LIZIZ((Context) aCListenerS244S0200000_9.l0, (AwemeDraft) aCListenerS244S0200000_9.l1, new DraftLoadFrom(14, true), null, null);
        String stickerId = null;
        InterfaceC21600519Yq aigcStickerMobService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcStickerService().getAigcStickerMobService();
        AIGCStickerModel aigcStickerModel = ((AwemeDraft) aCListenerS244S0200000_9.l1).LJJIJ().getAigcStickerModel();
        if (aigcStickerModel != null) {
            stickerId = aigcStickerModel.getStickerId();
        }
        aigcStickerMobService.LJFF("save_draft", stickerId);
    }

    public static final void onClick$10(ACListenerS244S0200000_9 aCListenerS244S0200000_9, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent = (UnifyAIGCEditTaskLogicComponent) aCListenerS244S0200000_9.l0;
        String cancelType = unifyAIGCEditTaskLogicComponent.n;
        String enterFrom = unifyAIGCEditTaskLogicComponent.getCreationData().getEditReportModel().getEnterFrom();
        Intrinsics.checkNotNullParameter(cancelType, "cancelType");
        CreativeMonitorExperiment.LJII("stay_ai_create_window_click", new ALambdaS2S3000000_9(cancelType, "finish_notice", enterFrom, 5));
        ((Function0) aCListenerS244S0200000_9.l1).invoke();
    }

    public static final void onClick$11(ACListenerS244S0200000_9 aCListenerS244S0200000_9, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent = (UnifyAIGCEditTaskLogicComponent) aCListenerS244S0200000_9.l0;
        String cancelType = unifyAIGCEditTaskLogicComponent.n;
        String enterFrom = unifyAIGCEditTaskLogicComponent.getCreationData().getEditReportModel().getEnterFrom();
        Intrinsics.checkNotNullParameter(cancelType, "cancelType");
        CreativeMonitorExperiment.LJII("stay_ai_create_window_click", new ALambdaS2S3000000_9(cancelType, "cancel", enterFrom, 5));
        ((Function0) aCListenerS244S0200000_9.l1).invoke();
    }

    public static final void onClick$1(ACListenerS244S0200000_9 aCListenerS244S0200000_9, DialogInterface dialogInterface, int i) {
        List<CoCreatorModel> coCreators;
        CoCreateMobParam mobParams;
        ICoCreatorEditActivityLauncher$PageParam iCoCreatorEditActivityLauncher$PageParamZ3 = ((CoCreatorEditActivity) aCListenerS244S0200000_9.l0).Z3();
        if (iCoCreatorEditActivityLauncher$PageParamZ3 != null && (mobParams = iCoCreatorEditActivityLauncher$PageParamZ3.getMobParams()) != null) {
            CoCreateMob.LIZJ(mobParams, "confirm");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finish, data changed, old list = ");
        ICoCreatorEditActivityLauncher$PageParam iCoCreatorEditActivityLauncher$PageParamZ32 = ((CoCreatorEditActivity) aCListenerS244S0200000_9.l0).Z3();
        if (iCoCreatorEditActivityLauncher$PageParamZ32 != null) {
            coCreators = iCoCreatorEditActivityLauncher$PageParamZ32.getCoCreators();
        } else {
            coCreators = null;
        }
        sb.append(CoCreatorUtil.LIZJ(coCreators));
        sb.append(", new list = ");
        sb.append(CoCreatorUtil.LIZJ((List) aCListenerS244S0200000_9.l1));
        CoCreatorUtil.LIZLLL(StringBuilderCache.release(sb));
        ((CoCreatorEditActivity) aCListenerS244S0200000_9.l0).setResult(0);
        ((CoCreatorEditActivity) aCListenerS244S0200000_9.l0).finish();
    }
}
