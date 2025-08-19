package Y;

import X.C0GFA;
import X.C1351240l9r;
import X.C1776240wDL;
import X.C536580KuL;
import X.C702680RaZ;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECommerceLogUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.ss.android.agilelogger.utils.FormatUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aigc.LoraPortraitCallback;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.miniapp_api.depend.IVideoEditorDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMergeMiniGameVideoEditorDepend;
import com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mob;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import com.ss.android.ugc.dynamic.ui.DynamicRecordPermissionActivity;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class AObjectS303S0100000_12 implements Function1 {
    public final int $t;
    public Object l0;

    public static final Object invoke$18(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        return ((AvatarPresenter) aObjectS303S0100000_12.l0).lambda$startChangeAvatarWithCameraOpt$0((C536580KuL) obj);
    }

    public static final Object invoke$7(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        return H5UploadFileMethod.lambda$startGalleryActivityReal$3((EventMapBuilder) aObjectS303S0100000_12.l0, obj);
    }

    public static final Object invoke$8(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        return H5UploadFileMethod.lambda$startGalleryActivityReal$4((EventMapBuilder) aObjectS303S0100000_12.l0, (Throwable) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            default:
                return null;
        }
    }

    public AObjectS303S0100000_12(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$25(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        ((DynamicRecordPermissionActivity) aObjectS303S0100000_12.l0).w4((List) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$12(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aObjectS303S0100000_12.l0;
        eventMapBuilder.appendParam("result", "success");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_album", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.media.MiniAppMediaHelper", "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.media.MiniAppMediaHelper", "lambda$startGalleryActivityReal$3", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;Ljava/lang/Object;)Lkotlin/Unit;", ProfileManager.VERSION);
        return null;
    }

    public static final Object invoke$14(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aObjectS303S0100000_12.l0;
        eventMapBuilder.appendParam("result", "success");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_album", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.media.MiniAppMediaHelper", "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.media.MiniAppMediaHelper", "lambda$startGalleryActivityReal$6", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;Ljava/lang/Object;)Lkotlin/Unit;", ProfileManager.VERSION);
        return null;
    }

    public static final Object invoke$16(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        IVideoEditorDepend.IVideoEditorCreator iVideoEditorCreator = (IVideoEditorDepend.IVideoEditorCreator) aObjectS303S0100000_12.l0;
        if (iVideoEditorCreator != null) {
            iVideoEditorCreator.onEditorCreated(IExternalService.Companion.isInjected());
            return null;
        }
        return null;
    }

    public static final Object invoke$17(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        IMergeMiniGameVideoEditorDepend.IMiniGameVideoEditorCreator iMiniGameVideoEditorCreator = (IMergeMiniGameVideoEditorDepend.IMiniGameVideoEditorCreator) aObjectS303S0100000_12.l0;
        if (iMiniGameVideoEditorCreator != null) {
            iMiniGameVideoEditorCreator.onEditorCreated(IExternalService.Companion.isInjected());
            return null;
        }
        return null;
    }

    public static final Object invoke$19(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        final HeaderDetailActivity headerDetailActivity = (HeaderDetailActivity) aObjectS303S0100000_12.l0;
        headerDetailActivity.getClass();
        headerDetailActivity.P0 = ((IExternalService) obj).aiCreationService().loadLoraPortraitData("prop_detail", new LoraPortraitCallback() { // from class: X.1D8H
            @Override // com.ss.android.ugc.aweme.aigc.LoraPortraitCallback
            public final void LIZ(AiProfileModelResponse aiProfileModelResponse) {
                headerDetailActivity.V0 = aiProfileModelResponse;
            }

            @Override // com.ss.android.ugc.aweme.aigc.LoraPortraitCallback
            public final void onGetLoraPortraitFailed(AiProfileModelResponse aiProfileModelResponse) {
                headerDetailActivity.V0 = aiProfileModelResponse;
            }

            @Override // com.ss.android.ugc.aweme.aigc.LoraPortraitCallback
            public final void onGetLoraPortraitSuccess(AiProfileModelResponse aiProfileModelResponse) {
                C0M4X c0m4x;
                headerDetailActivity.V0 = aiProfileModelResponse;
                AiPortraitModelStruct model = aiProfileModelResponse.getModel();
                if (model != null && model.getCover() != null && model.getCover().getUrlList() != null && (c0m4x = headerDetailActivity.g1) != null) {
                    c0m4x.LIZIZ(model.getCover().getUrlList());
                }
            }
        });
        return null;
    }

    public static final Object invoke$2(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aObjectS303S0100000_12.l0;
        eventMapBuilder.appendParam("result", "success");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_album", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadMultiFileAbility", "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadMultiFileAbility", "lambda$startGalleryActivityReal$3", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;Ljava/lang/Object;)Lkotlin/Unit;", ProfileManager.VERSION);
        return null;
    }

    public static final Object invoke$20(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        final HeaderDetailActivity headerDetailActivity = (HeaderDetailActivity) aObjectS303S0100000_12.l0;
        headerDetailActivity.getClass();
        ((IExternalService) ((LoadPluginScope) obj).getService(IExternalService.class)).asyncService("profile_photo", new SimpleServiceLoadCallback() { // from class: X.0JZ0
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j) {
                asyncAVService.uiService().storyService().prefetchFont(headerDetailActivity);
            }
        });
        return null;
    }

    public static final Object invoke$22(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aObjectS303S0100000_12.l0;
        eventMapBuilder.appendParam("result", "success");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_album", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.HeadUploadHelper", "com.ss.android.ugc.aweme.profile.util.HeadUploadHelper", "lambda$loadPlugin$16", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;Ljava/lang/Object;)Lkotlin/Unit;", ProfileManager.VERSION);
        return null;
    }

    public static final Object invoke$24(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        PublishVideoJumpActivity publishVideoJumpActivity = (PublishVideoJumpActivity) aObjectS303S0100000_12.l0;
        publishVideoJumpActivity.getClass();
        ((IExternalService) obj).downloadVideoService().cancelDownload(publishVideoJumpActivity.I);
        return Unit.INSTANCE;
    }

    public static final Object invoke$27(AObjectS303S0100000_12 aObjectS303S0100000_12, Object it) {
        Function1 function1 = (Function1) aObjectS303S0100000_12.l0;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((Boolean) function1.invoke(it)).booleanValue());
    }

    public static final Object invoke$28(AObjectS303S0100000_12 aObjectS303S0100000_12, Object it) {
        Function1 function1 = (Function1) aObjectS303S0100000_12.l0;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(((Boolean) function1.invoke(it)).booleanValue());
    }

    public static final Object invoke$29(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        ((IExternalService) obj).abilityService().veSdkService().transfCloudControlCommand(ApplicationHolder.getApplication(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aObjectS303S0100000_12.l0));
        return null;
    }

    public static final Object invoke$4(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        C1351240l9r c1351240l9r = (C1351240l9r) aObjectS303S0100000_12.l0;
        Mob mob = (Mob) obj;
        mob.setShootEnterFrom(c1351240l9r.q.getEventType());
        mob.setEnterFrom(c1351240l9r.q.getEventType());
        mob.setShootWay("video_detail");
        return null;
    }

    public static final Object invoke$5(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aObjectS303S0100000_12.l0;
        eventMapBuilder.appendParam("result", "success");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_album", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethodForBullet", "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethodForBullet", "lambda$startGalleryActivityReal$3", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;Ljava/lang/Object;)Lkotlin/Unit;", ProfileManager.VERSION);
        return null;
    }

    public static final Object invoke$9(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aObjectS303S0100000_12.l0;
        eventMapBuilder.appendParam("result", "success");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_album", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.fe.method.LynxUploadFileMethod", "com.ss.android.ugc.aweme.fe.method.LynxUploadFileMethod", "lambda$startGalleryActivityReal$2", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;Ljava/lang/Object;)Lkotlin/Unit;", ProfileManager.VERSION);
        return null;
    }

    public static final Object invoke$10(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aObjectS303S0100000_12.l0;
        eventMapBuilder.appendParam("result", "fail");
        eventMapBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, FormatUtils.format(FormatUtils.TYPE.STACKTRACE, ((Throwable) obj).getStackTrace()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_album", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.fe.method.LynxUploadFileMethod", "com.ss.android.ugc.aweme.fe.method.LynxUploadFileMethod", "lambda$startGalleryActivityReal$3", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;Ljava/lang/Throwable;)Lkotlin/Unit;", ProfileManager.VERSION);
        return null;
    }

    public static final Object invoke$11(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        String p1 = (String) obj;
        Intrinsics.checkNotNullParameter(p1, "p1");
        boolean zContains = ((Set) aObjectS303S0100000_12.l0).contains(p1);
        C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[queryUpload] asset:");
        sb.append(p1);
        sb.append(" hasUpload:");
        sb.append(zContains);
        StringBuilderCache.release(sb);
        c1776240wDL.LIZLLL("ILAServerAggregateTask");
        return Boolean.valueOf(zContains);
    }

    public static final Object invoke$13(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aObjectS303S0100000_12.l0;
        eventMapBuilder.appendParam("result", "fail");
        eventMapBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, FormatUtils.format(FormatUtils.TYPE.STACKTRACE, ((Throwable) obj).getStackTrace()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_album", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.media.MiniAppMediaHelper", "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.media.MiniAppMediaHelper", "lambda$startGalleryActivityReal$4", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;Ljava/lang/Throwable;)Lkotlin/Unit;", ProfileManager.VERSION);
        return null;
    }

    public static final Object invoke$15(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aObjectS303S0100000_12.l0;
        eventMapBuilder.appendParam("result", "fail");
        eventMapBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, FormatUtils.format(FormatUtils.TYPE.STACKTRACE, ((Throwable) obj).getStackTrace()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_album", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.media.MiniAppMediaHelper", "com.ss.android.ugc.aweme.miniapp_impl.dependImpl.media.MiniAppMediaHelper", "lambda$startGalleryActivityReal$7", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;Ljava/lang/Throwable;)Lkotlin/Unit;", ProfileManager.VERSION);
        return null;
    }

    public static final Object invoke$21(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        final HeaderDetailActivity headerDetailActivity = (HeaderDetailActivity) aObjectS303S0100000_12.l0;
        IExternalService iExternalService = (IExternalService) obj;
        headerDetailActivity.getClass();
        if (IExternalService.Companion.getOrDefault().abTestService().isSupportMultiLoraPortraitManager()) {
            headerDetailActivity.H0 = iExternalService.aiCreationService().loadLoraMultiPortraitDataList("prop_detail", new C0GFA() { // from class: X.1D8F
                @Override // X.C0GFA
                public final void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse) {
                }

                @Override // X.C0GFA
                public final void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse) {
                    headerDetailActivity.b1 = aiPortraitModelListResponse;
                }

                @Override // X.C0GFA
                public final void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse aiPortraitModelListResponse) {
                    headerDetailActivity.b1 = aiPortraitModelListResponse;
                }

                @Override // X.C0GFA
                public final void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse) {
                    AiPortraitModelStruct model;
                    C0M4X c0m4x;
                    headerDetailActivity.V0 = aiProfileModelResponse;
                    if (aiProfileModelResponse != null && aiProfileModelResponse.getModel() != null && aiProfileModelResponse.getModel().getTaskStatus().intValue() == 2 && (model = aiProfileModelResponse.getModel()) != null && model.getCover() != null && model.getCover().getUrlList() != null && (c0m4x = headerDetailActivity.g1) != null) {
                        c0m4x.LIZIZ(model.getCover().getUrlList());
                    }
                }
            });
            return null;
        }
        return null;
    }

    public static final Object invoke$23(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aObjectS303S0100000_12.l0;
        eventMapBuilder.appendParam("result", "fail");
        eventMapBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, FormatUtils.format(FormatUtils.TYPE.STACKTRACE, ((Throwable) obj).getStackTrace()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_album", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.HeadUploadHelper", "com.ss.android.ugc.aweme.profile.util.HeadUploadHelper", "lambda$loadPlugin$17", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;Ljava/lang/Throwable;)Lkotlin/Unit;", ProfileManager.VERSION);
        return null;
    }

    public static final Object invoke$26(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        Intent intent = (Intent) aObjectS303S0100000_12.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("activity_id", intent.getStringExtra("dynamic_activity_id"));
        EditReportModel editReportModelLIZIZ = C702680RaZ.LIZIZ(intent);
        eventMapBuilder.appendParam("shoot_way", editReportModelLIZIZ.getShootWay());
        eventMapBuilder.appendParam("enter_from", editReportModelLIZIZ.getEnterFrom());
        eventMapBuilder.appendParam("poi_id", intent.getStringExtra("poi_id"));
        eventMapBuilder.appendParam("activity_anchor_itemid", intent.getStringExtra("activity_anchor_itemid"));
        return null;
    }

    public static final Object invoke$6(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aObjectS303S0100000_12.l0;
        eventMapBuilder.appendParam("result", "fail");
        eventMapBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, FormatUtils.format(FormatUtils.TYPE.STACKTRACE, ((Throwable) obj).getStackTrace()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_album", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethodForBullet", "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethodForBullet", "lambda$startGalleryActivityReal$4", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;Ljava/lang/Throwable;)Lkotlin/Unit;", ProfileManager.VERSION);
        return null;
    }

    public static final Object invoke$3(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aObjectS303S0100000_12.l0;
        Throwable th = (Throwable) obj;
        eventMapBuilder.appendParam("result", "fail");
        eventMapBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, FormatUtils.format(FormatUtils.TYPE.STACKTRACE, th.getStackTrace()));
        ECommerceLogUtil eCommerceLogUtil = ECommerceLogUtil.INSTANCE;
        String str = "startGalleryActivityReal() result fail" + th.getStackTrace();
        eCommerceLogUtil.getClass();
        ECommerceLogUtil.LIZIZ(str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_album", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadMultiFileAbility", "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadMultiFileAbility", "lambda$startGalleryActivityReal$4", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;Ljava/lang/Throwable;)Lkotlin/Unit;", ProfileManager.VERSION);
        return null;
    }

    public static final Object invoke$0(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        Runnable runnable = (Runnable) aObjectS303S0100000_12.l0;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (((Boolean) obj).booleanValue() && currentActivity != null) {
            String nickname = AccountProxyService.userService().getCurUser().getNickname();
            if (TextUtils.isEmpty(nickname)) {
                JsonElement jsonElement = (JsonElement) GsonProtectorUtils.fromJson(new Gson(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("hts_simple_user", 1).getString(AccountProxyService.userService().getCurUserId(), ""), JsonElement.class);
                if (jsonElement.isJsonObject()) {
                    nickname = jsonElement.getAsJsonObject().get("name").getAsString();
                }
            }
            DmtDialog.Builder builder = new DmtDialog.Builder(currentActivity);
            builder.setTitle(R.string.__res_0x7f1108a9);
            builder.setMessage(currentActivity.getString(R.string.__res_0x7f1108a8, nickname));
            builder.setNegativeButton(R.string.__res_0x7f1108a7, new ACListenerS540S0100000_12(runnable, 1));
            builder.setPositiveButton(R.string.__res_0x7f110dd2, new ACListenerS546S0100000_19(currentActivity, 12));
            builder.create().showDmtDialog().setCanceledOnTouchOutside(false);
            return null;
        }
        runnable.run();
        return null;
    }

    public static final Object invoke$1(AObjectS303S0100000_12 aObjectS303S0100000_12, Object obj) {
        Runnable runnable = (Runnable) aObjectS303S0100000_12.l0;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (((Boolean) obj).booleanValue() && currentActivity != null) {
            String nickname = AccountProxyService.userService().getCurUser().getNickname();
            if (TextUtils.isEmpty(nickname)) {
                JsonElement jsonElement = (JsonElement) GsonProtectorUtils.fromJson(new Gson(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("hts_simple_user", 1).getString(AccountProxyService.userService().getCurUserId(), ""), JsonElement.class);
                if (jsonElement.isJsonObject()) {
                    nickname = jsonElement.getAsJsonObject().get("name").getAsString();
                }
            }
            DmtDialog.Builder builder = new DmtDialog.Builder(currentActivity);
            builder.setTitle(R.string.__res_0x7f1108a9);
            builder.setMessage(currentActivity.getString(R.string.__res_0x7f1108a8, nickname));
            builder.setNegativeButton(R.string.__res_0x7f1108a7, new ACListenerS540S0100000_12(runnable, 2));
            builder.setPositiveButton(R.string.__res_0x7f110dd2, new ACListenerS546S0100000_19(currentActivity, 13));
            builder.create().showDmtDialog().setCanceledOnTouchOutside(false);
            return null;
        }
        runnable.run();
        return null;
    }
}
