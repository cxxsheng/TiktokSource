package X;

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
import Y.AObjectS328S0200000_16;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.common.base.Stopwatch;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.ugc.aweme.PreloadVESoImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.property.EnableDelayOldRecordPrefTask;
import com.ss.android.ugc.aweme.property.EnableInitCameraEarly;
import com.ss.android.ugc.aweme.property.EnableInitCameraEarlyBackground;
import com.ss.android.ugc.aweme.property.MoveRecordActivityCheckEarly;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.services.DecoupleKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsStorage;
import com.ss.android.ugc.aweme.services.effect.EffectService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.ShootScanConfig;
import com.ss.android.ugc.aweme.setting.performance.ToolsRecordTakePhotoHDResolution;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.VideoBindMaterial;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordPermissionActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordPageEnableAndInflater;
import com.ss.android.ugc.aweme.shortvideo.ui.scan.ScanNewActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.task.RecordTaskManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.upload.PublishDiskMonitor;
import com.ss.android.ugc.aweme.shortvideo.util.CameraInitEntrance;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.utils.StickerBindMusicKeva;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.PermissionUtils;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.poi.POIModel;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0RZ0, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RZ0 {
    public static Stopwatch LIZ;
    public static boolean LIZIZ;
    public static final List<Bundle> LIZJ = new ArrayList();
    public static Long LIZLLL = 0L;
    public static C0QSI LJ = null;

    public static void LJI() {
        if (LJ == null) {
            return;
        }
        CreativeMonitorExperiment.LJII("loading_window_show", new AObjectS110S0000000_16(28));
        LIZLLL = Long.valueOf(System.currentTimeMillis());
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

    public static void LJIIIIZZ(Activity activity, Intent intent) {
        if (RecordPageEnableAndInflater.LIZ()) {
            RecordTaskManager.LIZIZ(new C675210QTs(activity));
        }
        if (EnableInitCameraEarly.LIZ() || !ToolsPreloadConfig.LIZ()) {
            C2317371Fga.LJ();
        }
        LIZIZ(activity, intent, new AObjectS188S0200000_16(activity, intent, 6));
    }

    public static void LJIIJ(Intent intent, AVChallenge aVChallenge) {
        if ((!intent.hasExtra("record_preset_resource") && !TextUtils.isEmpty(aVChallenge.musicId)) || !TextUtils.isEmpty(aVChallenge.stickerId)) {
            intent.putExtra("record_preset_resource", (Parcelable) new RecordPresetResource(aVChallenge.stickerId, null, aVChallenge.musicId, null, null, null, null, null, null, null, null, null));
        }
    }

    public static void LJII(Activity activity, Intent intent) {
        boolean z;
        boolean z2;
        if (intent != null && activity != null) {
            boolean zEquals = "shortcut".equals(intent.getStringExtra("shoot_way"));
            if (C692320Qyx.LIZ()) {
                RuntimeBehaviorManager.LIZ("TE");
                if (zEquals) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1188ce, activity);
                    return;
                } else {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1188ca, activity);
                    return;
                }
            }
            if (C2317371Fga.LJJIJLIJ) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1124ae, activity.getApplicationContext());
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
            RuntimeBehaviorManager.LJII("camera_start");
            C0RZB.LIZ = System.currentTimeMillis();
            if (EnableInitCameraEarly.LIZ() || !ToolsPreloadConfig.LIZ()) {
                C2317371Fga.LJ();
            }
            boolean booleanExtra = intent.getBooleanExtra("extra_need_permission_activity", false);
            if (intent.getLongExtra("extra_start_record_time", 0L) == 0) {
                intent.putExtra("extra_start_record_time", System.currentTimeMillis());
            }
            boolean booleanExtra2 = intent.getBooleanExtra("extra_is_simple_shoot_mode", false);
            boolean booleanExtra3 = intent.getBooleanExtra("extra_is_dynamic_record", false);
            CreativePermissionManager.LJJIIJ();
            if (!booleanExtra2 && !booleanExtra3) {
                z = false;
            } else {
                z = true;
            }
            boolean zLIZJ = CreativePermissionManager.LIZJ(1, activity);
            ShootScanConfig shootScanConfig = (ShootScanConfig) intent.getSerializableExtra("shoot_scan_config");
            if ((shootScanConfig == null || !shootScanConfig.getAvoidLogin()) && ((z && !zLIZJ) || CreativeLoginDSLKt.LJIIIIZZ() || booleanExtra)) {
                intent.setClass(activity, VideoRecordPermissionActivity.class);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                return;
            }
            boolean booleanExtra4 = intent.getBooleanExtra("enter_record_directly_from_system", false);
            boolean booleanExtra5 = intent.getBooleanExtra("recreate_record_activity_support", false);
            if (booleanExtra4) {
                RuntimeBehaviorManager.LIZJ("2");
                return;
            }
            if (VideoRecordPermissionActivity.q4(intent) && C0RZI.LIZ()) {
                RuntimeBehaviorManager.LIZLLL("camera_error", "2", "recording");
                return;
            }
            AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).xRtcSDKAbilityService().getClass();
            if (XrtcProxyServiceImpl.LJJIJ().LJIIJJI()) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1124ad, activity.getApplicationContext());
                return;
            }
            if (((C1339650krA) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).xRtcSDKAbilityService()).LIZ()) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1124ac, activity.getApplicationContext());
                return;
            }
            if (C2317371Fga.LJFF()) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1124af, activity.getApplicationContext());
                return;
            }
            C702680RaZ.LIZIZ(intent);
            AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getStickerToFeedService().getClass();
            boolean booleanExtra6 = intent.getBooleanExtra("extra_recreate_record_activity", false);
            if (intent.getBooleanExtra("extra_clear_dialog_show_needed", true) && !intent.getBooleanExtra("extra_allow_multiple_entrance", false) && !booleanExtra6 && !C0RZI.LIZ && !VideoRecordPermissionActivity.n4(intent) && !VideoRecordPermissionActivity.q4(intent) && C0RZI.LIZ() && !booleanExtra5) {
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Recording status:");
                sb.append(C2317371Fga.LIZIZ());
                sb.append(" recreatedSupport: ");
                sb.append(booleanExtra5);
                C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                CreativeMonitorExperiment.LJIIJ("record", new AObjectS110S0000000_16(27));
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1132d6, activity.getApplicationContext());
                RuntimeBehaviorManager.LIZLLL("camera_error", "2", "recording");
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
                    VideoRecordPermissionActivity.l4(activity, intent, new AObjectS328S0200000_16(activity, intent, 1), new AObjectS25S0000000_16(12));
                    return;
                } else {
                    LJIIIIZZ(activity, intent);
                    return;
                }
            }
            CreativeMonitorExperiment.LJIIJ("record", new AObjectS110S0000000_16(24));
            RuntimeBehaviorManager.LIZLLL("camera_error", "2", "publishing");
        }
    }

    public static void LJ(final Activity activity, final Intent intent, List<Bundle> list) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final EditReportModel editReportModelLIZIZ = C702680RaZ.LIZIZ(intent);
        String shootWay = editReportModelLIZIZ.getShootWay();
        if (MoveRecordActivityCheckEarly.LIZ() && !C703240RbT.LIZ(activity, shootWay)) {
            C1G59.LIZJ(C1339120kqJ.LIZIZ, "RecordConditionCheck.check() false");
            C1766180vx7.LIZ();
            C0RZE.LIZ();
            return;
        }
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "goRecordActivityStart");
        }
        long jElapsed = LIZ.elapsed(TimeUnit.MILLISECONDS);
        final Intent intent2 = new Intent(activity, (Class<?>) ScanNewActivity.class);
        intent2.putExtra("tools_intent_session_start_time", System.currentTimeMillis());
        boolean booleanExtra = intent.getBooleanExtra("sticker_pannel_show", false);
        boolean booleanExtra2 = intent.getBooleanExtra("show_effect_panel", false);
        boolean booleanExtra3 = intent.getBooleanExtra("enter_record_from_other_platform", false);
        String stringExtra = intent.getStringExtra("creation_id");
        String enterFrom = editReportModelLIZIZ.getEnterFrom();
        String stringExtra2 = intent.getStringExtra("im_entrance");
        int intExtra = intent.getIntExtra("draft_to_edit_from", 0);
        if (EnableDelayOldRecordPrefTask.LIZ()) {
            C702720Rad.LIZ();
        }
        if (booleanExtra3) {
            C701690RXo.LJ().LJI(null, false);
            C701580RXd.LIZ = null;
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        intent2.putExtra("sticker_pannel_show", booleanExtra);
        intent2.putExtra("show_effect_panel", booleanExtra2);
        intent2.putExtra("enter_record_from_other_platform", booleanExtra3);
        intent2.putExtra("draft_to_edit_from", intExtra);
        intent2.putExtra("star_atlas_object", intent.getStringExtra("star_atlas_object"));
        if (!TextUtils.isEmpty(stringExtra2)) {
            intent2.putExtra("im_entrance", stringExtra2);
        }
        if (list != null) {
            Iterator<Bundle> it = list.iterator();
            while (it.hasNext()) {
                intent2.putExtras(it.next());
            }
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            intent2.putExtras(extras);
        }
        if (TextUtils.isEmpty(shootWay)) {
            editReportModelLIZIZ.setShootWay("no_shoot_way");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = UUID.randomUUID().toString();
            intent2.putExtra("creation_id", stringExtra);
        }
        C424420Gdp.LIZ = new C424410Gdo(shootWay, stringExtra, enterFrom);
        PublishDiskMonitor.LIZLLL(stringExtra);
        RecordTaskManager.LIZIZ(new C0RZA());
        intent2.putExtra("extra_start_record_download_res_time", jElapsed);
        intent2.putExtra("duet_origin", intent.getStringExtra("duet_origin"));
        intent2.putExtra("lynx_debug_url", intent.getStringExtra("lynx_debug_url"));
        C702680RaZ.LJIIIIZZ(intent2, editReportModelLIZIZ);
        final long jCurrentTimeMillis3 = System.currentTimeMillis();
        TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable(activity, intent2, editReportModelLIZIZ, intent, jCurrentTimeMillis2, jCurrentTimeMillis, jCurrentTimeMillis3) { // from class: X.0RZ2
            public final /* synthetic */ Activity a;
            public final /* synthetic */ Intent b;
            public final /* synthetic */ EditReportModel c;
            public final /* synthetic */ Intent d;

            @Override // java.lang.Runnable
            public final void run() {
                final Activity activity2 = this.a;
                final Intent intent3 = this.b;
                final EditReportModel editReportModel = this.c;
                Intent intent4 = this.d;
                if (EnableInitCameraEarly.LIZ()) {
                    C1766180vx7.LJI = false;
                    final long jCurrentTimeMillis4 = System.currentTimeMillis();
                    if (EnableInitCameraEarlyBackground.LIZ()) {
                        Function0 function0 = new Function0() { // from class: X.0RZ4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Activity activity3 = activity2;
                                Intent intent5 = intent3;
                                EditReportModel editReportModel2 = editReportModel;
                                C0RZ0.LJFF(editReportModel2.getShootWay(), jCurrentTimeMillis4, activity3, intent5);
                                return Unit.INSTANCE;
                            }
                        };
                        TransmitHandler transmitHandler = ThreadExtensionKt.LIZ;
                        ThreadExtensionKt.LIZIZ(function0);
                    } else {
                        C0RZ0.LJFF(editReportModel.getShootWay(), jCurrentTimeMillis4, activity2, intent3);
                    }
                } else {
                    ToolsLogUtil.d(C1339120kqJ.LIZIZ, "CameraCapturePreOpener NOT PRE OPEN ab");
                }
                intent3.putExtra("extra_record_start_activity_time", System.currentTimeMillis());
                AVPerformance aVPerformance = AVPerformance.a;
                aVPerformance.step("av_video_record_init", "open VideoRecordNewActivity");
                System.currentTimeMillis();
                C756900Tfp.LIZ().LJIILL(activity2, intent3);
                BaseShareContext baseShareContext = (BaseShareContext) intent4.getSerializableExtra("extra_share_context");
                if (baseShareContext != null && baseShareContext.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_RECORD) {
                    activity2.finish();
                }
                if (!RecordComponentsPerfExperiment.LIZ()) {
                    aVPerformance.step("av_video_record_init", "goRecordActivityEnd");
                }
                System.currentTimeMillis();
            }
        });
    }

    public static void LIZIZ(final Activity activity, Intent intent, Function1<List<Bundle>, Unit> function1) {
        String strOptString;
        boolean z;
        boolean z2;
        C0QSI c0qsi;
        String str;
        Task task;
        Task task2;
        Task task3;
        int i;
        String str2;
        String mid;
        System.currentTimeMillis();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.sca3", "fetd", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            strOptString = null;
        }
        if (!TextUtils.isEmpty(strOptString)) {
            stringExtra3 = strOptString;
        }
        String stringExtra6 = intent.getStringExtra("music_id");
        final String stringExtra7 = intent.getStringExtra("extra_bind_mv_id");
        String stringExtra8 = intent.getStringExtra("direct_use_sticker_music");
        POIModel pOIModel = (POIModel) intent.getParcelableExtra("poi_struct_in_tools_line");
        EditReportModel editReportModelLIZIZ = C702680RaZ.LIZIZ(intent);
        boolean booleanExtra2 = intent.getBooleanExtra("enter_record_from_other_platform", false);
        Effect effect = (Effect) intent.getParcelableExtra("first_sticker");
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
                if (!CollectionUtils.isEmpty(aVNationalTask.getStickerIds()) && !TextUtils.isEmpty(aVNationalTask.getStickerIds().get(0))) {
                    stringExtra = aVNationalTask.getStickerIds().get(0);
                }
                if (!CollectionUtils.isEmpty(aVNationalTask.getConnectMusic()) && !TextUtils.isEmpty(aVNationalTask.getConnectMusic().get(0).getMid())) {
                    stringExtra6 = aVNationalTask.getConnectMusic().get(0).getMid();
                    intent.putExtra("is_forced_music_from_show_way", "task_platform");
                }
            }
            if (!CollectionUtils.isEmpty(aVNationalTask.getMvIds()) && !TextUtils.isEmpty(aVNationalTask.getMvIds().get(0))) {
                stringExtra7 = aVNationalTask.getMvIds().get(0);
            }
            if (aVNationalTask.getAnchor() != null) {
                aVNationalTask.getHasShoppingCartAuthority();
                aVNationalTask.isLimited();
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
        AContinuationS661S0100000_9 aContinuationS661S0100000_9 = new AContinuationS661S0100000_9(activity, 10);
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
            arrayList.add(LJIIIZ(activity, effect.getId(), new TaskCompletionSource(), null).continueWithTask(aContinuationS661S0100000_9));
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
            C702220RZp.LIZ(aVChallenge);
            boolean booleanExtra6 = intent.getBooleanExtra("extra_is_simple_shoot_mode", false);
            if (!booleanExtra5) {
                if (!booleanExtra6) {
                    LJIIJ(intent, aVChallenge);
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
                            Task.call(new ACallableS112S0200000_16(activity, c0gu1LIZ, 3), ExecutorC703230RbS.b);
                            Activity activityLIZLLL = LIZLLL(activity);
                            if (activityLIZLLL == null) {
                                activityLIZLLL = activity;
                            }
                            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE_AFTER_5S);
                            creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS261S0000000_16(2);
                            final InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activityLIZLLL, 1523, creativeStyleProgressBuilder);
                            interfaceC679930QeyLIZ.show();
                            LJI();
                            c0gu1LIZ.LJIIJJI(str3, null, new IFetchEffectListener() { // from class: X.0RTu
                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                                public final void onStart(Effect effect2) {
                                }

                                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                public final void onSuccess(Effect effect2) {
                                    Effect effect3 = effect2;
                                    if (effect3 != null && !TextUtils.isEmpty(effect3.getId()) && C700600RTj.LIZ.LIZ(effect3.getId())) {
                                        C0RZ0.LJIIIZ(activity, effect3.getId(), taskCompletionSource2, interfaceC679930QeyLIZ);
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
                EffectService.getInstance().createMvEffectPlatform(activity).LJIIJJI(stringExtra7, null, new IFetchEffectListener() { // from class: X.0GtB
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect3) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect3) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putBoolean("reuse_mvtheme_enter", true);
                        bundle3.putString("extra_bind_mv_id", stringExtra7);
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
            for (int i2 = 0; i2 < iMin; i2++) {
                String str4 = strArrSplit[i2];
                if (!TextUtils.isEmpty(str4)) {
                    arrayList2.add(Task.callInBackground(new ACallableS6S1000000_16(str4, 1)));
                }
            }
            Task.whenAllResult(arrayList2).continueWith(new AContinuationS28S0210000_16(taskCompletionSource5, activity, booleanExtra, 0), Task.BACKGROUND_EXECUTOR);
            arrayList.add(taskCompletionSource5.getTask().continueWithTask(aContinuationS661S0100000_9));
        } else if (!TextUtils.isEmpty(stringExtra3)) {
            TaskCompletionSource taskCompletionSource6 = new TaskCompletionSource();
            Task.callInBackground(new ACallableS0S1210000_16(stringExtra3, activity, taskCompletionSource6, booleanExtra, 1));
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
                    c0qsi = null;
                    MusicRecommendControl.LIZLLL(MusicRecommendControl.MusicSource.KIND_EFFECT, aVMusicLJJIIJZLJL2, null);
                    bundle3.putString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, stringExtra9);
                } else {
                    c0qsi = null;
                }
                taskCompletionSource7.trySetResult(bundle3);
                arrayList.add(taskCompletionSource7.getTask().continueWithTask(aContinuationS661S0100000_9));
            } else {
                c0qsi = null;
                arrayList.add(LIZ(activity, stringExtra8, false, MusicRecommendControl.MusicSource.KIND_EFFECT, null).continueWithTask(aContinuationS661S0100000_9));
            }
        } else {
            c0qsi = null;
        }
        if (stringExtra == null && stringExtra6 == null) {
            LJ = c0qsi;
        } else {
            C0QSI c0qsi2 = new C0QSI();
            LJ = c0qsi2;
            c0qsi2.LIZ = editReportModelLIZIZ.getEnterFrom();
            LJ.LIZIZ = editReportModelLIZIZ.getShootWay();
            C0QSI c0qsi3 = LJ;
            c0qsi3.LIZJ = stringExtra;
            c0qsi3.LIZLLL = stringExtra6;
        }
        if (CollectionUtils.isEmpty(arrayList)) {
            function1.invoke(c0qsi);
        } else {
            Task.whenAllResult(arrayList).continueWith(new AContinuationS665S0100000_16(function1, 6), Task.UI_THREAD_EXECUTOR);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Task<Bundle> LJIIIZ(Context context, String str, TaskCompletionSource<Bundle> taskCompletionSource, InterfaceC679930Qey interfaceC679930Qey) {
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
        Task.callInBackground(new ACallableS0S1400000_16(mapLIZIZ, str, taskCompletionSource, interfaceC679930Qey, c0gu1LIZ, 1));
        return taskCompletionSource.getTask();
    }

    public static void LJFF(String str, long j, Activity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (CreativePermissionManager.LJ(41, activity)) {
            RecordConfig.Companion companion = RecordConfig.Companion;
            C696880RFb.LIZ.getClass();
            if (companion.isOpenCameraTab(C696880RFb.LIZ(intent, str)) && EnableInitCameraEarly.LIZ() && intent.getIntExtra("retake_shoot_mode", -1) != 1) {
                if (System.currentTimeMillis() - j > 500) {
                    ToolsLogUtil.d(C1339120kqJ.LIZIZ, "CameraCapturePreOpener NOT_PRE_OPEN START_DELAY");
                    return;
                } else {
                    C2311791FUg.LIZJ(null, new C0R7M(), new Function2() { // from class: X.1FUX
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((List) obj).add(new C1FUW((ISettingsStorage) obj2));
                            return Unit.INSTANCE;
                        }
                    });
                    C1766180vx7.LIZJ(CameraInitEntrance.LIZ(null, null, null), C0RRI.LIZ(intent), C1496380ovx.LIZ("bpea-camera_tools_pre_oncreate_open"), false, false, ToolsRecordTakePhotoHDResolution.LIZ(), null, false, null, null, null);
                    return;
                }
            }
        }
        ToolsLogUtil.d(C1339120kqJ.LIZIZ, "CameraCapturePreOpener NOT_PRE_OPEN");
    }

    public static Task LIZ(Context context, String str, boolean z, MusicRecommendControl.MusicSource musicSource, String str2) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Context contextLIZLLL = LIZLLL(context);
        if (contextLIZLLL == null) {
            contextLIZLLL = context;
        }
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE_AFTER_5S);
        creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS261S0000000_16(5);
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(contextLIZLLL, 1528, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        LJI();
        Task.callInBackground(new ACallableS0S2411000_16(context, str, z, interfaceC679930QeyLIZ, taskCompletionSource, musicSource, str2, 0));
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
            creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS261S0000000_16(4);
            interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(contextLIZLLL, 1527, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
            LJI();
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
        C0RRR.LIZ(c0gu1LIZ).fetchEffect(str, "", new InterfaceC431730Gpc() { // from class: X.0Gt9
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
}
