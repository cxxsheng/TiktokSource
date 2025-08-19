package X;

import X.C0RSM;
import X.C1339120kqJ;
import X.C1391640mD1;
import X.C1391680mD5;
import X.C1392060mDh;
import X.C1392110mDm;
import X.C1392210mDw;
import X.C1762050vqS;
import X.C690830QwY;
import X.C698360RKt;
import X.C699800RQh;
import X.C700880RUl;
import X.C705540RfB;
import X.InterfaceC1764460vuL;
import Y.ACListenerS261S0000000_16;
import Y.ACallableS0S1210000_16;
import Y.ACallableS0S1400000_16;
import Y.ACallableS0S2411000_16;
import Y.ACallableS112S0200000_16;
import Y.ACallableS6S1000000_16;
import Y.AContinuationS28S0210000_16;
import Y.AContinuationS661S0100000_9;
import Y.AContinuationS665S0100000_16;
import Y.AObjectS110S0000000_16;
import Y.AObjectS188S0200000_16;
import Y.AObjectS25S0000000_16;
import Y.AObjectS287S0000000_16;
import Y.AObjectS307S0100000_16;
import Y.AObjectS59S1100000_16;
import Y.AObjectS64S1200000_16;
import Y.AObjectS79S1200000_16;
import Y.ARunnableS153S0200000_16;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.creativex.camerakit.camera.recorder.VERecordPreInitManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.common.base.Stopwatch;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.ugc.asve.constant.AS_CAMERA_LENS_FACING;
import com.ss.android.ugc.asve.constant.AS_CAMERA_OPTION_FLAG;
import com.ss.android.ugc.asve.context.IASCameraContext;
import com.ss.android.ugc.asve.recorder.effect.composer.VERecorderComposer;
import com.ss.android.ugc.aweme.PreloadVESoImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.api.FetchDataState;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.property.BeautyMemoryPreloadConfig;
import com.ss.android.ugc.aweme.property.EnableDelayOldRecordPrefTask;
import com.ss.android.ugc.aweme.property.EnableInitCameraEarly;
import com.ss.android.ugc.aweme.property.EnableInitCameraEarlyBackground;
import com.ss.android.ugc.aweme.property.EnableRecordEffectIconOpti;
import com.ss.android.ugc.aweme.property.MoveRecordActivityCheckEarly;
import com.ss.android.ugc.aweme.property.RecordDelayConfig;
import com.ss.android.ugc.aweme.property.ToolRecordCameraBackCloseBeauty;
import com.ss.android.ugc.aweme.property.ToolRecordFakeFrameDriveBeauty;
import com.ss.android.ugc.aweme.property.ToolRecordFakeFrameDriveBeautyShootWay;
import com.ss.android.ugc.aweme.property.ToolRecordPreInitVeRecorder;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.property.ToolsRecordRatioChangeSurfaceSize;
import com.ss.android.ugc.aweme.services.DecoupleKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraBeauty;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.services.effect.EffectService;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.setting.CameraKitEnableVEBusinessApi;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordHDPhotoOnlyMainShoot;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordHDPhotoSwitchByTiming;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHDResolution;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHd;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHdPlan;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.shortvideo.TaskAnchorInfo;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CKRecordBeautyEffectOperationApi;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CkBeautyDataGlobalFetcherDelegate;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.VideoBindMaterial;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativePausableMob;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.record.AwemeCaptureSessionKey;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.RecorderContext;
import com.ss.android.ugc.aweme.shortvideo.record.TakePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivityKotlinAdapterKt;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordPermissionActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordPageEnableAndInflater;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordTaskManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.CameraInitEntrance;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.preset.EffectIconLoaderEarlyManager;
import com.ss.android.ugc.aweme.sticker.utils.StickerBindMusicKeva;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.PermissionUtils;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.aweme.utils.StartRecordProcessCache;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEDisplaySettings;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESize;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import com.ss.ugc.aweme.creative.ReportModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0RYz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702060RYz {
    public static Stopwatch LIZ;
    public static boolean LIZIZ;
    public static C0RZ7 LIZLLL;
    public static final List<Bundle> LIZJ = new ArrayList();
    public static final AtomicBoolean LJ = new AtomicBoolean(false);
    public static TaskAnchorInfo LJFF = null;
    public static Long LJI = 0L;
    public static C0QSH LJII = null;

    public static void LJIIJ() {
        if (LJII == null) {
            return;
        }
        CreativeMonitorExperiment.LJII("loading_window_show", new AObjectS110S0000000_16(25));
        LJI = Long.valueOf(System.currentTimeMillis());
    }

    public static Activity LIZLLL(Context context) {
        Intent intentBuildIntent;
        ComponentName component;
        if (context == null || (intentBuildIntent = SmartRouter.buildRoute(context, "//deeplink/handler").buildIntent()) == null || (component = intentBuildIntent.getComponent()) == null) {
            return null;
        }
        Activity[] activityStack = ActivityStack.getActivityStack();
        for (int length = activityStack.length - 1; length >= 0; length--) {
            Activity activity = activityStack[length];
            if (activity != null && !activity.getClass().getCanonicalName().equals(component.getClassName()) && !(activity instanceof VideoRecordPermissionActivity) && !activity.isDestroyed() && !activity.isFinishing()) {
                return activity;
            }
        }
        return null;
    }

    public static Ratio LJFF(Creation creation) {
        if (creation != null && creation.getFeatureConfig() != null && creation.getFeatureConfig().getPageCamera() != null && creation.getFeatureConfig().getPageCamera().getFeature() != null && creation.getFeatureConfig().getPageCamera().getFeature().getRatio() != null && creation.getFeatureConfig().getPageCamera().getFeature().getRatio().getInitialRatio() != null) {
            int iIntValue = creation.getFeatureConfig().getPageCamera().getFeature().getRatio().getInitialRatio().intValue();
            if (iIntValue == com.ss.android.ugc.aweme.services.composer.feature.camera.features.Ratio.RATIO_9_TO_16.getKey()) {
                return Ratio.RATIO_9_TO_16;
            }
            if (iIntValue == com.ss.android.ugc.aweme.services.composer.feature.camera.features.Ratio.RATIO_3_TO_4.getKey()) {
                return Ratio.RATIO_3_TO_4;
            }
            if (iIntValue == com.ss.android.ugc.aweme.services.composer.feature.camera.features.Ratio.RATIO_1_TO_1.getKey()) {
                return Ratio.RATIO_1_TO_1;
            }
        }
        return null;
    }

    public static CommerceModel LJ(TaskAnchorInfo taskAnchorInfo, String str) {
        if (taskAnchorInfo == null && TextUtils.isEmpty(str)) {
            return null;
        }
        CommerceModel commerceModel = new CommerceModel();
        if (!TextUtils.isEmpty(str)) {
            commerceModel.setNationalTaskEnterFrom(str);
        }
        if (taskAnchorInfo != null) {
            Anchor anchorLIZ = C1346900l2r.LIZ(taskAnchorInfo);
            anchorLIZ.setFrom("inner_task_add");
            commerceModel.setAnchor(anchorLIZ);
        }
        return commerceModel;
    }

    public static void LJIILIIL(Activity activity, Intent intent) {
        if (RecordPageEnableAndInflater.LIZ()) {
            RecordTaskManager.LIZIZ(new C675210QTs(activity));
        }
        if (EnableInitCameraEarly.LIZ() || !ToolsPreloadConfig.LIZ()) {
            C2317371Fga.LJ();
        }
        LIZIZ(activity, intent, new AObjectS188S0200000_16(activity, intent, 8));
    }

    public static void LJIILLIIL(Intent intent, AVChallenge aVChallenge) {
        if ((!intent.hasExtra("record_preset_resource") && !TextUtils.isEmpty(aVChallenge.musicId)) || !TextUtils.isEmpty(aVChallenge.stickerId)) {
            intent.putExtra("record_preset_resource", (Parcelable) new RecordPresetResource(aVChallenge.stickerId, null, aVChallenge.musicId, null, null, null, null, null, null, null, null, null));
        }
    }

    public static boolean LJIIJJI(final Context context, final Intent intent) {
        Context context2;
        if (C0RZI.LIZ() && intent.getBooleanExtra("extra_clear_dialog_show_needed", true)) {
            final Activity activityLIZLLL = LIZLLL(context);
            if (activityLIZLLL == null) {
                context2 = context;
                if (context2 != null) {
                }
                return true;
            }
            context2 = activityLIZLLL;
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZIZ = context.getApplicationContext().getString(R.string.__res_0x7f117a8c);
            c1drd.LIZ(context.getApplicationContext().getString(R.string.__res_0x7f110cca), new DialogInterface.OnClickListener() { // from class: X.0RZ8
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            c1drd.LIZIZ(context.getApplicationContext().getString(R.string.__res_0x7f111e60), new DialogInterface.OnClickListener() { // from class: X.0RZ5
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    Activity activity = activityLIZLLL;
                    Intent intent2 = intent;
                    Context context3 = context;
                    if (activity != null) {
                        C702060RYz.LJIIL(activity, intent2);
                    } else {
                        C417490GIm.LIZ(context3, new AObjectS188S0200000_16(context3, intent2, 7));
                    }
                }
            });
            CreativeStyleDialogFactory.LIZ(context2, 1417, c1drd).show();
            return true;
        }
        return false;
    }

    public static void LJIIL(Activity activity, Intent intent) {
        boolean z;
        C0RZ7 c0rz7;
        C0RZ7 c0rz72;
        boolean z2;
        C0RZ7 c0rz73;
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        C0RZ7 c0rz74;
        C0RZ7 c0rz75;
        C0RZ7 c0rz76;
        C0RZ7 c0rz77;
        C0RZ7 c0rz78;
        C0RZ7 c0rz79;
        C0RZ7 c0rz710;
        Bundle extras;
        if (intent != null && activity != null) {
            if (CreativeLoginDSLKt.LJIIIIZZ() && (extras = intent.getExtras()) != null) {
                Serializable serializable = extras.getSerializable("EXTRA_EDIT_REPORT_MODEL");
                if (serializable instanceof EditReportModel) {
                    CreativeLoginDSLKt.LIZ(new AObjectS59S1100000_16(activity, ((ReportModel) serializable).getShootWay(), 4));
                    return;
                }
            }
            String stringExtra = intent.getStringExtra("shoot_way");
            boolean zEquals = "shortcut".equals(stringExtra);
            if (C2317371Fga.LJIJI.isTeenModeOn()) {
                RuntimeBehaviorManager.LIZ("TE");
                if (zEquals) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1188ce, activity);
                } else {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1188ca, activity);
                }
                if (intent.getBooleanExtra("use_fragment", false) && (c0rz710 = LIZLLL) != null) {
                    c0rz710.LIZ(activity);
                }
                IPM.LIZ.getClass();
                IPM.LIZIZ("tool_perf_shoot", "inner_child_mode");
                return;
            }
            if (C2317371Fga.LJJIJLIJ) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1124ae, activity.getApplicationContext());
                if (intent.getBooleanExtra("use_fragment", false) && (c0rz79 = LIZLLL) != null) {
                    c0rz79.LIZ(activity);
                }
                IPM.LIZ.getClass();
                IPM.LIZIZ("tool_perf_shoot", "inner_link_mic");
                return;
            }
            if (ActivityStack.isAppBackGround()) {
                C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "app is running background");
            }
            if (!EnableDelayOldRecordPrefTask.LIZ()) {
                C702720Rad.LIZ();
            }
            PreloadVESoImpl value = PreloadVESoImpl.LJFF.getValue();
            intent.putExtra("sdk_load_ve_so_status", C0RZC.LIZ(TENativeLibsLoader.getLibraryLoadStatus()));
            intent.putExtra("preload_ve_so_task_status", value.LIZ.toStatusCode());
            intent.putExtra("preload_ve_so_cost_time", value.LIZIZ);
            if (intent.getBooleanExtra("need_refresh_filter_data", false)) {
                RecordTaskManager.LIZIZ(new C697620RHx());
            }
            RuntimeBehaviorManager.LJII("camera_start");
            C0RZB.LIZ = System.currentTimeMillis();
            if (intent.getLongExtra("extra_start_record_time", 0L) == 0) {
                intent.putExtra("extra_start_record_time", System.currentTimeMillis());
            }
            if (EnableInitCameraEarly.LIZ() || !ToolsPreloadConfig.LIZ()) {
                C2317371Fga.LJ();
            }
            boolean booleanExtra = intent.getBooleanExtra("extra_need_permission_activity", false);
            Lazy lazy = StartRecordProcessCache.LIZIZ;
            StartRecordProcessCache.LIZJ = "scene_record_first_frame";
            StartRecordProcessCache.LIZ().clear();
            StartRecordProcessCache.LIZ = System.currentTimeMillis();
            boolean booleanExtra2 = intent.getBooleanExtra("extra_is_simple_shoot_mode", false);
            boolean booleanExtra3 = intent.getBooleanExtra("extra_is_dynamic_record", false);
            CreativePermissionManager.LJJIIJ();
            if (!booleanExtra2 && !booleanExtra3) {
                z = false;
            } else {
                z = true;
            }
            boolean zLIZJ = CreativePermissionManager.LIZJ(1, activity);
            if ((!z || zLIZJ) && !booleanExtra) {
                boolean booleanExtra4 = intent.getBooleanExtra("enter_record_directly_from_system", false);
                boolean booleanExtra5 = intent.getBooleanExtra("recreate_record_activity_support", false);
                if (booleanExtra4) {
                    RuntimeBehaviorManager.LIZJ("2");
                    if (intent.getBooleanExtra("use_fragment", false) && (c0rz77 = LIZLLL) != null) {
                        c0rz77.LIZ(activity);
                    }
                    IPM.LIZ.getClass();
                    IPM.LIZIZ("tool_perf_shoot", "inner_is_recording_from_system");
                    return;
                }
                if (VideoRecordPermissionActivity.q4(intent) && C0RZI.LIZ()) {
                    RuntimeBehaviorManager.LIZLLL("camera_error", "2", "recording");
                    if (intent.getBooleanExtra("use_fragment", false) && (c0rz76 = LIZLLL) != null) {
                        c0rz76.LIZ(activity);
                    }
                    IPM.LIZ.getClass();
                    IPM.LIZIZ("tool_perf_shoot", "inner_is_recording_from_other_platform");
                    return;
                }
                AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).xRtcSDKAbilityService().getClass();
                if (XrtcProxyServiceImpl.LJJIJ().LJIIJJI()) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1124ad, activity.getApplicationContext());
                    if (intent.getBooleanExtra("use_fragment", false) && (c0rz75 = LIZLLL) != null) {
                        c0rz75.LIZ(activity);
                    }
                    IPM.LIZ.getClass();
                    IPM.LIZIZ("tool_perf_shoot", "inner_is_in_call_feed_share_page");
                    return;
                }
                if (((C1339650krA) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).xRtcSDKAbilityService()).LIZ()) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1124ac, activity.getApplicationContext());
                    if (intent.getBooleanExtra("use_fragment", false) && (c0rz74 = LIZLLL) != null) {
                        c0rz74.LIZ(activity);
                    }
                    IPM.LIZ.getClass();
                    IPM.LIZIZ("tool_perf_shoot", "inner_is_in_av_call");
                    return;
                }
                if ((!C2317371Fga.LJIIZILJ.LJIIJ() || (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) == null || !iLiveOuterServiceLLLLLLIL.LLILLJJLI()) && C2317371Fga.LJFF()) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1124af, activity.getApplicationContext());
                    if (intent.getBooleanExtra("use_fragment", false) && (c0rz7 = LIZLLL) != null) {
                        c0rz7.LIZ(activity);
                    }
                    IPM.LIZ.getClass();
                    IPM.LIZIZ("tool_perf_shoot", "inner_is_in_live");
                    return;
                }
                if (stringExtra == null) {
                    stringExtra = C702680RaZ.LIZIZ(intent).getShootWay();
                }
                AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStickerToFeedService().getClass();
                C702250RZs.LIZ(intent, stringExtra);
                boolean booleanExtra6 = intent.getBooleanExtra("extra_recreate_record_activity", false);
                if (intent.getBooleanExtra("extra_clear_dialog_show_needed", true) && !intent.getBooleanExtra("extra_allow_multiple_entrance", false) && !booleanExtra6 && !C0RZI.LIZ && !VideoRecordPermissionActivity.n4(intent) && !VideoRecordPermissionActivity.q4(intent) && C0RZI.LIZ() && !booleanExtra5) {
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Recording status:");
                    sb.append(C2317371Fga.LIZIZ());
                    sb.append(" recreatedSupport: ");
                    sb.append(booleanExtra5);
                    C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                    CreativeMonitorExperiment.LJIIJ("record", new AObjectS110S0000000_16(22));
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1132d6, activity.getApplicationContext());
                    RuntimeBehaviorManager.LIZLLL("camera_error", "2", "recording");
                    if (intent.getBooleanExtra("use_fragment", false) && (c0rz73 = LIZLLL) != null) {
                        c0rz73.LIZ(activity);
                        return;
                    }
                    return;
                }
                if (C0RZI.LIZ && C0RZI.LIZ()) {
                    C702240RZr.LIZ(activity);
                    C2268221DjV.LIZ().LJIILLIIL().closeVideoRecordPage();
                }
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null && orNull.publishService().checkIsAlreadyPublished(activity)) {
                    if (intent.getBooleanExtra("enter_scan", false)) {
                        z2 = PermissionUtils.LIZIZ(activity).LIZIZ;
                    } else {
                        z2 = PermissionUtils.LIZ(activity).LIZIZ;
                    }
                    if (!z2) {
                        VideoRecordPermissionActivity.l4(activity, intent, new AObjectS79S1200000_16(activity, intent, stringExtra, 1), new AObjectS25S0000000_16(11));
                        return;
                    } else {
                        LJIILJJIL(activity, intent, stringExtra);
                        return;
                    }
                }
                CreativeMonitorExperiment.LJIIJ("record", new AObjectS110S0000000_16(23));
                RuntimeBehaviorManager.LIZLLL("camera_error", "2", "publishing");
                if (intent.getBooleanExtra("use_fragment", false) && (c0rz72 = LIZLLL) != null) {
                    c0rz72.LIZ(activity);
                    return;
                }
                return;
            }
            intent.setClass(activity, VideoRecordPermissionActivity.class);
            if (intent.getBooleanExtra("use_fragment", false) && (c0rz78 = LIZLLL) != null) {
                c0rz78.LIZIZ(intent);
                IPM.LIZ.getClass();
                IPM.LIZIZ("tool_perf_shoot", "inner_use_fragment");
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                IPM.LIZ.getClass();
                IPM.LIZIZ("tool_perf_shoot", "inner_permission_require");
            }
        }
    }

    public static Boolean LJIIIIZZ(Intent intent, String str, Creation creation) {
        if (!ToolsRecordRatioChangeSurfaceSize.LIZ()) {
            return Boolean.FALSE;
        }
        C696880RFb.LIZ.getClass();
        int iLIZ = C696880RFb.LIZ(intent, str);
        if (3 == iLIZ) {
            return Boolean.valueOf(C0R9S.LIZLLL(AwemeCaptureSessionKey.TAKE_PHOTO.toString(), Ratio.RATIO_9_TO_16, false, LJFF(creation)));
        }
        if (8 == iLIZ) {
            return Boolean.valueOf(C0R9S.LIZLLL(AwemeCaptureSessionKey.QUICK_SHOOT.toString(), Ratio.RATIO_9_TO_16, false, LJFF(creation)));
        }
        return Boolean.valueOf(C0R9S.LIZLLL(AwemeCaptureSessionKey.RECORD_VIDEO.toString(), Ratio.RATIO_9_TO_16, false, LJFF(creation)));
    }

    public static void LJIILJJIL(Activity activity, Intent intent, String str) {
        int recordFirstFrameDelay;
        if (RecordDelayConfig.LIZ().getRecordFirstFrameDelay() >= 0 && Intrinsics.areEqual(str, "direct_shoot") && (recordFirstFrameDelay = RecordDelayConfig.LIZ().getRecordFirstFrameDelay()) > 0) {
            AtomicBoolean atomicBoolean = LJ;
            if (atomicBoolean.get()) {
                C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "startToolPermissionActivity: duplicate call blocked");
                return;
            }
            atomicBoolean.set(true);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AVToolsHelper_startVideoRecordActivityAllowDelay");
            transmitHandler.postDelayed(new ARunnableS153S0200000_16(activity, intent, 7), recordFirstFrameDelay);
            return;
        }
        LJIILIIL(activity, intent);
    }

    public static void LJI(final Activity activity, Intent intent, List<Bundle> list) {
        Intent intent2;
        C0RZ7 c0rz7;
        final EditReportModel editReportModelLIZIZ = C702680RaZ.LIZIZ(intent);
        final String shootWay = editReportModelLIZIZ.getShootWay();
        if (MoveRecordActivityCheckEarly.LIZ() && !C703240RbT.LIZ(activity, shootWay)) {
            C1G59.LIZJ(C1339120kqJ.LIZIZ, "RecordConditionCheck.check() false");
            C1766180vx7.LIZ();
            C0RZE.LIZ();
            IPM.LIZ.getClass();
            IPM.LIZIZ("tool_perf_shoot", "inner_record_condition_check");
            return;
        }
        if (intent.getBooleanExtra("extra_is_dynamic_record", false)) {
            if (list != null) {
                Iterator<Bundle> it = list.iterator();
                while (it.hasNext()) {
                    intent.putExtras(it.next());
                }
            }
            C0TRM.LJIIIIZZ(intent);
            intent.putExtra("dynamic_record_scene", 0);
            RecordTaskManager.LIZIZ(new C0RZA());
            C756900Tfp.LIZ().LJJIII(activity, intent);
            if (intent.getBooleanExtra("use_fragment", false) && (c0rz7 = LIZLLL) != null) {
                c0rz7.LIZ(activity);
            }
            IPM.LIZ.getClass();
            IPM.LIZIZ("tool_perf_shoot", "inner_dynamic_record");
            return;
        }
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "goRecordActivityStart");
        }
        long jElapsed = LIZ.elapsed(TimeUnit.MILLISECONDS);
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJIIIZ()) {
            intent2 = new Intent();
        } else {
            intent2 = new Intent(activity, (Class<?>) VideoRecordNewActivity.class);
        }
        intent2.putExtra("tools_intent_session_start_time", System.currentTimeMillis());
        boolean booleanExtra = intent.getBooleanExtra("show_no_splash_ad", false);
        boolean booleanExtra2 = intent.getBooleanExtra("sticker_pannel_show", false);
        boolean booleanExtra3 = intent.getBooleanExtra("show_effect_panel", false);
        boolean booleanExtra4 = intent.getBooleanExtra("enter_record_from_other_platform", false);
        String stringExtra = intent.getStringExtra("contribution_hot_spot");
        String stringExtra2 = intent.getStringExtra("creation_id");
        String enterFrom = editReportModelLIZIZ.getEnterFrom();
        String stringExtra3 = intent.getStringExtra("is_forced_music_from_show_way");
        String stringExtra4 = intent.getStringExtra("im_entrance");
        int intExtra = intent.getIntExtra("draft_to_edit_from", 0);
        if (EnableDelayOldRecordPrefTask.LIZ()) {
            C702720Rad.LIZ();
        }
        if (shootWay != null) {
            CreativePausableMob.LIZJ("go_record");
            IPerfStepMonitor.DefaultImpls.start$default(PerfStepMonitor.LIZ, "creative_tools_pref_path_effect_icon_first_frame", "go_record", null, 4, null);
            RecordPresetResource recordPresetResource = (RecordPresetResource) intent.getParcelableExtra("record_preset_resource");
            if (EnableRecordEffectIconOpti.LJIILIIL && CollectionsKt___CollectionsKt.contains(C0QNI.LIZ, shootWay) && (recordPresetResource == null || !recordPresetResource.containsEffect())) {
                EffectIconLoaderEarlyManager.LIZJ(intent, shootWay);
            }
        }
        if (booleanExtra4) {
            C701690RXo.LJ().LJI(null, false);
            C701580RXd.LIZ = null;
        }
        if (booleanExtra) {
            C2317371Fga.LIZJ.getClass();
            SplashAdServices.LJFF().setStartWithoutSplash(true);
        }
        if (LJFF != null || TextUtils.equals(shootWay, "task_platform")) {
            C702680RaZ.LJII(intent2, LJ(LJFF, enterFrom));
        }
        intent2.putExtra("sticker_pannel_show", booleanExtra2);
        intent2.putExtra("show_effect_panel", booleanExtra3);
        intent2.putExtra("enter_record_from_other_platform", booleanExtra4);
        intent2.putExtra("draft_to_edit_from", intExtra);
        intent2.putExtra("star_atlas_object", intent.getStringExtra("star_atlas_object"));
        if (!TextUtils.isEmpty(stringExtra3)) {
            intent2.putExtra("is_forced_music_from_show_way", stringExtra3);
        }
        if (!TextUtils.isEmpty(stringExtra4)) {
            intent2.putExtra("im_entrance", stringExtra4);
        }
        if (list != null) {
            Iterator<Bundle> it2 = list.iterator();
            while (it2.hasNext()) {
                intent2.putExtras(it2.next());
            }
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            intent2.putExtras(extras);
        }
        if (!TextUtils.isEmpty(intent.getStringExtra("from_music_id_video"))) {
            intent2.putExtra("from_music_id_video", intent.getStringExtra("from_music_id_video"));
        }
        if (!TextUtils.isEmpty(intent.getStringExtra("from_prop_id_video"))) {
            intent2.putExtra("from_prop_id_video", intent.getStringExtra("from_prop_id_video"));
        }
        if (!TextUtils.isEmpty(intent.getStringExtra("micro_app_class"))) {
            intent2.putExtra("micro_app_class", intent.getStringExtra("micro_app_class"));
        }
        if (!TextUtils.isEmpty(intent.getStringExtra("sticker_id"))) {
            intent2.putExtra("sticker_id", intent.getStringExtra("sticker_id"));
        }
        if (TextUtils.isEmpty(shootWay)) {
            editReportModelLIZIZ.setShootWay("no_shoot_way");
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            intent2.putExtra("contribution_hot_spot", stringExtra);
        }
        if (!intent.hasExtra("sc_activity")) {
            C702250RZs.LIZ(intent, shootWay);
        }
        if (TextUtils.isEmpty(stringExtra2)) {
            stringExtra2 = UUID.randomUUID().toString();
            intent2.putExtra("creation_id", stringExtra2);
        }
        if (intent2.getLongExtra("extra_start_record_time", 0L) == 0) {
            intent2.putExtra("extra_start_record_time", System.currentTimeMillis());
        }
        C424420Gdp.LIZ = new C424410Gdo(shootWay, stringExtra2, enterFrom);
        RecordTaskManager.LIZIZ(new C0RZA());
        intent2.putExtra("extra_start_record_download_res_time", jElapsed);
        intent2.putExtra("duet_origin", intent.getStringExtra("duet_origin"));
        intent2.putExtra("lynx_debug_url", intent.getStringExtra("lynx_debug_url"));
        C702680RaZ.LJIIIIZZ(intent2, editReportModelLIZIZ);
        intent2.putExtra("relation_tag", intent.getIntExtra("relation_tag", 0));
        intent2.putExtra("is_familiar", intent.getBooleanExtra("is_familiar", false));
        intent2.putExtra("highlight_cf_uid", intent.getStringExtra("highlight_cf_uid"));
        final boolean booleanExtra5 = intent.getBooleanExtra("extra_init_camera_early", true);
        final Intent intent3 = intent2;
        TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0RZ1
            @Override // java.lang.Runnable
            public final void run() {
                C0RZ7 c0rz72;
                Bundle extras2;
                boolean z = booleanExtra5;
                final Intent intent4 = intent3;
                final Activity activity2 = activity;
                final EditReportModel editReportModel = editReportModelLIZIZ;
                String str = shootWay;
                if (EnableInitCameraEarly.LIZ() && z) {
                    C1766180vx7.LJI = false;
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    final Intent intent5 = new Intent();
                    if (SettingsManager.getInstance().getBooleanValue("enable_init_camera_early_background_with_new_intent", true) && (extras2 = intent4.getExtras()) != null) {
                        intent5.putExtras(extras2);
                    }
                    if (EnableInitCameraEarlyBackground.LIZ()) {
                        Function0 function0 = new Function0() { // from class: X.0RZ3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Intent intent6 = intent5;
                                Intent intent7 = intent4;
                                Activity activity3 = activity2;
                                EditReportModel editReportModel2 = editReportModel;
                                long j = jCurrentTimeMillis;
                                if (!SettingsManager.getInstance().getBooleanValue("enable_init_camera_early_background_with_new_intent", true)) {
                                    intent6 = (Intent) intent7.clone();
                                }
                                C702060RYz.LJII(editReportModel2.getShootWay(), j, activity3, intent6);
                                return Unit.INSTANCE;
                            }
                        };
                        TransmitHandler transmitHandler = ThreadExtensionKt.LIZ;
                        ThreadExtensionKt.LIZIZ(function0);
                    } else {
                        C702060RYz.LJII(editReportModel.getShootWay(), jCurrentTimeMillis, activity2, intent4);
                    }
                } else {
                    ToolsLogUtil.i(C1339120kqJ.LIZIZ, "CameraCapturePreOpener NOT PRE OPEN ab");
                }
                intent4.putExtra("extra_record_start_activity_time", System.currentTimeMillis());
                AVPerformance aVPerformance = AVPerformance.a;
                aVPerformance.step("av_video_record_init", "open VideoRecordNewActivity");
                if (intent4.getBooleanExtra("use_fragment", false) && C702060RYz.LIZLLL != null && !EnableInitCameraEarlyBackground.LIZ()) {
                    intent4.putExtra("extra_record_start_activity_time", System.currentTimeMillis());
                    C702060RYz.LIZLLL.LIZIZ(intent4);
                    return;
                }
                if (intent4.getBooleanExtra("use_fragment", false) && (c0rz72 = C702060RYz.LIZLLL) != null) {
                    c0rz72.LIZ(activity2);
                }
                if (C701330RWe.LJJJJIZL(str)) {
                    C756900Tfp.LIZ().LJJIIZ(activity2, intent4);
                } else {
                    C756900Tfp.LIZ().LJIIJJI(activity2, intent4);
                }
                if (RecordComponentsPerfExperiment.LIZ()) {
                    return;
                }
                aVPerformance.step("av_video_record_init", "goRecordActivityEnd");
            }
        });
    }

    public static void LIZIZ(final Activity activity, Intent intent, Function1<List<Bundle>, Unit> function1) {
        String strOptString;
        boolean z;
        boolean z2;
        String str;
        Task task;
        Task task2;
        Task task3;
        int i;
        int i2;
        String str2;
        String mid;
        LIZ = Stopwatch.createStarted();
        LIZIZ = false;
        String stringExtra = intent.getStringExtra("first_face_sticker");
        boolean booleanExtra = intent.getBooleanExtra("show_pre_loading", false);
        String stringExtra2 = intent.getStringExtra("music_reuse_sticker_id");
        String stringExtra3 = intent.getStringExtra("challenge_id");
        String stringExtra4 = intent.getStringExtra("av_challenge_list");
        String stringExtra5 = intent.getStringExtra("extra_live_source_params");
        if (!TextUtils.isEmpty(stringExtra5)) {
            try {
                strOptString = new JSONObject(stringExtra5).optString("challenge_id");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.avt", "fetd", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            strOptString = null;
        }
        if (!TextUtils.isEmpty(strOptString)) {
            stringExtra3 = strOptString;
        }
        String stringExtra6 = intent.getStringExtra("music_id");
        String stringExtra7 = intent.getStringExtra("extra_bind_mv_id");
        String stringExtra8 = intent.getStringExtra("direct_use_sticker_music");
        POIModel pOIModel = (POIModel) intent.getParcelableExtra("poi_struct_in_tools_line");
        EditReportModel editReportModelLIZIZ = C702680RaZ.LIZIZ(intent);
        boolean booleanExtra2 = intent.getBooleanExtra("enter_record_from_other_platform", false);
        Effect effect = (Effect) intent.getParcelableExtra("first_sticker");
        LJFF = null;
        boolean z3 = !TextUtils.isEmpty(intent.getStringExtra("star_atlas_object"));
        boolean zEquals = TextUtils.equals(editReportModelLIZIZ.getShootWay(), "task_platform");
        if (!zEquals && !z3) {
            z = false;
        } else {
            z = true;
        }
        if (booleanExtra2 || !z) {
            C701690RXo.LJ().LIZLLL = null;
        }
        if (pOIModel != null) {
            C0RXV.LJIIIZ(pOIModel);
        }
        ((LinkedHashMap) MusicRecommendControl.LIZ).clear();
        MusicModel musicModel = (MusicModel) intent.getSerializableExtra("music_model");
        if (musicModel != null) {
            AVMusic aVMusicLJJIIJZLJL = C2317371Fga.LJII.LJJIIJZLJL(musicModel);
            C701690RXo.LJ().LJI(aVMusicLJJIIJZLJL, false);
            MusicRecommendControl.LIZLLL(MusicRecommendControl.MusicSource.SHOT_SAME, aVMusicLJJIIJZLJL, null);
        }
        if (C682710QjS.LIZ) {
            intent.putExtra("extra_permission_request_status", C683750Ql8.LIZJ(activity));
        }
        AVNationalTask aVNationalTask = C701690RXo.LJ().LIZLLL;
        if (aVNationalTask != null && zEquals) {
            C701690RXo.LJ().LJI = editReportModelLIZIZ.getShootWay();
            boolean booleanExtra3 = intent.getBooleanExtra("extra_is_dynamic_record", false);
            boolean booleanExtra4 = intent.getBooleanExtra("extra_is_simple_shoot_mode", false);
            if (!booleanExtra3 && !booleanExtra4) {
                if ((!CollectionUtils.isEmpty(aVNationalTask.getStickerIds()) && !TextUtils.isEmpty(aVNationalTask.getStickerIds().get(0))) || (!CollectionUtils.isEmpty(aVNationalTask.getConnectMusic()) && !TextUtils.isEmpty(aVNationalTask.getConnectMusic().get(0).getMid()))) {
                    if (!CollectionUtils.isEmpty(aVNationalTask.getStickerIds())) {
                        str2 = aVNationalTask.getStickerIds().get(0);
                    } else {
                        str2 = null;
                    }
                    if (!CollectionUtils.isEmpty(aVNationalTask.getConnectMusic())) {
                        mid = aVNationalTask.getConnectMusic().get(0).getMid();
                    } else {
                        mid = null;
                    }
                    intent.putExtra("record_preset_resource", (Parcelable) new RecordPresetResource(str2, null, mid, null, null, null, null, null, null, null, null, null));
                    intent.putExtra("record_start_download_music_id", mid);
                }
            } else {
                if (!CollectionUtils.isEmpty(aVNationalTask.getStickerIds())) {
                    i2 = 0;
                    if (!TextUtils.isEmpty(aVNationalTask.getStickerIds().get(0))) {
                        stringExtra = aVNationalTask.getStickerIds().get(0);
                    }
                } else {
                    i2 = 0;
                }
                if (!CollectionUtils.isEmpty(aVNationalTask.getConnectMusic()) && !TextUtils.isEmpty(aVNationalTask.getConnectMusic().get(i2).getMid())) {
                    stringExtra6 = aVNationalTask.getConnectMusic().get(i2).getMid();
                    intent.putExtra("is_forced_music_from_show_way", "task_platform");
                }
            }
            if (!CollectionUtils.isEmpty(aVNationalTask.getMvIds()) && !TextUtils.isEmpty(aVNationalTask.getMvIds().get(0))) {
                stringExtra7 = aVNationalTask.getMvIds().get(0);
            }
            if (aVNationalTask.getAnchor() != null) {
                String hasShoppingCartAuthority = aVNationalTask.getHasShoppingCartAuthority();
                String strIsLimited = aVNationalTask.isLimited();
                if (TextUtils.equals(hasShoppingCartAuthority, ProfileManager.VERSION) && TextUtils.equals(strIsLimited, "0")) {
                    LJFF = aVNationalTask.getAnchor();
                }
            }
            if (!TextUtils.isEmpty(aVNationalTask.getId())) {
                intent.putExtra("task_id", aVNationalTask.getId());
            }
        }
        boolean zEquals2 = TextUtils.equals(editReportModelLIZIZ.getShootWay(), "star_atlas");
        if (booleanExtra2 || !zEquals2) {
            C701690RXo.LJ().LJ = null;
        }
        VideoBindMaterial videoBindMaterial = C701690RXo.LJ().LJ;
        if (videoBindMaterial != null && zEquals2) {
            C701690RXo.LJ().LJI = editReportModelLIZIZ.getShootWay();
            if (!CollectionUtils.isEmpty(videoBindMaterial.getStickerIds())) {
                i = 0;
                if (!TextUtils.isEmpty(videoBindMaterial.getStickerIds().get(0))) {
                    stringExtra = videoBindMaterial.getStickerIds().get(0);
                }
            } else {
                i = 0;
            }
            if (!CollectionUtils.isEmpty(videoBindMaterial.getMvIds()) && !TextUtils.isEmpty(videoBindMaterial.getMvIds().get(i))) {
                stringExtra7 = videoBindMaterial.getMvIds().get(i);
            }
            if (!CollectionUtils.isEmpty(videoBindMaterial.getConnectMusic()) && !TextUtils.isEmpty(videoBindMaterial.getConnectMusic().get(i).getMid())) {
                stringExtra6 = videoBindMaterial.getConnectMusic().get(i).getMid();
                intent.putExtra("is_forced_music_from_show_way", "star_atlas");
            }
        }
        ArrayList arrayList = new ArrayList();
        AContinuationS661S0100000_9 aContinuationS661S0100000_9 = new AContinuationS661S0100000_9(activity, 9);
        if (!TextUtils.isEmpty(stringExtra)) {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            ArrayList<String> arrayListLJ = C0RQX.LJ(stringExtra);
            if (Lists.isEmpty(arrayListLJ)) {
                taskCompletionSource.trySetResult(new Bundle());
                task3 = taskCompletionSource.getTask();
            } else {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("reuse_sticker_ids", arrayListLJ);
                bundle.putString("event_shoot_event_track", "cold_start");
                LIZJ(activity, arrayListLJ.get(0), bundle, taskCompletionSource, Boolean.valueOf(booleanExtra));
                task3 = taskCompletionSource.getTask();
            }
            arrayList.add(task3.continueWithTask(aContinuationS661S0100000_9));
        }
        boolean booleanValue = SettingsManager.getInstance().getBooleanValue("enable_moji_update_resources", true);
        if (booleanValue && effect != null && !TextUtils.isEmpty(effect.getId()) && C700600RTj.LIZ.LIZ(effect.getId())) {
            arrayList.add(LJIILL(activity, effect.getId(), new TaskCompletionSource(), null).continueWithTask(aContinuationS661S0100000_9));
        }
        AVChallenge aVChallenge = C701580RXd.LIZ;
        if (aVChallenge == null) {
            aVChallenge = (AVChallenge) intent.getSerializableExtra("extra_open_record_challenge");
        }
        if (aVChallenge != null) {
            boolean booleanExtra5 = intent.getBooleanExtra("extra_is_dynamic_record", false);
            if (booleanExtra5 && !TextUtils.isEmpty(aVChallenge.stickerId)) {
                intent.putExtra("extra_sticker_id", aVChallenge.stickerId);
            }
            TaskAnchorInfo taskAnchorInfoLIZ = C702220RZp.LIZ(aVChallenge);
            if (taskAnchorInfoLIZ != null) {
                LJFF = taskAnchorInfoLIZ;
            }
            boolean booleanExtra6 = intent.getBooleanExtra("extra_is_simple_shoot_mode", false);
            if (!booleanExtra5) {
                if (!booleanExtra6) {
                    LJIILLIIL(intent, aVChallenge);
                } else {
                    if (!TextUtils.isEmpty(aVChallenge.musicId)) {
                        stringExtra6 = aVChallenge.musicId;
                    }
                    if (booleanValue && !TextUtils.isEmpty(aVChallenge.stickerId)) {
                        String str3 = aVChallenge.stickerId;
                        final TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                        if (TextUtils.isEmpty(str3)) {
                            taskCompletionSource2.trySetResult(new Bundle());
                            task2 = taskCompletionSource2.getTask();
                        } else {
                            C0GU1 c0gu1LIZ = EffectPlatformExtension.LIZ(activity);
                            Task.call(new ACallableS112S0200000_16(activity, c0gu1LIZ, 2), ExecutorC703230RbS.b);
                            Activity activityLIZLLL = LIZLLL(activity);
                            if (activityLIZLLL == null) {
                                activityLIZLLL = activity;
                            }
                            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE_AFTER_5S);
                            creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS261S0000000_16(0);
                            final InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activityLIZLLL, 1523, creativeStyleProgressBuilder);
                            interfaceC679930QeyLIZ.show();
                            LJIIJ();
                            c0gu1LIZ.LJIIJJI(str3, null, new IFetchEffectListener() { // from class: X.0RTt
                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                public final void onStart(Effect effect2) {
                                }

                                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                public final void onSuccess(Effect effect2) {
                                    Effect effect3 = effect2;
                                    if (effect3 != null && !TextUtils.isEmpty(effect3.getId()) && C700600RTj.LIZ.LIZ(effect3.getId())) {
                                        C702060RYz.LJIILL(activity, effect3.getId(), taskCompletionSource2, interfaceC679930QeyLIZ);
                                    } else {
                                        interfaceC679930QeyLIZ.dismiss();
                                        taskCompletionSource2.trySetResult(new Bundle());
                                    }
                                }

                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                public final void onFail(Effect effect2, ExceptionResult exceptionResult) {
                                    interfaceC679930QeyLIZ.dismiss();
                                    taskCompletionSource2.trySetResult(new Bundle());
                                }
                            });
                            task2 = taskCompletionSource2.getTask();
                        }
                        arrayList.add(task2.continueWithTask(aContinuationS661S0100000_9));
                    }
                }
            }
            if (!TextUtils.isEmpty(aVChallenge.mvId)) {
                stringExtra7 = aVChallenge.mvId;
            }
            String strLIZLLL = C702220RZp.LIZLLL(aVChallenge);
            if (!TextUtils.isEmpty(strLIZLLL)) {
                intent.putExtra("task_id", strLIZLLL);
                intent.putExtra("is_forced_music_from_show_way", "challenge");
                String name = C702220RZp.LIZJ(aVChallenge).getName();
                if (!TextUtils.isEmpty(name)) {
                    intent.putExtra("challenge_task_name", name);
                }
            }
        }
        if (!TextUtils.isEmpty(stringExtra2)) {
            TaskCompletionSource taskCompletionSource3 = new TaskCompletionSource();
            ArrayList<String> arrayListLJ2 = C0RQX.LJ(stringExtra2);
            Bundle bundle2 = new Bundle();
            if (!Lists.isEmpty(arrayListLJ2)) {
                bundle2.putStringArrayList("reuse_sticker_ids", arrayListLJ2);
                bundle2.putString("event_shoot_event_track", "");
                Effect effect2 = (Effect) intent.getParcelableExtra("music_with_sticker_effect");
                if (effect2 != null) {
                    bundle2.putParcelable("first_sticker", effect2);
                    if (effect2.getMusic() != null && !effect2.getMusic().isEmpty()) {
                        String strLIZIZ = StickerBindMusicKeva.LIZIZ(effect2.getMusic().get(0));
                        if (!TextUtils.isEmpty(strLIZIZ)) {
                            bundle2.putString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strLIZIZ);
                        }
                    }
                }
            }
            taskCompletionSource3.trySetResult(bundle2);
            arrayList.add(taskCompletionSource3.getTask().continueWithTask(aContinuationS661S0100000_9));
        }
        if (!TextUtils.isEmpty(stringExtra7)) {
            final TaskCompletionSource taskCompletionSource4 = new TaskCompletionSource();
            if (TextUtils.isEmpty(stringExtra7)) {
                taskCompletionSource4.trySetResult(new Bundle());
                task = taskCompletionSource4.getTask();
            } else {
                final String str4 = stringExtra7;
                EffectService.getInstance().createMvEffectPlatform(activity).LJIIJJI(stringExtra7, null, new IFetchEffectListener() { // from class: X.0GtA
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect3) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect3) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putBoolean("reuse_mvtheme_enter", true);
                        bundle3.putString("extra_bind_mv_id", str4);
                        bundle3.putParcelable("first_sticker", effect3);
                        taskCompletionSource4.trySetResult(bundle3);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect3, ExceptionResult exceptionResult) {
                        Exception exception = exceptionResult.getException();
                        if (exception == null) {
                            exception = new Exception("downloadBindMovieEffect Failed");
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exception);
                        taskCompletionSource4.LIZLLL(exception);
                    }
                });
                task = taskCompletionSource4.getTask();
            }
            arrayList.add(task.continueWithTask(aContinuationS661S0100000_9));
        }
        if (!TextUtils.isEmpty(stringExtra4)) {
            String[] strArrSplit = stringExtra4.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            TaskCompletionSource taskCompletionSource5 = new TaskCompletionSource();
            ArrayList arrayList2 = new ArrayList();
            int iMin = Math.min(strArrSplit.length, 4);
            for (int i3 = 0; i3 < iMin; i3++) {
                String str5 = strArrSplit[i3];
                if (!TextUtils.isEmpty(str5)) {
                    arrayList2.add(Task.callInBackground(new ACallableS6S1000000_16(str5, 2)));
                }
            }
            Task.whenAllResult(arrayList2).continueWith(new AContinuationS28S0210000_16(taskCompletionSource5, activity, booleanExtra, 1), Task.BACKGROUND_EXECUTOR);
            arrayList.add(taskCompletionSource5.getTask().continueWithTask(aContinuationS661S0100000_9));
        } else if (!TextUtils.isEmpty(stringExtra3)) {
            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
            Task.callInBackground(new ACallableS0S1210000_16(stringExtra3, activity, taskCompletionSource6, booleanExtra, 0));
            arrayList.add(taskCompletionSource6.getTask().continueWithTask(aContinuationS661S0100000_9));
        }
        if (!TextUtils.isEmpty(stringExtra6)) {
            z2 = true;
            boolean z4 = !TextUtils.equals(editReportModelLIZIZ.getShootWay(), "challenge");
            if (aVChallenge != null) {
                str = aVChallenge.challengeName;
            } else {
                str = null;
            }
            intent.putExtra("record_start_download_music_id", stringExtra6);
            arrayList.add(LIZ(activity, stringExtra6, z4, MusicRecommendControl.MusicSource.CHALLENGE, str).continueWithTask(aContinuationS661S0100000_9));
        } else {
            z2 = true;
        }
        if (!TextUtils.isEmpty(stringExtra8)) {
            if (!TextUtils.isEmpty(intent.getStringExtra("sticker_with_music_file_path"))) {
                Music music = (Music) intent.getSerializableExtra("sticker_music");
                String stringExtra9 = intent.getStringExtra("sticker_with_music_file_path");
                TaskCompletionSource taskCompletionSource7 = new TaskCompletionSource();
                Bundle bundle3 = new Bundle();
                InterfaceC497700JWz commerceService = DecoupleKt.getCommerceService(C2268221DjV.LIZ());
                if (commerceService.shouldUseCommerceMusic() && commerceService.isNotCommerceMusic(music)) {
                    z2 = false;
                }
                if (music != null && z2) {
                    AVMusic aVMusicLJJIIJZLJL2 = C2317371Fga.LJII.LJJIIJZLJL(music.convertToMusicModel());
                    StickerBindMusicKeva.LIZ(stringExtra8, stringExtra9);
                    aVMusicLJJIIJZLJL2.setMusicPriority(2);
                    C701690RXo.LJ().LJI(aVMusicLJJIIJZLJL2, false);
                    Map<MusicRecommendControl.MusicSource, AVMusic> map = MusicRecommendControl.LIZ;
                    MusicRecommendControl.LIZLLL(MusicRecommendControl.MusicSource.KIND_EFFECT, aVMusicLJJIIJZLJL2, null);
                    bundle3.putString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, stringExtra9);
                }
                taskCompletionSource7.trySetResult(bundle3);
                arrayList.add(taskCompletionSource7.getTask().continueWithTask(aContinuationS661S0100000_9));
            } else {
                arrayList.add(LIZ(activity, stringExtra8, false, MusicRecommendControl.MusicSource.KIND_EFFECT, null).continueWithTask(aContinuationS661S0100000_9));
            }
        }
        if (stringExtra == null && stringExtra6 == null) {
            LJII = null;
        } else {
            C0QSH c0qsh = new C0QSH();
            LJII = c0qsh;
            c0qsh.LIZ = editReportModelLIZIZ.getEnterFrom();
            LJII.LIZIZ = editReportModelLIZIZ.getShootWay();
            C0QSH c0qsh2 = LJII;
            c0qsh2.LIZJ = stringExtra;
            c0qsh2.LIZLLL = stringExtra6;
        }
        if (CollectionUtils.isEmpty(arrayList)) {
            function1.invoke(null);
        } else {
            Task.whenAllResult(arrayList).continueWith(new AContinuationS665S0100000_16(function1, 7), Task.UI_THREAD_EXECUTOR);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Task<Bundle> LJIILL(Context context, String str, TaskCompletionSource<Bundle> taskCompletionSource, InterfaceC679930Qey interfaceC679930Qey) {
        Map<String, List<String>> mapLIZIZ = C700600RTj.LIZ.LIZIZ();
        if (((HashMap) mapLIZIZ).get(str) == null) {
            taskCompletionSource.trySetResult(new Bundle());
            if (interfaceC679930Qey != null) {
                interfaceC679930Qey.dismiss();
            }
            return taskCompletionSource.getTask();
        }
        C0GU1 c0gu1LIZ = EffectPlatformExtension.LIZ(context);
        if (context instanceof LifecycleOwner) {
            c0gu1LIZ.LJI((LifecycleOwner) context);
        }
        Task.callInBackground(new ACallableS0S1400000_16(mapLIZIZ, str, taskCompletionSource, interfaceC679930Qey, c0gu1LIZ, 0));
        return taskCompletionSource.getTask();
    }

    public static void LJII(String shootWay, long j, final Activity activity, final Intent intent) {
        Creation creation;
        final boolean z;
        final Function1 function1;
        if (C0RRI.LIZJ(activity, intent, shootWay)) {
            if (System.currentTimeMillis() - j > 500) {
                ToolsLogUtil.i(C1339120kqJ.LIZIZ, "CameraCapturePreOpener NOT_PRE_OPEN START_DELAY");
                return;
            }
            if (intent.hasExtra("creation")) {
                creation = (Creation) intent.getSerializableExtra("creation");
            } else {
                creation = null;
            }
            final C2311801FUh c2311801FUhLIZLLL = VideoRecordNewActivityKotlinAdapterKt.LIZLLL(creation);
            final int iLIZ = C0RRI.LIZ(intent);
            boolean z2 = true;
            if (!ToolsRecordTakePhotoHd.LIZ() || (((Boolean) ToolsRecordHDPhotoOnlyMainShoot.LIZ.getValue()).booleanValue() && C0RE4.LIZ(creation))) {
                z = false;
            } else {
                z = true;
            }
            if (ToolsRecordHDPhotoSwitchByTiming.LIZ()) {
                final boolean z3 = z;
                final Creation creation2 = creation;
                function1 = new Function1() { // from class: X.0RZ6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C702060RYz.LJIIIZ(c2311801FUhLIZLLL, iLIZ, z3, creation2, intent));
                    }
                };
            } else {
                function1 = new Function1() { // from class: X.0RZ9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(z);
                    }
                };
            }
            final AObjectS64S1200000_16 aObjectS64S1200000_16 = new AObjectS64S1200000_16(intent, shootWay, creation, 0);
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(shootWay, "shootWay");
            if (C0RRI.LIZIZ(activity, intent, shootWay)) {
                if (ToolRecordPreInitVeRecorder.LIZ() == 2) {
                    if (ToolRecordPreInitVeRecorder.LIZIZ) {
                        ToolRecordPreInitVeRecorder.LIZIZ = false;
                        Observable.create(new ObservableOnSubscribe() { // from class: X.0Rcf
                            /* JADX WARN: Type inference failed for: r13v0, types: [com.ss.android.ugc.aweme.shortvideo.util.RecordInitUtilsKt$getRecordInitBack$1] */
                            @Override // io.reactivex.ObservableOnSubscribe
                            public final void subscribe(ObservableEmitter<Object> it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                Activity context = activity;
                                final Intent intent2 = intent;
                                Function1<Unit, Boolean> function12 = aObjectS64S1200000_16;
                                Function1<Unit, Boolean> function13 = function1;
                                final ArrayList arrayList = new ArrayList();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                VERecordPreInitManager vERecordPreInitManager = VERecordPreInitManager.LIZ;
                                RecorderContext recorderContext = C703970Rce.LIZIZ(context, intent2, function12, function13);
                                boolean zEnable = CameraKitEnableVEBusinessApi.INSTANCE.enable();
                                Function4<Integer, Integer, Float, Long, Unit> function4 = new Function4<Integer, Integer, Float, Long, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.util.RecordInitUtilsKt$initVeRecorder$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(4);
                                    }

                                    @Override // kotlin.jvm.functions.Function4
                                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Float f, Long l) {
                                        RecordFirstFramePerfMobKt.LIZIZ(num.intValue(), num2.intValue(), f.floatValue(), l.longValue(), arrayList, true);
                                        return Unit.INSTANCE;
                                    }
                                };
                                Intrinsics.checkNotNullParameter(intent2, "intent");
                                ?? r13 = new InterfaceC1764520vuR() { // from class: com.ss.android.ugc.aweme.shortvideo.util.RecordInitUtilsKt$getRecordInitBack$1
                                    @Override // X.InterfaceC1764520vuR
                                    public final void LIZ(VERecorder veRecorder) {
                                        Intrinsics.checkNotNullParameter(veRecorder, "veRecorder");
                                    }

                                    @Override // X.InterfaceC1764520vuR
                                    public final void LIZJ(VERecorder veRecorder) {
                                        Intrinsics.checkNotNullParameter(veRecorder, "veRecorder");
                                    }

                                    @Override // X.InterfaceC1764520vuR
                                    public final void LIZLLL(VERecorder veRecorder) {
                                        Intrinsics.checkNotNullParameter(veRecorder, "veRecorder");
                                    }

                                    @Override // X.InterfaceC1764520vuR
                                    public final void LIZIZ(VERecorder veRecorder) {
                                        Object[] objArr;
                                        Object second;
                                        C698360RKt c698360RKt;
                                        int iLIZ2;
                                        C1392110mDm c1392110mDm;
                                        boolean z4;
                                        FeatureCameraBeauty beauty;
                                        EnableMode enable;
                                        String panel;
                                        Creation creation3;
                                        FeatureConfig featureConfig;
                                        PageCamera pageCamera;
                                        FeatureCamera feature;
                                        ReportModel reportModel;
                                        Intrinsics.checkNotNullParameter(veRecorder, "veRecorder");
                                        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("beauty fake frame, ab=");
                                        Lazy lazy = ToolRecordFakeFrameDriveBeauty.LIZLLL;
                                        sb.append(((Boolean) lazy.getValue()).booleanValue());
                                        ToolsLogUtil.i(c1339120kqJ, "xmq-beauty", StringBuilderCache.release(sb));
                                        if (!((Boolean) lazy.getValue()).booleanValue()) {
                                            return;
                                        }
                                        C690830QwY.LIZ.getClass();
                                        if (!C690830QwY.LIZ()) {
                                            ToolsLogUtil.e(c1339120kqJ, "xmq-beauty", "intercept due to beauty close");
                                            return;
                                        }
                                        if (((Boolean) ToolRecordCameraBackCloseBeauty.LIZ.getValue()).booleanValue() && C699800RQh.LIZ((RecordPresetResource) intent2.getParcelableExtra("record_preset_resource"), intent2)) {
                                            ToolsLogUtil.e(c1339120kqJ, "xmq-beauty", "intercept fake frame due to back camera");
                                            return;
                                        }
                                        String stringExtra = intent2.getStringExtra("shoot_way");
                                        if (stringExtra == null) {
                                            Serializable serializableExtra = intent2.getSerializableExtra("EXTRA_EDIT_REPORT_MODEL");
                                            if ((serializableExtra instanceof ReportModel) && (reportModel = (ReportModel) serializableExtra) != null) {
                                                stringExtra = reportModel.getShootWay();
                                            } else {
                                                stringExtra = null;
                                            }
                                        }
                                        String[] strArr = ToolRecordFakeFrameDriveBeautyShootWay.LIZ;
                                        if (stringExtra != null && (objArr = (Object[]) ToolRecordFakeFrameDriveBeautyShootWay.LIZIZ.getValue()) != null && ArraysKt___ArraysKt.contains((String[]) objArr, stringExtra)) {
                                            if (intent2.hasExtra("creation")) {
                                                Serializable serializableExtra2 = intent2.getSerializableExtra("creation");
                                                if ((serializableExtra2 instanceof Creation) && (creation3 = (Creation) serializableExtra2) != null && (featureConfig = creation3.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null) {
                                                    beauty = feature.getBeauty();
                                                    if (beauty != null) {
                                                        enable = beauty.getEnable();
                                                    }
                                                    if (enable != EnableMode.ENABLEMOEE_FORCE_CLOSE || (beauty != null && (panel = beauty.getPanel()) != null && !StringsKt__StringsKt.isBlank(panel))) {
                                                        ToolsLogUtil.e(c1339120kqJ, "xmq-beauty", "using outer beauty panel setting");
                                                        return;
                                                    }
                                                } else {
                                                    beauty = null;
                                                }
                                                enable = null;
                                                if (enable != EnableMode.ENABLEMOEE_FORCE_CLOSE) {
                                                }
                                                ToolsLogUtil.e(c1339120kqJ, "xmq-beauty", "using outer beauty panel setting");
                                                return;
                                            }
                                            Pair<FetchDataState, Object> value = CkBeautyDataGlobalFetcherDelegate.LIZLLL.getValue();
                                            if (value != null) {
                                                second = value.getSecond();
                                            } else {
                                                second = null;
                                            }
                                            if ((second instanceof C698360RKt) && (c698360RKt = (C698360RKt) second) != null) {
                                                C1392060mDh c1392060mDh = new C1392060mDh("record", new C0RSM());
                                                C705540RfB c705540RfB = new C705540RfB();
                                                ArrayList arrayList2 = new ArrayList();
                                                List<C1391680mD5> list = c698360RKt.LIZ;
                                                ArrayList arrayList3 = new ArrayList();
                                                for (Object obj : list) {
                                                    C1391680mD5 c1391680mD5 = (C1391680mD5) obj;
                                                    String strLJ = c1392060mDh.LJ(c1391680mD5);
                                                    if (strLJ != null) {
                                                        z4 = Boolean.parseBoolean(strLJ);
                                                    } else {
                                                        z4 = Boolean.parseBoolean(c705540RfB.LJ(c1391680mD5));
                                                    }
                                                    if (z4) {
                                                        arrayList3.add(obj);
                                                    }
                                                }
                                                Iterator it2 = arrayList3.iterator();
                                                while (it2.hasNext()) {
                                                    C1391680mD5 c1391680mD52 = (C1391680mD5) it2.next();
                                                    ArrayList arrayList4 = new ArrayList();
                                                    ArrayList arrayList5 = new ArrayList();
                                                    for (C1391640mD1 c1391640mD1 : c1391680mD52.LIZJ) {
                                                        if (c1391640mD1.LJIIJJI()) {
                                                            Iterator<T> it3 = c1391640mD1.LIZJ.iterator();
                                                            while (true) {
                                                                if (it3.hasNext()) {
                                                                    Object next = it3.next();
                                                                    if (((C1391640mD1) next).LJ.LIZ) {
                                                                        if (next != null) {
                                                                            arrayList5.add(next);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            arrayList5.add(c1391640mD1);
                                                        }
                                                    }
                                                    Iterator it4 = arrayList5.iterator();
                                                    while (it4.hasNext()) {
                                                        C1391640mD1 c1391640mD12 = (C1391640mD1) it4.next();
                                                        ArrayList arrayList6 = new ArrayList();
                                                        String str = "";
                                                        if (c1391640mD12.LJIILJJIL()) {
                                                            String unzipPath = c1391640mD12.LIZ.getUnzipPath();
                                                            String extra = c1391640mD12.LIZ.getExtra();
                                                            if (extra != null) {
                                                                str = extra;
                                                            }
                                                            arrayList6.add(new C700880RUl(unzipPath, str, c1391640mD12.LIZ.getEffectId(), c1391640mD12.LIZ.getResourceId()));
                                                        } else {
                                                            List<C1392110mDm> listLIZ = c1391640mD12.LIZLLL.LIZ();
                                                            if (listLIZ != null && (c1392110mDm = (C1392110mDm) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
                                                                iLIZ2 = (int) C1392210mDw.LIZ(c1392110mDm, c1392110mDm.LJI());
                                                            } else {
                                                                iLIZ2 = 0;
                                                            }
                                                            List<C1392110mDm> listLIZ2 = c1391640mD12.LIZLLL.LIZ();
                                                            if (listLIZ2 != null) {
                                                                for (C1392110mDm c1392110mDm2 : listLIZ2) {
                                                                    float fLIZIZ = C1392210mDw.LIZIZ(c1392110mDm2, iLIZ2);
                                                                    String unzipPath2 = c1391640mD12.LIZ.getUnzipPath();
                                                                    String extra2 = c1391640mD12.LIZ.getExtra();
                                                                    if (extra2 == null) {
                                                                        extra2 = "";
                                                                    }
                                                                    arrayList6.add(new C700880RUl(unzipPath2, extra2, c1391640mD12.LIZ.getEffectId(), c1391640mD12.LIZ.getResourceId(), c1392110mDm2.LJFF(), Float.valueOf(fLIZIZ / 100.0f)));
                                                                }
                                                            }
                                                        }
                                                        arrayList4.addAll(arrayList6);
                                                    }
                                                    arrayList2.addAll(arrayList4);
                                                }
                                                ArrayList arrayList7 = new ArrayList();
                                                Iterator it5 = arrayList2.iterator();
                                                while (it5.hasNext()) {
                                                    Object next2 = it5.next();
                                                    if (!Intrinsics.areEqual(((C700880RUl) next2).LJFF, 0.0f)) {
                                                        arrayList7.add(next2);
                                                    }
                                                }
                                                if (arrayList7.isEmpty()) {
                                                    ToolsLogUtil.e(C1339120kqJ.LIZIZ, "xmq-beauty", "beauty composer list is empty");
                                                    return;
                                                }
                                                CKRecordBeautyEffectOperationApi cKRecordBeautyEffectOperationApi = new CKRecordBeautyEffectOperationApi(new C1762050vqS(veRecorder, AFLambdaS314S0000000_16.get$arr$(635), new InterfaceC1764460vuL() { // from class: X.0RfM
                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LIZ() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LIZIZ() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LIZJ() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LIZLLL() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJ() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJFF() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJI() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJII() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJIIIIZZ() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJIIJ() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJIILIIL() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJIILJJIL() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final Function0<VESize.Ratio> LJIILL() {
                                                        return null;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJIILLIIL() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final int LJIIZILJ() {
                                                        return 5;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJIJ() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJIJI() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final Function0<Unit> LJIJJ() {
                                                        return null;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJIJJLI() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final long LJIL() {
                                                        return 0L;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJJ() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJJIFFI() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJJIII() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJJIIJ() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJJIIJZLJL() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJJIIZ() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final Function3<VESize, List<? extends VESize>, Integer, VESize> LJJIIZI() {
                                                        return null;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJJIJ() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean LJJIJIIJI() {
                                                        return true;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final VESize LJJIJIIJIL() {
                                                        return null;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean getEnableAudioRecord() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final int getRotation() {
                                                        return 0;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final SurfaceHolder getSurfaceHolder() {
                                                        return null;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final boolean isAutoPreview() {
                                                        return false;
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final InterfaceC1764530vuS LJIIIZ() {
                                                        return new C705670RfO();
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final InterfaceC1763120vsB LJIIJJI() {
                                                        return new C705690RfQ();
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final Function0<Boolean> LJIIL() {
                                                        return C705680RfP.LIZIZ();
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final InterfaceC1764510vuQ LJJI() {
                                                        return new C705700RfR();
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final Function0<Boolean> LJJII() {
                                                        return C705680RfP.LIZ();
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final IASCameraContext getCameraContext() {
                                                        return new IASCameraContext() { // from class: X.0Rf1
                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final boolean LIZ() {
                                                                return true;
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final int[] LIZJ() {
                                                                return new int[0];
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final boolean LIZLLL() {
                                                                return false;
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final VEDisplaySettings LJ() {
                                                                return null;
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final int LJFF() {
                                                                return 0;
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final boolean LJI() {
                                                                return false;
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final int LJII() {
                                                                return 10;
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final Boolean LJIIIIZZ() {
                                                                return null;
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final int[] LJIIIZ() {
                                                                return null;
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final Boolean LJIIJ() {
                                                                return null;
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final Boolean LJIIL() {
                                                                return null;
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final boolean LJIILIIL() {
                                                                return false;
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final Boolean LJIILJJIL() {
                                                                return null;
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final Boolean LJIILLIIL() {
                                                                return null;
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final int[] getCameraRenderSize() {
                                                                return new int[0];
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final boolean getDontUseVendorCameraType() {
                                                                return false;
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final VECameraSettings.CAMERA_MODE_TYPE getCameraModeType() {
                                                                return VECameraSettings.CAMERA_MODE_TYPE.VIDEO_MODE;
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final AS_CAMERA_LENS_FACING getDefaultCameraFacing() {
                                                                return AS_CAMERA_LENS_FACING.AS_CAMERA_LENS_FRONT;
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final byte LIZIZ() {
                                                                return AS_CAMERA_OPTION_FLAG.AS_OPTION_FLAG_PICTURE_SIZE.getOption();
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final VECameraSettings.PREVIEW_SIZE_STRATEGY LJIIJJI() {
                                                                return IASCameraContext.DefaultImpls.getPreviewSizeStrategy(this);
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final int[] LJIIZILJ() {
                                                                return IASCameraContext.DefaultImpls.getTranslate(this);
                                                            }

                                                            @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                            public final VEDisplaySettings LJIILL(VESize renderSize) {
                                                                Intrinsics.checkNotNullParameter(renderSize, "renderSize");
                                                                return null;
                                                            }
                                                        };
                                                    }

                                                    @Override // X.InterfaceC1764460vuL
                                                    public final Pair<Integer, Integer> getOutputSize() {
                                                        return new Pair<>(576, 1024);
                                                    }
                                                }, new VERecorderComposer(veRecorder)), AFLambdaS314S0000000_16.get$arr$(634));
                                                cKRecordBeautyEffectOperationApi.LIZ();
                                                cKRecordBeautyEffectOperationApi.LJFF(arrayList7, BeautyMemoryPreloadConfig.LIZ(stringExtra));
                                                Lazy lazy2 = ToolRecordFakeFrameDriveBeauty.LIZIZ;
                                                int iIntValue = ((Number) lazy2.getValue()).intValue();
                                                Lazy lazy3 = ToolRecordFakeFrameDriveBeauty.LIZJ;
                                                veRecorder.LIZIZ.preloadEffectWithFakeFrame(iIntValue, ((Boolean) lazy3.getValue()).booleanValue());
                                                C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("pre setComposer frame=");
                                                sb2.append(((Number) lazy2.getValue()).intValue());
                                                sb2.append(",resolutionSize=");
                                                sb2.append(((Boolean) lazy3.getValue()).booleanValue());
                                                sb2.append("  , preloadEffectWithFakeFrame");
                                                ToolsLogUtil.e(c1339120kqJ2, "xmq-beauty", StringBuilderCache.release(sb2));
                                                return;
                                            }
                                            ToolsLogUtil.e(c1339120kqJ, "xmq-beauty", "beauty not pre load");
                                            return;
                                        }
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("intercept due to shootWay=");
                                        sb3.append(stringExtra);
                                        ToolsLogUtil.e(c1339120kqJ, "xmq-beauty", StringBuilderCache.release(sb3));
                                    }
                                };
                                synchronized (vERecordPreInitManager) {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
                                    function4.invoke(2147473561, 0, Float.valueOf(0.0f), Long.valueOf(jCurrentTimeMillis));
                                    function4.invoke(2147473562, 0, Float.valueOf(0.0f), Long.valueOf(System.currentTimeMillis()));
                                    C705580RfF c705580RfF = C705580RfF.LIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("VERecordPreInitManager, init start isBusinessApi=");
                                    sb.append(zEnable);
                                    c705580RfF.logE(StringBuilderCache.release(sb));
                                    if (VERecordPreInitManager.LJ.compareTo(VERecordPreInitManager.Step.STEP_POP) >= 0) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("VERecordPreInitManager, verecord init interceptor due to step=");
                                        sb2.append(VERecordPreInitManager.LJ);
                                        c705580RfF.LIZ(StringBuilderCache.release(sb2));
                                        return;
                                    }
                                    vERecordPreInitManager.LIZLLL(true);
                                    VERecordPreInitManager.LJ = VERecordPreInitManager.Step.STEP_INIT;
                                    if (!zEnable) {
                                        VERecordPreInitManager.LIZIZ(context, recorderContext, jCurrentTimeMillis, function4, r13);
                                    } else {
                                        VERecordPreInitManager.LIZ(context, recorderContext);
                                    }
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("VERecordPreInitManager,isBusinessApi=");
                                    sb3.append(zEnable);
                                    sb3.append(", verecord isInit VERecordPreInitManager end  ");
                                    sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                    c705580RfF.LIZ(StringBuilderCache.release(sb3));
                                    VERecordPreInitManager.LIZLLL.set(true);
                                }
                            }
                        }).subscribeOn(Schedulers.io()).subscribe();
                    }
                } else if (ToolRecordPreInitVeRecorder.LIZ() == 3) {
                    Observable.create(new ObservableOnSubscribe() { // from class: X.0Rcf
                        /* JADX WARN: Type inference failed for: r13v0, types: [com.ss.android.ugc.aweme.shortvideo.util.RecordInitUtilsKt$getRecordInitBack$1] */
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<Object> it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            Activity context = activity;
                            final Intent intent2 = intent;
                            Function1<Unit, Boolean> function12 = aObjectS64S1200000_16;
                            Function1<Unit, Boolean> function13 = function1;
                            final ArrayList<C8182031l> arrayList = new ArrayList();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            VERecordPreInitManager vERecordPreInitManager = VERecordPreInitManager.LIZ;
                            RecorderContext recorderContext = C703970Rce.LIZIZ(context, intent2, function12, function13);
                            boolean zEnable = CameraKitEnableVEBusinessApi.INSTANCE.enable();
                            Function4<Integer, Integer, Float, Long, Unit> function4 = new Function4<Integer, Integer, Float, Long, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.util.RecordInitUtilsKt$initVeRecorder$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(4);
                                }

                                @Override // kotlin.jvm.functions.Function4
                                public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Float f, Long l) {
                                    RecordFirstFramePerfMobKt.LIZIZ(num.intValue(), num2.intValue(), f.floatValue(), l.longValue(), arrayList, true);
                                    return Unit.INSTANCE;
                                }
                            };
                            Intrinsics.checkNotNullParameter(intent2, "intent");
                            ?? r13 = new InterfaceC1764520vuR() { // from class: com.ss.android.ugc.aweme.shortvideo.util.RecordInitUtilsKt$getRecordInitBack$1
                                @Override // X.InterfaceC1764520vuR
                                public final void LIZ(VERecorder veRecorder) {
                                    Intrinsics.checkNotNullParameter(veRecorder, "veRecorder");
                                }

                                @Override // X.InterfaceC1764520vuR
                                public final void LIZJ(VERecorder veRecorder) {
                                    Intrinsics.checkNotNullParameter(veRecorder, "veRecorder");
                                }

                                @Override // X.InterfaceC1764520vuR
                                public final void LIZLLL(VERecorder veRecorder) {
                                    Intrinsics.checkNotNullParameter(veRecorder, "veRecorder");
                                }

                                @Override // X.InterfaceC1764520vuR
                                public final void LIZIZ(VERecorder veRecorder) {
                                    Object[] objArr;
                                    Object second;
                                    C698360RKt c698360RKt;
                                    int iLIZ2;
                                    C1392110mDm c1392110mDm;
                                    boolean z4;
                                    FeatureCameraBeauty beauty;
                                    EnableMode enable;
                                    String panel;
                                    Creation creation3;
                                    FeatureConfig featureConfig;
                                    PageCamera pageCamera;
                                    FeatureCamera feature;
                                    ReportModel reportModel;
                                    Intrinsics.checkNotNullParameter(veRecorder, "veRecorder");
                                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("beauty fake frame, ab=");
                                    Lazy lazy = ToolRecordFakeFrameDriveBeauty.LIZLLL;
                                    sb.append(((Boolean) lazy.getValue()).booleanValue());
                                    ToolsLogUtil.i(c1339120kqJ, "xmq-beauty", StringBuilderCache.release(sb));
                                    if (!((Boolean) lazy.getValue()).booleanValue()) {
                                        return;
                                    }
                                    C690830QwY.LIZ.getClass();
                                    if (!C690830QwY.LIZ()) {
                                        ToolsLogUtil.e(c1339120kqJ, "xmq-beauty", "intercept due to beauty close");
                                        return;
                                    }
                                    if (((Boolean) ToolRecordCameraBackCloseBeauty.LIZ.getValue()).booleanValue() && C699800RQh.LIZ((RecordPresetResource) intent2.getParcelableExtra("record_preset_resource"), intent2)) {
                                        ToolsLogUtil.e(c1339120kqJ, "xmq-beauty", "intercept fake frame due to back camera");
                                        return;
                                    }
                                    String stringExtra = intent2.getStringExtra("shoot_way");
                                    if (stringExtra == null) {
                                        Serializable serializableExtra = intent2.getSerializableExtra("EXTRA_EDIT_REPORT_MODEL");
                                        if ((serializableExtra instanceof ReportModel) && (reportModel = (ReportModel) serializableExtra) != null) {
                                            stringExtra = reportModel.getShootWay();
                                        } else {
                                            stringExtra = null;
                                        }
                                    }
                                    String[] strArr = ToolRecordFakeFrameDriveBeautyShootWay.LIZ;
                                    if (stringExtra != null && (objArr = (Object[]) ToolRecordFakeFrameDriveBeautyShootWay.LIZIZ.getValue()) != null && ArraysKt___ArraysKt.contains((String[]) objArr, stringExtra)) {
                                        if (intent2.hasExtra("creation")) {
                                            Serializable serializableExtra2 = intent2.getSerializableExtra("creation");
                                            if ((serializableExtra2 instanceof Creation) && (creation3 = (Creation) serializableExtra2) != null && (featureConfig = creation3.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null) {
                                                beauty = feature.getBeauty();
                                                if (beauty != null) {
                                                    enable = beauty.getEnable();
                                                }
                                                if (enable != EnableMode.ENABLEMOEE_FORCE_CLOSE || (beauty != null && (panel = beauty.getPanel()) != null && !StringsKt__StringsKt.isBlank(panel))) {
                                                    ToolsLogUtil.e(c1339120kqJ, "xmq-beauty", "using outer beauty panel setting");
                                                    return;
                                                }
                                            } else {
                                                beauty = null;
                                            }
                                            enable = null;
                                            if (enable != EnableMode.ENABLEMOEE_FORCE_CLOSE) {
                                            }
                                            ToolsLogUtil.e(c1339120kqJ, "xmq-beauty", "using outer beauty panel setting");
                                            return;
                                        }
                                        Pair<FetchDataState, Object> value = CkBeautyDataGlobalFetcherDelegate.LIZLLL.getValue();
                                        if (value != null) {
                                            second = value.getSecond();
                                        } else {
                                            second = null;
                                        }
                                        if ((second instanceof C698360RKt) && (c698360RKt = (C698360RKt) second) != null) {
                                            C1392060mDh c1392060mDh = new C1392060mDh("record", new C0RSM());
                                            C705540RfB c705540RfB = new C705540RfB();
                                            ArrayList arrayList2 = new ArrayList();
                                            List<C1391680mD5> list = c698360RKt.LIZ;
                                            ArrayList arrayList3 = new ArrayList();
                                            for (Object obj : list) {
                                                C1391680mD5 c1391680mD5 = (C1391680mD5) obj;
                                                String strLJ = c1392060mDh.LJ(c1391680mD5);
                                                if (strLJ != null) {
                                                    z4 = Boolean.parseBoolean(strLJ);
                                                } else {
                                                    z4 = Boolean.parseBoolean(c705540RfB.LJ(c1391680mD5));
                                                }
                                                if (z4) {
                                                    arrayList3.add(obj);
                                                }
                                            }
                                            Iterator it2 = arrayList3.iterator();
                                            while (it2.hasNext()) {
                                                C1391680mD5 c1391680mD52 = (C1391680mD5) it2.next();
                                                ArrayList arrayList4 = new ArrayList();
                                                ArrayList arrayList5 = new ArrayList();
                                                for (C1391640mD1 c1391640mD1 : c1391680mD52.LIZJ) {
                                                    if (c1391640mD1.LJIIJJI()) {
                                                        Iterator<T> it3 = c1391640mD1.LIZJ.iterator();
                                                        while (true) {
                                                            if (it3.hasNext()) {
                                                                Object next = it3.next();
                                                                if (((C1391640mD1) next).LJ.LIZ) {
                                                                    if (next != null) {
                                                                        arrayList5.add(next);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        arrayList5.add(c1391640mD1);
                                                    }
                                                }
                                                Iterator it4 = arrayList5.iterator();
                                                while (it4.hasNext()) {
                                                    C1391640mD1 c1391640mD12 = (C1391640mD1) it4.next();
                                                    ArrayList arrayList6 = new ArrayList();
                                                    String str = "";
                                                    if (c1391640mD12.LJIILJJIL()) {
                                                        String unzipPath = c1391640mD12.LIZ.getUnzipPath();
                                                        String extra = c1391640mD12.LIZ.getExtra();
                                                        if (extra != null) {
                                                            str = extra;
                                                        }
                                                        arrayList6.add(new C700880RUl(unzipPath, str, c1391640mD12.LIZ.getEffectId(), c1391640mD12.LIZ.getResourceId()));
                                                    } else {
                                                        List<C1392110mDm> listLIZ = c1391640mD12.LIZLLL.LIZ();
                                                        if (listLIZ != null && (c1392110mDm = (C1392110mDm) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
                                                            iLIZ2 = (int) C1392210mDw.LIZ(c1392110mDm, c1392110mDm.LJI());
                                                        } else {
                                                            iLIZ2 = 0;
                                                        }
                                                        List<C1392110mDm> listLIZ2 = c1391640mD12.LIZLLL.LIZ();
                                                        if (listLIZ2 != null) {
                                                            for (C1392110mDm c1392110mDm2 : listLIZ2) {
                                                                float fLIZIZ = C1392210mDw.LIZIZ(c1392110mDm2, iLIZ2);
                                                                String unzipPath2 = c1391640mD12.LIZ.getUnzipPath();
                                                                String extra2 = c1391640mD12.LIZ.getExtra();
                                                                if (extra2 == null) {
                                                                    extra2 = "";
                                                                }
                                                                arrayList6.add(new C700880RUl(unzipPath2, extra2, c1391640mD12.LIZ.getEffectId(), c1391640mD12.LIZ.getResourceId(), c1392110mDm2.LJFF(), Float.valueOf(fLIZIZ / 100.0f)));
                                                            }
                                                        }
                                                    }
                                                    arrayList4.addAll(arrayList6);
                                                }
                                                arrayList2.addAll(arrayList4);
                                            }
                                            ArrayList arrayList7 = new ArrayList();
                                            Iterator it5 = arrayList2.iterator();
                                            while (it5.hasNext()) {
                                                Object next2 = it5.next();
                                                if (!Intrinsics.areEqual(((C700880RUl) next2).LJFF, 0.0f)) {
                                                    arrayList7.add(next2);
                                                }
                                            }
                                            if (arrayList7.isEmpty()) {
                                                ToolsLogUtil.e(C1339120kqJ.LIZIZ, "xmq-beauty", "beauty composer list is empty");
                                                return;
                                            }
                                            CKRecordBeautyEffectOperationApi cKRecordBeautyEffectOperationApi = new CKRecordBeautyEffectOperationApi(new C1762050vqS(veRecorder, AFLambdaS314S0000000_16.get$arr$(635), new InterfaceC1764460vuL() { // from class: X.0RfM
                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LIZ() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LIZIZ() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LIZJ() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LIZLLL() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJ() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJFF() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJI() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJII() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJIIIIZZ() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJIIJ() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJIILIIL() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJIILJJIL() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final Function0<VESize.Ratio> LJIILL() {
                                                    return null;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJIILLIIL() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final int LJIIZILJ() {
                                                    return 5;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJIJ() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJIJI() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final Function0<Unit> LJIJJ() {
                                                    return null;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJIJJLI() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final long LJIL() {
                                                    return 0L;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJJ() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJJIFFI() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJJIII() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJJIIJ() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJJIIJZLJL() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJJIIZ() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final Function3<VESize, List<? extends VESize>, Integer, VESize> LJJIIZI() {
                                                    return null;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJJIJ() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean LJJIJIIJI() {
                                                    return true;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final VESize LJJIJIIJIL() {
                                                    return null;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean getEnableAudioRecord() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final int getRotation() {
                                                    return 0;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final SurfaceHolder getSurfaceHolder() {
                                                    return null;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final boolean isAutoPreview() {
                                                    return false;
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final InterfaceC1764530vuS LJIIIZ() {
                                                    return new C705670RfO();
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final InterfaceC1763120vsB LJIIJJI() {
                                                    return new C705690RfQ();
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final Function0<Boolean> LJIIL() {
                                                    return C705680RfP.LIZIZ();
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final InterfaceC1764510vuQ LJJI() {
                                                    return new C705700RfR();
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final Function0<Boolean> LJJII() {
                                                    return C705680RfP.LIZ();
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final IASCameraContext getCameraContext() {
                                                    return new IASCameraContext() { // from class: X.0Rf1
                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final boolean LIZ() {
                                                            return true;
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final int[] LIZJ() {
                                                            return new int[0];
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final boolean LIZLLL() {
                                                            return false;
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final VEDisplaySettings LJ() {
                                                            return null;
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final int LJFF() {
                                                            return 0;
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final boolean LJI() {
                                                            return false;
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final int LJII() {
                                                            return 10;
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final Boolean LJIIIIZZ() {
                                                            return null;
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final int[] LJIIIZ() {
                                                            return null;
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final Boolean LJIIJ() {
                                                            return null;
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final Boolean LJIIL() {
                                                            return null;
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final boolean LJIILIIL() {
                                                            return false;
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final Boolean LJIILJJIL() {
                                                            return null;
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final Boolean LJIILLIIL() {
                                                            return null;
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final int[] getCameraRenderSize() {
                                                            return new int[0];
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final boolean getDontUseVendorCameraType() {
                                                            return false;
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final VECameraSettings.CAMERA_MODE_TYPE getCameraModeType() {
                                                            return VECameraSettings.CAMERA_MODE_TYPE.VIDEO_MODE;
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final AS_CAMERA_LENS_FACING getDefaultCameraFacing() {
                                                            return AS_CAMERA_LENS_FACING.AS_CAMERA_LENS_FRONT;
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final byte LIZIZ() {
                                                            return AS_CAMERA_OPTION_FLAG.AS_OPTION_FLAG_PICTURE_SIZE.getOption();
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final VECameraSettings.PREVIEW_SIZE_STRATEGY LJIIJJI() {
                                                            return IASCameraContext.DefaultImpls.getPreviewSizeStrategy(this);
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final int[] LJIIZILJ() {
                                                            return IASCameraContext.DefaultImpls.getTranslate(this);
                                                        }

                                                        @Override // com.ss.android.ugc.asve.context.IASCameraContext
                                                        public final VEDisplaySettings LJIILL(VESize renderSize) {
                                                            Intrinsics.checkNotNullParameter(renderSize, "renderSize");
                                                            return null;
                                                        }
                                                    };
                                                }

                                                @Override // X.InterfaceC1764460vuL
                                                public final Pair<Integer, Integer> getOutputSize() {
                                                    return new Pair<>(576, 1024);
                                                }
                                            }, new VERecorderComposer(veRecorder)), AFLambdaS314S0000000_16.get$arr$(634));
                                            cKRecordBeautyEffectOperationApi.LIZ();
                                            cKRecordBeautyEffectOperationApi.LJFF(arrayList7, BeautyMemoryPreloadConfig.LIZ(stringExtra));
                                            Lazy lazy2 = ToolRecordFakeFrameDriveBeauty.LIZIZ;
                                            int iIntValue = ((Number) lazy2.getValue()).intValue();
                                            Lazy lazy3 = ToolRecordFakeFrameDriveBeauty.LIZJ;
                                            veRecorder.LIZIZ.preloadEffectWithFakeFrame(iIntValue, ((Boolean) lazy3.getValue()).booleanValue());
                                            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("pre setComposer frame=");
                                            sb2.append(((Number) lazy2.getValue()).intValue());
                                            sb2.append(",resolutionSize=");
                                            sb2.append(((Boolean) lazy3.getValue()).booleanValue());
                                            sb2.append("  , preloadEffectWithFakeFrame");
                                            ToolsLogUtil.e(c1339120kqJ2, "xmq-beauty", StringBuilderCache.release(sb2));
                                            return;
                                        }
                                        ToolsLogUtil.e(c1339120kqJ, "xmq-beauty", "beauty not pre load");
                                        return;
                                    }
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("intercept due to shootWay=");
                                    sb3.append(stringExtra);
                                    ToolsLogUtil.e(c1339120kqJ, "xmq-beauty", StringBuilderCache.release(sb3));
                                }
                            };
                            synchronized (vERecordPreInitManager) {
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
                                function4.invoke(2147473561, 0, Float.valueOf(0.0f), Long.valueOf(jCurrentTimeMillis));
                                function4.invoke(2147473562, 0, Float.valueOf(0.0f), Long.valueOf(System.currentTimeMillis()));
                                C705580RfF c705580RfF = C705580RfF.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("VERecordPreInitManager, init start isBusinessApi=");
                                sb.append(zEnable);
                                c705580RfF.logE(StringBuilderCache.release(sb));
                                if (VERecordPreInitManager.LJ.compareTo(VERecordPreInitManager.Step.STEP_POP) >= 0) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("VERecordPreInitManager, verecord init interceptor due to step=");
                                    sb2.append(VERecordPreInitManager.LJ);
                                    c705580RfF.LIZ(StringBuilderCache.release(sb2));
                                    return;
                                }
                                vERecordPreInitManager.LIZLLL(true);
                                VERecordPreInitManager.LJ = VERecordPreInitManager.Step.STEP_INIT;
                                if (!zEnable) {
                                    VERecordPreInitManager.LIZIZ(context, recorderContext, jCurrentTimeMillis, function4, r13);
                                } else {
                                    VERecordPreInitManager.LIZ(context, recorderContext);
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("VERecordPreInitManager,isBusinessApi=");
                                sb3.append(zEnable);
                                sb3.append(", verecord isInit VERecordPreInitManager end  ");
                                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                c705580RfF.LIZ(StringBuilderCache.release(sb3));
                                VERecordPreInitManager.LIZLLL.set(true);
                            }
                        }
                    }).subscribeOn(Schedulers.io()).subscribe();
                }
            }
            if (ToolsRecordHDPhotoSwitchByTiming.LIZ() && !LJIIIZ(c2311801FUhLIZLLL, iLIZ, z, creation, intent)) {
                z2 = false;
            }
            C1766180vx7.LIZJ(CameraInitEntrance.LIZ(new AObjectS64S1200000_16(intent, shootWay, creation, 1), function1, C701330RWe.LJIIIIZZ(creation)), iLIZ, C1496380ovx.LIZ("bpea-camera_tools_pre_oncreate_open"), z, ToolsRecordTakePhotoHdPlan.LIZ(), ToolsRecordTakePhotoHDResolution.LIZ(), new AObjectS64S1200000_16(intent, shootWay, creation, 2), z2, new AObjectS287S0000000_16(1), new AObjectS307S0100000_16(activity, 19), new C0QN7());
            return;
        }
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "CameraCapturePreOpener NOT_PRE_OPEN");
    }

    public static Task LIZ(Context context, String str, boolean z, MusicRecommendControl.MusicSource musicSource, String str2) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Context contextLIZLLL = LIZLLL(context);
        if (contextLIZLLL == null) {
            contextLIZLLL = context;
        }
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE_AFTER_5S);
        creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS261S0000000_16(3);
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(contextLIZLLL, 1528, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        LJIIJ();
        Task.callInBackground(new ACallableS0S2411000_16(context, str, z, interfaceC679930QeyLIZ, taskCompletionSource, musicSource, str2, 1));
        return taskCompletionSource.getTask();
    }

    public static void LIZJ(Context context, String str, final Bundle bundle, final TaskCompletionSource<Bundle> taskCompletionSource, Boolean bool) {
        final InterfaceC679930Qey interfaceC679930QeyLIZ;
        final long jCurrentTimeMillis;
        Context contextLIZLLL = LIZLLL(context);
        if (contextLIZLLL == null) {
            contextLIZLLL = context;
        }
        if (bool.booleanValue()) {
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE_AFTER_5S);
            creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS261S0000000_16(1);
            interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(contextLIZLLL, 1527, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
            LJIIJ();
        } else {
            interfaceC679930QeyLIZ = null;
        }
        C0GU1 c0gu1LIZ = EffectPlatformExtension.LIZ(context);
        final boolean zLIZ = C343401Ev.LIZ(bundle.getInt("activity_video_type", -1));
        if (zLIZ) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        C0RRR.LIZ(c0gu1LIZ).fetchEffect(str, "", new InterfaceC431730Gpc() { // from class: X.0Gt8
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
                if (zLIZ) {
                    C03DF.LIZIZ(effect);
                }
            }

            @Override // X.InterfaceC431730Gpc
            public final void LJIIIZ(Effect effect) {
                InterfaceC679930Qey interfaceC679930Qey = interfaceC679930QeyLIZ;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                bundle.putParcelable("first_sticker", effect);
                if (effect.getMusic() != null && !effect.getMusic().isEmpty()) {
                    String strLIZIZ = StickerBindMusicKeva.LIZIZ(effect.getMusic().get(0));
                    if (!TextUtils.isEmpty(strLIZIZ)) {
                        bundle.putString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strLIZIZ);
                    }
                }
                taskCompletionSource.trySetResult(bundle);
                if (zLIZ) {
                    C03DF.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, effect, true);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                Effect effect2 = effect;
                InterfaceC679930Qey interfaceC679930Qey = interfaceC679930QeyLIZ;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                bundle.putParcelable("first_sticker", effect2);
                if (effect2.getMusic() != null && !effect2.getMusic().isEmpty()) {
                    String strLIZIZ = StickerBindMusicKeva.LIZIZ(effect2.getMusic().get(0));
                    if (!TextUtils.isEmpty(strLIZIZ)) {
                        bundle.putString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strLIZIZ);
                    }
                }
                taskCompletionSource.trySetResult(bundle);
                if (zLIZ) {
                    C03DF.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, effect2, false);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult exceptionResult) {
                InterfaceC679930Qey interfaceC679930Qey = interfaceC679930QeyLIZ;
                if (interfaceC679930Qey != null) {
                    interfaceC679930Qey.dismiss();
                }
                if (exceptionResult == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exceptionResult.getException());
                taskCompletionSource.LIZLLL(exceptionResult.getException());
                if (zLIZ) {
                    C03DF.LIZ(effect, System.currentTimeMillis() - jCurrentTimeMillis);
                }
            }
        });
    }

    public static boolean LJIIIZ(C2311801FUh c2311801FUh, int i, boolean z, Creation creation, Intent intent) {
        String id;
        boolean z2;
        RecordPresetResource recordPresetResource;
        CameraComposer camera;
        com.ss.ugc.aweme.creation.camera.Effect effect;
        if (!z) {
            return false;
        }
        if (creation != null && (camera = creation.getCamera()) != null && (effect = camera.getEffect()) != null) {
            id = effect.getId();
        } else {
            id = null;
        }
        if ((id != null && !StringsKt__StringsKt.isBlank(id)) || (intent != null && intent.hasExtra("record_preset_resource") && (recordPresetResource = (RecordPresetResource) intent.getParcelableExtra("record_preset_resource")) != null && recordPresetResource.containsEffect())) {
            z2 = true;
        } else {
            z2 = false;
        }
        String string = C695600RAd.LIZLLL(i, z2).toString();
        ISettingsItem settingItem = c2311801FUh.getSettingItem(CameraSettingsKey.RecordTakePhotoMode);
        if (settingItem == null || !TakePhotoMode.TAKE_PHOTO_HD.toString().equals(settingItem.getValue(string))) {
            return false;
        }
        return true;
    }
}
