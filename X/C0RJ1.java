package X;

import android.text.TextUtils;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.beauty.BeautyInfoBuriedPoint;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyBuriedInfo;
import com.ss.android.ugc.aweme.property.RecordVideoSizeManager;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VECameraFrameTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS5S2500000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RJ1, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RJ1 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(List fetchFrameTimeList) {
        Intrinsics.checkNotNullParameter(fetchFrameTimeList, "fetchFrameTimeList");
        final String str = "video_clip";
        final ArrayList arrayList = (ArrayList) fetchFrameTimeList;
        if (arrayList.isEmpty()) {
            return;
        }
        CreativeMonitorExperiment.LJII("tool_performance_fetch_frames", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.mob.AVPerformanceMob$mobFetchFrames$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("duration", CollectionsKt___CollectionsKt.sumOfLong(arrayList));
                creativeMobEvent.appendParam("count", arrayList.size());
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, str);
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LIZ(ObjectContainer diContainer, String scene, Effect effect, C0TM6 c0tm6, String str, VECameraFrameTime vECameraFrameTime, Long l) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        CreativeMonitorExperiment.LJII("tool_performance_effect_status", new ALambdaS5S2500000_16(diContainer, scene, effect, c0tm6, str, vECameraFrameTime, l, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LIZJ(ShortVideoContext shortVideoContext, InterfaceC687550QrG cameraApiComponent, C0RHL c0rhl, Integer num, ComposerBeautyBuriedInfo composerBeautyBuriedInfo, C705760RfX c705760RfX, String nextAction, C0TM6 c0tm6, C702790Rak c702790Rak, long j) {
        FaceStickerBean currentSticker;
        String id;
        Object objValueOf;
        String md5;
        String recId;
        Object objValueOf2;
        long jLongValue;
        boolean z;
        int modeChosen;
        C632030Oju cameraECInfo;
        int i;
        String strValueOf;
        C694510R5y c694510R5yK41;
        C694510R5y c694510R5yK412;
        Long l;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(nextAction, "nextAction");
        if (TextUtils.isEmpty(shortVideoContext.F)) {
            new RuntimeException("Creation_id cannot be empty!");
        }
        if (c0rhl != null) {
            currentSticker = c0rhl.getCurrentSticker();
        } else {
            currentSticker = null;
        }
        ICaptureSessionProtoService iCaptureSessionProtoServiceL0 = cameraApiComponent.l0();
        final float fLJIILIIL = iCaptureSessionProtoServiceL0.getMediaController().LJIILIIL();
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("next_action", nextAction);
        String str = "";
        if (currentSticker == null || (id = currentSticker.getId()) == null) {
            id = "";
        }
        eventMapBuilderNewBuilder.appendParam("effect_id", id);
        if (currentSticker == null) {
            objValueOf = "";
        } else {
            objValueOf = Long.valueOf(currentSticker.getStickerId());
        }
        eventMapBuilderNewBuilder.appendParam("prop_id", objValueOf);
        if (currentSticker == null || (md5 = currentSticker.getMd5()) == null) {
            md5 = "";
        }
        eventMapBuilderNewBuilder.appendParam("md5", md5);
        if (currentSticker == null || (recId = currentSticker.getRecId()) == null) {
            recId = "";
        }
        eventMapBuilderNewBuilder.appendParam("effect_rec_id", recId);
        if (currentSticker == null) {
            objValueOf2 = "";
        } else {
            objValueOf2 = Long.valueOf(currentSticker.getStickerId());
        }
        eventMapBuilderNewBuilder.appendParam("effect_sticker_id", objValueOf2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLongValue2 = -1;
        if (c0rhl != null && (c694510R5yK412 = c0rhl.K41()) != null && (l = (Long) c694510R5yK412.LIZLLL()) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        long j2 = jCurrentTimeMillis - jLongValue;
        if (currentSticker != null && (c694510R5yK41 = c0rhl.K41()) != null && c694510R5yK41.LIZLLL() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            eventMapBuilderNewBuilder.appendParam("last_preview_effect_dur", j2);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        }
        eventMapBuilderNewBuilder.appendParam("beauty_status", BeautyInfoBuriedPoint.LIZIZ(composerBeautyBuriedInfo, c705760RfX));
        eventMapBuilderNewBuilder.appendParam("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("lens_detect_enhancement_open", cameraApiComponent.AQ0() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("content_type", shortVideoContext.getEditReportModel().getContentType());
        eventMapBuilderNewBuilder.appendParam("resolution", C704590Rde.LJIIJ());
        eventMapBuilderNewBuilder.appendParam("creation_id", shortVideoContext.F);
        eventMapBuilderNewBuilder.appendParam("fps", Float.valueOf(fLJIILIIL));
        eventMapBuilderNewBuilder.appendParam("avg_fps", Float.valueOf(iCaptureSessionProtoServiceL0.getMediaController().LJJJJJL()));
        eventMapBuilderNewBuilder.appendParam("lag_count", iCaptureSessionProtoServiceL0.getMediaController().LJII());
        eventMapBuilderNewBuilder.appendParam("lag_max", iCaptureSessionProtoServiceL0.getMediaController().LJIILLIIL());
        eventMapBuilderNewBuilder.appendParam("zoom_value", Float.valueOf(iCaptureSessionProtoServiceL0.getCameraController().LLL()));
        eventMapBuilderNewBuilder.appendParam("lag_total_duration", iCaptureSessionProtoServiceL0.getMediaController().LJJIJ());
        eventMapBuilderNewBuilder.appendParam("drop_fps", Float.valueOf(iCaptureSessionProtoServiceL0.getMediaController().LJJJJ()));
        eventMapBuilderNewBuilder.appendParam("beautify_used", BeautyInfoBuriedPoint.LIZLLL(composerBeautyBuriedInfo));
        eventMapBuilderNewBuilder.appendParam("beautify_info", BeautyInfoBuriedPoint.LJI(composerBeautyBuriedInfo));
        if (composerBeautyBuriedInfo != null) {
            modeChosen = composerBeautyBuriedInfo.getModeChosen();
        } else {
            modeChosen = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_composer", modeChosen);
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
            } else {
                strValueOf = String.valueOf(iIntValue);
                if (strValueOf != null) {
                }
            }
            str = strValueOf;
        }
        eventMapBuilderNewBuilder.appendParam("filter_id", str);
        Boolean boolIsFromFragmentRecordPage = shortVideoContext.LJIJJ().isFromFragmentRecordPage();
        Boolean bool = Boolean.TRUE;
        eventMapBuilderNewBuilder.appendParam("fragment_record", Intrinsics.areEqual(boolIsFromFragmentRecordPage, bool) ? 1 : 0);
        Integer num2 = shortVideoContext.b.s.z;
        if (num2 != null && num2.intValue() != -1) {
            eventMapBuilderNewBuilder.appendParam("duet_from_type", num2.intValue());
        }
        if (cameraApiComponent.Of1().getExposureCompensationEnable() && (cameraECInfo = iCaptureSessionProtoServiceL0.getCameraController().getCameraECInfo()) != null && (i = cameraECInfo.LIZIZ) != 0) {
            eventMapBuilderNewBuilder.appendParam("exposure_values", Float.valueOf(i * cameraECInfo.LIZLLL));
        }
        Long l2 = (Long) cameraApiComponent.HY().LIZLLL();
        if (l2 != null) {
            l2.longValue();
            if (j > 0) {
                eventMapBuilderNewBuilder.appendParam("first_frame_to_start_record_duration", j - l2.longValue());
            }
        }
        eventMapBuilderNewBuilder.appendParam("effect_lazy_load", Intrinsics.areEqual(shortVideoContext.getEditReportModel().getEffectLazyLoad(), bool) ? 1 : 0);
        Long effectLazyLoadTime = shortVideoContext.getEditReportModel().getEffectLazyLoadTime();
        if (effectLazyLoadTime != null && effectLazyLoadTime.longValue() > 0) {
            jLongValue2 = effectLazyLoadTime.longValue();
        }
        eventMapBuilderNewBuilder.appendParam("effect_lazy_load_duration", jLongValue2);
        if (c0tm6 != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C702770Rai.LIZ(eventMapBuilderNewBuilder, c0tm6);
        }
        String str2 = RecordVideoSizeManager.LIZ;
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        RecordVideoSizeManager.LIZ(eventMapBuilderNewBuilder);
        C702770Rai.LIZJ(eventMapBuilderNewBuilder, c702790Rak);
        CreativeMonitorExperiment.LJII("tool_performance_video_preview", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.mob.AVPerformanceMob$mobVideoPreview$8
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
                return Unit.INSTANCE;
            }
        });
        AVPerformance aVPerformance = AVPerformance.a;
        AVPerformance.LIZLLL("tool_performance_video_preview", new Function0<Map<String, String>>() { // from class: com.ss.android.ugc.aweme.shortvideo.mob.AVPerformanceMob$mobVideoPreview$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, String> invoke() {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("fps", Float.valueOf(fLJIILIIL));
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder2.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                return mapBuilder;
            }
        });
    }
}
