package Y;

import X.C0GHI;
import X.C0GKK;
import X.C0GQP;
import X.C1G59;
import X.C748050TFw;
import X.InterfaceC21600519Yq;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.aicreation.AICreationLoraEnterAlbumAction;
import com.ss.android.ugc.aweme.aicreation.lora.AiGenerationTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.ui.fragment.AVMediaChooseBaseFragment;
import com.ss.android.ugc.aweme.album.widget.AIGCPortraitTopBannerView;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.property.AICreationLoraUploadConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationLoraUploadResultActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitArchivesScene;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.utils.AIProfilePortraitMobUtils;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorEditActivity;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.ICoCreatorEditActivityLauncher$PageParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.util.CoCreateMob;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent;
import com.ss.android.ugc.aweme.tools.live.sticker.interceptor.StickerCheckStoragePermissionInterceptor;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.queue.AICreationLoraPreUpload;
import com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchHistoryOperation;
import com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchScene;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class ACListenerS538S0100000_9 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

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
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
            case 13:
                onClick$13(this, dialogInterface, i);
                break;
            case 14:
                onClick$14(this, dialogInterface, i);
                break;
            case 15:
                onClick$15(this, dialogInterface, i);
                break;
            case 16:
                onClick$16(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, dialogInterface, i);
                break;
            case 18:
                onClick$18(this, dialogInterface, i);
                break;
            case 19:
                onClick$19(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS538S0100000_9(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$2(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        ((AIGCPortraitTopBannerView) aCListenerS538S0100000_9.l0).LIZIZ();
    }

    public static final void onClick$12(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        Function0 function0 = (Function0) aCListenerS538S0100000_9.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$13(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        ((InfiniAILivePhotoComponent) aCListenerS538S0100000_9.l0).I0("[dealUpdateClips] click panel cancel");
    }

    public static final void onClick$14(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        CreativePermissionManager.LJJ(((StickerCheckStoragePermissionInterceptor) aCListenerS538S0100000_9.l0).LIZ, null);
    }

    public static final void onClick$16(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS538S0100000_9.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$17(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS538S0100000_9.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$18(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        DialogInterface.OnClickListener onClickListener = ((C0GKK) aCListenerS538S0100000_9.l0).LIZ.LJII;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$19(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        DialogInterface.OnClickListener onClickListener = ((C0GKK) aCListenerS538S0100000_9.l0).LIZ.LJ;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$7(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        ((CoCreatorEditActivity) ((Activity) aCListenerS538S0100000_9.l0)).finish();
    }

    public static final void onClick$0(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        if (((MvChoosePhotoScene) aCListenerS538S0100000_9.l0).getActivity() != null) {
            Activity activity = ((MvChoosePhotoScene) aCListenerS538S0100000_9.l0).getActivity();
            Intrinsics.checkNotNull(activity);
            CreativePermissionManager.LJJ(activity, "storage");
        }
    }

    public static final void onClick$1(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        if (((AVMediaChooseBaseFragment) aCListenerS538S0100000_9.l0).getActivity() != null) {
            FragmentActivity activity = ((AVMediaChooseBaseFragment) aCListenerS538S0100000_9.l0).getActivity();
            Intrinsics.checkNotNull(activity);
            CreativePermissionManager.LJJ(activity, "storage");
        }
    }

    public static final void onClick$8(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        CoCreateMobParam mobParams;
        ICoCreatorEditActivityLauncher$PageParam iCoCreatorEditActivityLauncher$PageParamZ3 = ((CoCreatorEditActivity) aCListenerS538S0100000_9.l0).Z3();
        if (iCoCreatorEditActivityLauncher$PageParamZ3 != null && (mobParams = iCoCreatorEditActivityLauncher$PageParamZ3.getMobParams()) != null) {
            CoCreateMob.LIZJ(mobParams, "cancel");
        }
    }

    public static final void onClick$9(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        ((Ref.ObjectRef) aCListenerS538S0100000_9.l0).element = "confirm";
        C748050TFw c748050TFw = C748050TFw.LIZ;
        C1G59.LIZJ(C0GHI.LIZIZ, "PublishKV clickNewCoCreateGuide");
        C748050TFw.LIZIZ.storeBoolean("SHOW_NEW_COCREATE_GUIDE_KEY", true);
    }

    public static final void onClick$10(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aCListenerS538S0100000_9.l0;
        if (vEVideoPublishEditActivity.r.getEditContextModel().getRecordMode() == 1) {
            VideoPublishEditModel model = vEVideoPublishEditActivity.r;
            Intrinsics.checkNotNullParameter(model, "model");
            CreativeMonitorExperiment.LJII("back_to_shoot_confirm", new ALambdaS893S0100000_9(model, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        }
    }

    public static final void onClick$11(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aCListenerS538S0100000_9.l0;
        if (vEVideoPublishEditActivity.r.getEditContextModel().getRecordMode() == 1) {
            VideoPublishEditModel model = vEVideoPublishEditActivity.r;
            Intrinsics.checkNotNullParameter(model, "model");
            CreativeMonitorExperiment.LJII("back_to_shoot_confirm", new ALambdaS893S0100000_9(model, 517));
        }
        vEVideoPublishEditActivity.setResult(-1, new Intent());
        vEVideoPublishEditActivity.E4(true);
    }

    public static final void onClick$15(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        String name;
        ((InspireSearchScene) aCListenerS538S0100000_9.l0).getUiActions().LIZJ.invoke(InspireSearchHistoryOperation.CLEAR, CollectionsKt__CollectionsKt.emptyList());
        ((InspireSearchScene) aCListenerS538S0100000_9.l0).LLL(false);
        InspireCategory inspireCategoryT71 = ((InspireSearchScene) aCListenerS538S0100000_9.l0).g.t71();
        if (inspireCategoryT71 == null || (name = inspireCategoryT71.getName()) == null) {
            name = "";
        }
        CreativeMonitorExperiment.LJII("clean_history_search_tag", new ALambdaS60S1000000_9(name, 62));
    }

    public static final void onClick$3(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        String stickerId = null;
        InterfaceC21600519Yq aigcStickerMobService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).aigcStickerService().getAigcStickerMobService();
        AIGCStickerModel aigcStickerModel = ((AwemeDraft) aCListenerS538S0100000_9.l0).LJJIJ().getAigcStickerModel();
        if (aigcStickerModel != null) {
            stickerId = aigcStickerModel.getStickerId();
        }
        aigcStickerMobService.LJFF("publish", stickerId);
    }

    public static final void onClick$6(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        boolean z;
        Integer taskStatusImpl = ((AigcGenerationStruct) aCListenerS538S0100000_9.l0).getTaskStatusImpl();
        int value = AiGenerationTaskStatusEnum.AiGenerationTaskStatusRunning.getValue();
        if (taskStatusImpl != null && taskStatusImpl.intValue() == value) {
            z = true;
        } else {
            z = false;
        }
        AIProfilePortraitMobUtils.LIZIZ(1, 1, ObjectExtKt.toInt(z), "click_delete_lora_ai_record_button");
        dialogInterface.dismiss();
    }

    public static final void onClick$4(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        ((AICreationLoraUploadResultActivity) aCListenerS538S0100000_9.l0).finish();
        if (Intrinsics.areEqual(((AICreationLoraUploadResultActivity) aCListenerS538S0100000_9.l0).f12244m, "shoot")) {
            AICreationLoraUploadResultActivity aICreationLoraUploadResultActivity = (AICreationLoraUploadResultActivity) aCListenerS538S0100000_9.l0;
            C0GQP.LIZ(aICreationLoraUploadResultActivity, aICreationLoraUploadResultActivity.n, aICreationLoraUploadResultActivity.o);
        } else if (Intrinsics.areEqual(((AICreationLoraUploadResultActivity) aCListenerS538S0100000_9.l0).f12244m, "upload")) {
            AICreationLoraUploadResultActivity aICreationLoraUploadResultActivity2 = (AICreationLoraUploadResultActivity) aCListenerS538S0100000_9.l0;
            String str = aICreationLoraUploadResultActivity2.j;
            Effect effect = aICreationLoraUploadResultActivity2.k;
            ShortVideoContext shortVideoContext = aICreationLoraUploadResultActivity2.i;
            String str2 = aICreationLoraUploadResultActivity2.l;
            int iLIZ = AICreationLoraUploadConfig.LIZ().LIZ();
            AICreationLoraUploadResultActivity aICreationLoraUploadResultActivity3 = (AICreationLoraUploadResultActivity) aCListenerS538S0100000_9.l0;
            new AICreationLoraEnterAlbumAction(aICreationLoraUploadResultActivity2, str, effect, shortVideoContext, str2, null, 1, iLIZ, false, aICreationLoraUploadResultActivity3.n, aICreationLoraUploadResultActivity3.o, null, MessageConstant.CommandId.COMMAND_NOTIFICATION_ADVANCE).LIZ();
        }
        AICreationLoraPreUpload.LIZ.getClass();
        AICreationLoraPreUpload.LIZIZ();
    }

    public static final void onClick$5(ACListenerS538S0100000_9 aCListenerS538S0100000_9, DialogInterface dialogInterface, int i) {
        String str;
        if (((AIProfilePortraitArchivesScene) aCListenerS538S0100000_9.l0).getUiStates().getState().LJI) {
            str = "click_delete_ai_record_button";
        } else {
            str = "click_delete_lora_ai_record_button";
        }
        int size = ((ArrayList) ((AIProfilePortraitArchivesScene) aCListenerS538S0100000_9.l0).LLJJIJIL().LLLLLJIL()).size();
        List<AigcGenerationStruct> listLLLLLJIL = ((AIProfilePortraitArchivesScene) aCListenerS538S0100000_9.l0).LLJJIJIL().LLLLLJIL();
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLLLLLJIL).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Integer taskStatusImpl = ((AigcGenerationStruct) next).getTaskStatusImpl();
            int value = AiGenerationTaskStatusEnum.AiGenerationTaskStatusRunning.getValue();
            if (taskStatusImpl != null && taskStatusImpl.intValue() == value) {
                arrayList.add(next);
            }
        }
        AIProfilePortraitMobUtils.LIZIZ(1, size, arrayList.size(), str);
        dialogInterface.dismiss();
    }
}
