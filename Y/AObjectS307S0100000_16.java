package Y;

import X.C0RA8;
import X.C0RWC;
import X.C0RZ0;
import X.C0RZE;
import X.C0TH7;
import X.C1339120kqJ;
import X.C1476405jT;
import X.C1764470vuM;
import X.C1764500vuP;
import X.C1773190w8Q;
import X.C1FEZ;
import X.C1I8S;
import X.C1I8U;
import X.C1IAO;
import X.C2182511ANa;
import X.C2182521ANb;
import X.C2371509Aw;
import X.C420420GTt;
import X.C430240GnD;
import X.C695070R8c;
import X.C698090RJs;
import X.C702060RYz;
import X.C703670RcA;
import X.C703680RcB;
import X.C703870RcU;
import X.C704070Rco;
import X.C705580RfF;
import X.C732210Sh6;
import X.InterfaceC1764460vuL;
import X.InterfaceC690230Qva;
import X.RunnableC754410Tbo;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.asve.constant.AS_ENCODE_PROFILE;
import com.ss.android.ugc.asve.context.PreviewSize;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.property.ToolCameraGLDecouple;
import com.ss.android.ugc.aweme.property.ToolRecordOptFirstFrame;
import com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewGraphTrigger;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.record.ASRecorderWorkspaceProvider;
import com.ss.android.ugc.aweme.shortvideo.record.RecorderContext;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordPermissionActivity;
import com.ss.android.ugc.aweme.shortvideo.util.CameraInitEntrance;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.story.shootvideo.IMEditActivity;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.dynamic.ui.DynamicRecordPermissionActivity;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.VESize;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class AObjectS307S0100000_16 implements Function1 {
    public final int $t;
    public Object l0;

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
            default:
                return null;
        }
    }

    public AObjectS307S0100000_16(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$6(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        ((Runnable) aObjectS307S0100000_16.l0).run();
        return null;
    }

    public static final Object invoke$8(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        return C703670RcA.K1((ObjectContainer) aObjectS307S0100000_16.l0);
    }

    public static final Object invoke$12(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        SmartRouter.buildRoute(((C0TH7) aObjectS307S0100000_16.l0).getActivity(), (String) obj).open();
        return Unit.INSTANCE;
    }

    public static final Object invoke$14(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        PreviewSize previewSize = (PreviewSize) aObjectS307S0100000_16.l0;
        ((VECameraSettings.Builder) obj).setPreviewSize(previewSize.getWidth(), previewSize.getHeight());
        return Unit.INSTANCE;
    }

    public static final Object invoke$15(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        VESize vESize = ((C703680RcB) aObjectS307S0100000_16.l0).r4;
        ((VECameraSettings.Builder) obj).setPreviewSize(vESize.width, vESize.height);
        return Unit.INSTANCE;
    }

    public static final Object invoke$20(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        C695070R8c c695070R8c = (C695070R8c) aObjectS307S0100000_16.l0;
        InterfaceC690230Qva interfaceC690230Qva = (InterfaceC690230Qva) obj;
        c695070R8c.getClass();
        if (interfaceC690230Qva != null && interfaceC690230Qva.getObjectContainer() != null) {
            c695070R8c.k = interfaceC690230Qva.getObjectContainer();
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$23(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        C0RWC c0rwc = (C0RWC) aObjectS307S0100000_16.l0;
        c0rwc.getClass();
        C1476405jT.LIZ.LIZ();
        FragmentActivity fragmentActivity = c0rwc.LIZJ;
        CukaieToast.LJ.getClass();
        C1773190w8Q.LIZ(R.string.__res_0x7f112a80, 0, fragmentActivity).LIZ();
        return null;
    }

    public static final Object invoke$4(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        AtomicLong atomicLong = (AtomicLong) aObjectS307S0100000_16.l0;
        TimeSpeedModelExtension timeSpeedModelExtension = (TimeSpeedModelExtension) obj;
        if (timeSpeedModelExtension != null && timeSpeedModelExtension.getLibraryVideo() != null) {
            atomicLong.addAndGet(timeSpeedModelExtension.getLibraryVideo().getAudioDuration().longValue());
            return null;
        }
        return null;
    }

    public static final Object invoke$7(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        PreviewSize previewSize = (PreviewSize) aObjectS307S0100000_16.l0;
        ((VECameraSettings.Builder) obj).setPreviewSize(previewSize.getWidth(), previewSize.getHeight());
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        VESize vESize = ((C703670RcA) aObjectS307S0100000_16.l0).u4;
        ((VECameraSettings.Builder) obj).setPreviewSize(vESize.width, vESize.height);
        return Unit.INSTANCE;
    }

    public static final Object invoke$11(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        VideoRecordPermissionActivity videoRecordPermissionActivity = (VideoRecordPermissionActivity) aObjectS307S0100000_16.l0;
        videoRecordPermissionActivity.getClass();
        C2371509Aw c2371509AwLJ = CreativeLoginDSLKt.LJ((C420420GTt) obj, new C430240GnD(videoRecordPermissionActivity, "", "schema_record", (Bundle) null));
        CreativeLoginDSLKt.LIZJ(c2371509AwLJ, new AObjectS496S0100000_16(videoRecordPermissionActivity, 21));
        CreativeLoginDSLKt.LIZIZ(c2371509AwLJ, new AObjectS496S0100000_16(videoRecordPermissionActivity, 22));
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        VideoPublishActivity videoPublishActivity = (VideoPublishActivity) aObjectS307S0100000_16.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("creation_id", videoPublishActivity.f.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_way", videoPublishActivity.f.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("draft_id", videoPublishActivity.f.getEditReportModel().getDraftId());
        return null;
    }

    public static final Object invoke$2(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) throws JSONException {
        C732210Sh6 c732210Sh6 = (C732210Sh6) aObjectS307S0100000_16.l0;
        JSONObject jSONObject = (JSONObject) obj;
        c732210Sh6.getClass();
        try {
            jSONObject.put("mVoiceVolume", c732210Sh6.LJII);
            jSONObject.put("mMusicVolume", c732210Sh6.LJI);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.h.vol3", "lamvocha21", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$22(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        DynamicRecordPermissionActivity dynamicRecordPermissionActivity = (DynamicRecordPermissionActivity) aObjectS307S0100000_16.l0;
        dynamicRecordPermissionActivity.getClass();
        C2371509Aw c2371509AwLJ = CreativeLoginDSLKt.LJ((C420420GTt) obj, new C430240GnD(dynamicRecordPermissionActivity, "", "dynamic_record", (Bundle) null));
        CreativeLoginDSLKt.LIZJ(c2371509AwLJ, new AObjectS496S0100000_16(dynamicRecordPermissionActivity, 30));
        CreativeLoginDSLKt.LIZIZ(c2371509AwLJ, new AObjectS496S0100000_16(dynamicRecordPermissionActivity, 31));
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        C703870RcU c703870RcU = (C703870RcU) aObjectS307S0100000_16.l0;
        Pair pair = (Pair) obj;
        Function2<? super C0RA8<?>, ? super InterfaceC1764460vuL, Unit> function2 = c703870RcU.x1.LIZ.LIZJ;
        if (function2 != null && pair != null) {
            ICaptureSessionContext iCaptureSessionContext = (ICaptureSessionContext) pair.getSecond();
            RecorderContext origin = c703870RcU.p2;
            Intrinsics.checkNotNullParameter(iCaptureSessionContext, "<this>");
            Intrinsics.checkNotNullParameter(origin, "origin");
            function2.invoke(pair.getFirst(), new C1764470vuM(iCaptureSessionContext, origin));
            return null;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        C2182521ANb c2182521ANb = (C2182521ANb) aObjectS307S0100000_16.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("creation_id", c2182521ANb.a.LIZ.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_way", c2182521ANb.a.LIZ.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("draft_id", c2182521ANb.a.LIZ.getEditReportModel().getDraftId());
        eventMapBuilder.appendParam("tab_name", c2182521ANb.a.LJJJIL);
        eventMapBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(c2182521ANb.a.LIZ));
        return null;
    }

    public static final Object invoke$10(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        VideoRecordPermissionActivity videoRecordPermissionActivity = (VideoRecordPermissionActivity) aObjectS307S0100000_16.l0;
        List<Bundle> list = (List) obj;
        AVChallenge aVChallenge = null;
        if (list != null) {
            videoRecordPermissionActivity.getClass();
            if (list.size() > 0) {
                for (Bundle bundle : list) {
                    if (aVChallenge == null || TextUtils.isEmpty(aVChallenge.activityCreationSchema)) {
                        aVChallenge = (AVChallenge) bundle.getParcelable("extra_open_record_challenge");
                    }
                }
            }
        }
        Intent intent = videoRecordPermissionActivity.getIntent();
        if (aVChallenge != null && !intent.getBooleanExtra("extra_is_dynamic_record", false) && !intent.getBooleanExtra("extra_is_dynamic_record", false)) {
            C702060RYz.LJIILLIIL(intent, aVChallenge);
        }
        if (list != C702060RYz.LIZJ) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            intent.putExtra("sc_activity", false);
            C702060RYz.LJI(videoRecordPermissionActivity, intent, list);
        }
        videoRecordPermissionActivity.finish();
        return Unit.INSTANCE;
    }

    public static final Object invoke$16(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) throws JSONException {
        C703680RcB c703680RcB = (C703680RcB) aObjectS307S0100000_16.l0;
        JSONObject jSONObject = (JSONObject) obj;
        c703680RcB.getClass();
        try {
            jSONObject.put("camera_surface_view_size", "w = " + c703680RcB.G().getWidth() + "   h = " + c703680RcB.G().getHeight());
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.sca.sca2", "lambda$handleSurfaceCreated$24", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$18(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        VideoRecordPermissionActivity videoRecordPermissionActivity = (VideoRecordPermissionActivity) aObjectS307S0100000_16.l0;
        List<Bundle> list = (List) obj;
        AVChallenge aVChallenge = null;
        if (list != null) {
            videoRecordPermissionActivity.getClass();
            if (list.size() > 0) {
                for (Bundle bundle : list) {
                    if (aVChallenge == null || TextUtils.isEmpty(aVChallenge.activityCreationSchema)) {
                        aVChallenge = (AVChallenge) bundle.getParcelable("extra_open_record_challenge");
                    }
                }
            }
        }
        Intent intent = videoRecordPermissionActivity.getIntent();
        if (aVChallenge != null && !intent.getBooleanExtra("extra_is_dynamic_record", false) && !intent.getBooleanExtra("extra_is_dynamic_record", false)) {
            C0RZ0.LJIIJ(intent, aVChallenge);
        }
        if (list != C0RZ0.LIZJ) {
            C0RZ0.LJ(videoRecordPermissionActivity, intent, list);
        }
        videoRecordPermissionActivity.finish();
        return Unit.INSTANCE;
    }

    public static final Object invoke$19(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        Activity activity = (Activity) aObjectS307S0100000_16.l0;
        VECameraCapture cameraCapture = (VECameraCapture) obj;
        if (((Boolean) ToolCameraGLDecouple.LIZ.getValue()).booleanValue()) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(cameraCapture, "cameraCapture");
            ToolsLogUtil.e(C1339120kqJ.LIZIZ, "VERecorderGlobalManager", "preStartCameraPreview");
            VESDK.enableRefactorRecorder(true);
            VESDK.enableAudioCapture(true);
            VERecorder vERecorder = new VERecorder(new C1764500vuP(new ASRecorderWorkspaceProvider(C1FEZ.LIZ())), activity.getApplicationContext());
            vERecorder.LJIILJJIL(cameraCapture, false);
            synchronized (C0RZE.class) {
                C705580RfF c705580RfF = C705580RfF.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VERecorderGlobalManager setRecorder ");
                sb.append(vERecorder);
                c705580RfF.logE(StringBuilderCache.release(sb));
                C0RZE.LIZ = vERecorder;
            }
            return null;
        }
        return null;
    }

    public static final Object invoke$21(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        IMEditActivity iMEditActivity = (IMEditActivity) aObjectS307S0100000_16.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        int i = IMEditActivity.f12877t;
        iMEditActivity.getClass();
        eventMapBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilder.appendParam("shoot_way", iMEditActivity.f12878m.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("creation_id", iMEditActivity.f12878m.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(iMEditActivity.f12878m));
        eventMapBuilder.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(iMEditActivity.f12878m));
        eventMapBuilder.appendParam("is_multi_content", MobUtilsKt.LJJJJLL(iMEditActivity.f12878m));
        return null;
    }

    public static final Object invoke$5(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) throws JSONException {
        C703670RcA c703670RcA = (C703670RcA) aObjectS307S0100000_16.l0;
        JSONObject jSONObject = (JSONObject) obj;
        c703670RcA.getClass();
        try {
            jSONObject.put("camera_surface_view_size", "w = " + c703670RcA.G().getWidth() + "   h = " + c703670RcA.G().getHeight());
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com3.awe9", "lambda$handleSurfaceCreated$36", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$0(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        C2182511ANa c2182511ANa = (C2182511ANa) aObjectS307S0100000_16.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("creation_id", c2182511ANa.LIZ.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_way", c2182511ANa.LIZ.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("draft_id", c2182511ANa.LIZ.getEditReportModel().getDraftId());
        eventMapBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(c2182511ANa.LIZ));
        eventMapBuilder.appendParam("enter_from", "video_edit_page");
        if (c2182511ANa.LIZ.mEffectList != null) {
            StringBuilder sb = new StringBuilder();
            Iterator<EffectPointModel> it = c2182511ANa.LIZ.mEffectList.iterator();
            while (it.hasNext()) {
                EffectPointModel next = it.next();
                if (!TextUtils.isEmpty(next.getName())) {
                    sb.append(next.getName());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            if (sb.length() > 0) {
                eventMapBuilder.appendParam("effect_name", sb.substring(0, sb.length() - 1));
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object invoke$17(AObjectS307S0100000_16 aObjectS307S0100000_16, Object obj) {
        ObjectContainer objectContainer = (ObjectContainer) aObjectS307S0100000_16.l0;
        RecorderContext recorderContext = (RecorderContext) obj;
        ((Activity) objectContainer.LJII(null, AppCompatActivity.class)).getApplication();
        recorderContext.LIZLLL = true;
        C698090RJs c698090RJsLIZ = CameraInitEntrance.LIZ(null, null, null);
        Intrinsics.checkNotNullParameter(c698090RJsLIZ, "<set-?>");
        recorderContext.LJFF = c698090RJsLIZ;
        recorderContext.LJIILJJIL.LIZIZ = ABManager.getInstance().getBooleanValue(true, "use_enhance_volume", 31744, false);
        float fFloatValue = new C1I8S().LIZ().floatValue();
        int iIntValue = new C1I8U().LIZ().intValue();
        AS_ENCODE_PROFILE as_encode_profileLIZ = new C1IAO().LIZ();
        C704070Rco c704070Rco = recorderContext.LJIILJJIL;
        c704070Rco.LIZJ = fFloatValue * 4.0f;
        c704070Rco.LJ = iIntValue;
        Intrinsics.checkNotNullParameter(as_encode_profileLIZ, "<set-?>");
        c704070Rco.LIZLLL = as_encode_profileLIZ;
        recorderContext.LJIILLIIL = true;
        recorderContext.LJIJJ = ToolRecordOptFirstFrame.LIZ();
        recorderContext.LJIJI = new AObjectS25S0000000_16(8);
        recorderContext.LJIIZILJ = true;
        recorderContext.LJIJ = true;
        recorderContext.LJJIIZI = SearchVisionScanNewGraphTrigger.INSTANCE.getEnable();
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        VideoQualityWatchDog.LJIILJJIL(new RunnableC754410Tbo(recorderContext, (ShortVideoContext) objectContainer.LJII(null, ShortVideoContext.class)));
        if (!RecordComponentsPerfExperiment.LIZ()) {
            AVPerformance.a.step("av_video_record_init", "CameraCoreComponent#recordConfig");
        }
        return Unit.INSTANCE;
    }
}
