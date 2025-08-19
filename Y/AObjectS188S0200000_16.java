package Y;

import X.C0R56;
import X.C0R57;
import X.C0R91;
import X.C0RZ0;
import X.C2182511ANa;
import X.C2311791FUg;
import X.C2311801FUh;
import X.C694190R4s;
import X.C694440R5r;
import X.C695260R8v;
import X.C695270R8w;
import X.C695600RAd;
import X.C702060RYz;
import X.C765560Ttn;
import X.InterfaceC699930RQu;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.asve.recorder.RecorderConcatResult;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.asve.wrap.model.IRecordData;
import com.ss.android.ugc.asve.wrap.model.IRecordSegmentData;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.record.TakePhotoMode;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public class AObjectS188S0200000_16 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static final Object invoke$3(AObjectS188S0200000_16 aObjectS188S0200000_16, Object obj) {
        C694190R4s c694190R4s = (C694190R4s) aObjectS188S0200000_16.l0;
        TimonTransmit.android_app_Activity_runOnUiThread(c694190R4s.LIZ, new ARunnableS80S0300000_16((Integer) obj, c694190R4s, (C0R56) aObjectS188S0200000_16.l1, 1));
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS188S0200000_16 aObjectS188S0200000_16, Object obj) {
        Activity activity = (Activity) aObjectS188S0200000_16.l0;
        Intent intent = (Intent) aObjectS188S0200000_16.l1;
        List<Bundle> list = (List) obj;
        if (list != C0RZ0.LIZJ) {
            C0RZ0.LJ(activity, intent, list);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$10(AObjectS188S0200000_16 aObjectS188S0200000_16, Object obj) {
        C695260R8v c695260R8v = (C695260R8v) aObjectS188S0200000_16.l0;
        C0R91 c0r91 = (C0R91) aObjectS188S0200000_16.l1;
        RecorderConcatResult recorderConcatResult = (RecorderConcatResult) obj;
        c695260R8v.getClass();
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraVideoRecorder executeAsync concatasync result ");
        sb.append(recorderConcatResult.a);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CameraVideoRecorder$VideoConcatenationTask_lambda$executeAsync$1");
        transmitHandler.post(new ARunnableS80S0300000_16(c0r91, c695260R8v, recorderConcatResult, 2));
        return Unit.INSTANCE;
    }

    public static final Object invoke$11(AObjectS188S0200000_16 aObjectS188S0200000_16, Object obj) {
        C695260R8v c695260R8v = (C695260R8v) aObjectS188S0200000_16.l0;
        C0R91 c0r91 = (C0R91) aObjectS188S0200000_16.l1;
        RecorderConcatResult recorderConcatResult = (RecorderConcatResult) obj;
        c695260R8v.getClass();
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraVideoRecorder concatWithReleaseGPUResource concatAsync result ");
        sb.append(recorderConcatResult.a);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        String str = recorderConcatResult.b;
        String str2 = recorderConcatResult.c;
        int i = recorderConcatResult.a;
        IMediaController iMediaController = c695260R8v.LJ;
        if (iMediaController != null) {
            iMediaController.LJJLIIIJILLIZJL(new C695270R8w(c695260R8v, c0r91, str, str2, i));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS188S0200000_16 aObjectS188S0200000_16, Object obj) {
        IRecordData iRecordData = (IRecordData) aObjectS188S0200000_16.l0;
        ShortVideoContext shortVideoContext = (ShortVideoContext) aObjectS188S0200000_16.l1;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        List<IRecordSegmentData> segmentList = iRecordData.getSegmentList();
        long videoLength = 0;
        for (int i = 0; i < segmentList.size(); i++) {
            videoLength += segmentList.get(i).getVideoLength();
        }
        eventMapBuilder.appendParam("record_max_duration", shortVideoContext.LJIILIIL());
        eventMapBuilder.appendParam("record_duration", videoLength / 1000);
        return null;
    }

    public static final Object invoke$5(AObjectS188S0200000_16 aObjectS188S0200000_16, Object obj) {
        Context context = (Context) aObjectS188S0200000_16.l0;
        Intent intent = (Intent) aObjectS188S0200000_16.l1;
        if (((SingleCreativeCallScope) obj).getEnable()) {
            C765560Ttn.LIZJ(context, intent.getExtras(), null, null);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
        return new CallResult();
    }

    public static final Object invoke$7(AObjectS188S0200000_16 aObjectS188S0200000_16, Object obj) {
        Context context = (Context) aObjectS188S0200000_16.l0;
        Intent intent = (Intent) aObjectS188S0200000_16.l1;
        if (((SingleCreativeCallScope) obj).getEnable()) {
            C765560Ttn.LIZJ(context, intent.getExtras(), null, null);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
        return new CallResult();
    }

    public static final Object invoke$0(AObjectS188S0200000_16 aObjectS188S0200000_16, Object obj) {
        C2182511ANa c2182511ANa = (C2182511ANa) aObjectS188S0200000_16.l0;
        EffectModel effectModel = (EffectModel) aObjectS188S0200000_16.l1;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("creation_id", c2182511ANa.LIZ.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("scene_id", 1003);
        eventMapBuilder.appendParam("shoot_way", c2182511ANa.LIZ.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("draft_id", c2182511ANa.LIZ.getEditReportModel().getDraftId());
        eventMapBuilder.appendParam("tab_name", c2182511ANa.LJJJIL);
        eventMapBuilder.appendParam("effect_name", effectModel.name);
        eventMapBuilder.appendParam("effect_id", effectModel.key);
        eventMapBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(c2182511ANa.LIZ));
        return null;
    }

    public static final Object invoke$1(AObjectS188S0200000_16 aObjectS188S0200000_16, Object obj) {
        C2182511ANa c2182511ANa = (C2182511ANa) aObjectS188S0200000_16.l0;
        EffectModel effectModel = (EffectModel) aObjectS188S0200000_16.l1;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("creation_id", c2182511ANa.LIZ.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("scene_id", 1003);
        eventMapBuilder.appendParam("shoot_way", c2182511ANa.LIZ.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("draft_id", c2182511ANa.LIZ.getEditReportModel().getDraftId());
        eventMapBuilder.appendParam("tab_name", c2182511ANa.LJJJIL);
        eventMapBuilder.appendParam("effect_name", effectModel.name);
        eventMapBuilder.appendParam("effect_id", effectModel.key);
        eventMapBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(c2182511ANa.LIZ));
        return null;
    }

    public static final Object invoke$4(AObjectS188S0200000_16 aObjectS188S0200000_16, Object obj) {
        boolean z;
        Integer num = (Integer) aObjectS188S0200000_16.l0;
        ShortVideoContext shortVideoContext = (ShortVideoContext) ((ObjectContainer) aObjectS188S0200000_16.l1).LJIILIIL(null, ShortVideoContext.class);
        if (num == null) {
            return Boolean.FALSE;
        }
        String string = C695600RAd.LIZLLL(num.intValue(), C695600RAd.LIZIZ(shortVideoContext)).toString();
        C2311801FUh c2311801FUhLIZIZ = C2311791FUg.LIZIZ();
        if (c2311801FUhLIZIZ == null) {
            return Boolean.FALSE;
        }
        ISettingsItem settingItem = c2311801FUhLIZIZ.getSettingItem(CameraSettingsKey.RecordTakePhotoMode);
        if (settingItem != null && TakePhotoMode.TAKE_PHOTO_HD.toString().equals(settingItem.getValue(string))) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$8(AObjectS188S0200000_16 aObjectS188S0200000_16, Object obj) {
        Intent intent = (Intent) aObjectS188S0200000_16.l0;
        Activity activity = (Activity) aObjectS188S0200000_16.l1;
        List<Bundle> list = (List) obj;
        AVChallenge aVChallenge = null;
        if (list != null && list.size() > 0) {
            for (Bundle bundle : list) {
                if (aVChallenge == null || TextUtils.isEmpty(aVChallenge.activityCreationSchema)) {
                    aVChallenge = (AVChallenge) bundle.getParcelable("extra_open_record_challenge");
                }
            }
            if (aVChallenge != null && !intent.getBooleanExtra("extra_is_dynamic_record", false) && !intent.getBooleanExtra("extra_is_dynamic_record", false)) {
                C702060RYz.LJIILLIIL(intent, aVChallenge);
            }
        }
        if (list != C702060RYz.LIZJ) {
            C702060RYz.LJI(activity, intent, list);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS188S0200000_16 aObjectS188S0200000_16, Object obj) {
        String str;
        C694440R5r c694440R5r = (C694440R5r) aObjectS188S0200000_16.l0;
        C0R57 c0r57 = (C0R57) aObjectS188S0200000_16.l1;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        c694440R5r.getClass();
        if (c0r57.LIZ) {
            str = "15s";
        } else {
            str = "60s";
        }
        eventMapBuilder.appendParam("to_status", str);
        eventMapBuilder.appendParam("creation_id", c694440R5r.LIZ.F);
        eventMapBuilder.appendParam("shoot_way", c694440R5r.LIZ.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("draft_id", c694440R5r.LIZ.getEditReportModel().getDraftId());
        return null;
    }

    public AObjectS188S0200000_16(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public AObjectS188S0200000_16(Activity activity, Intent intent, int i) {
        this.$t = i;
        if (6 - i != 0) {
            this.l0 = intent;
            this.l1 = activity;
        } else {
            this.l0 = activity;
            this.l1 = intent;
        }
    }
}
