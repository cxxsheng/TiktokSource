package X;

import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcTypeMobEnum;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS0S1400100_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GOG, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GOG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(EventMapBuilder eventMapBuilder, ShortVideoContext shortVideoContext, Effect effect) {
        String shootWay;
        String enterFrom;
        String shootEnterFrom;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        eventMapBuilder.appendParam("creation_id", shortVideoContext.F);
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        if (editReportModel != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        eventMapBuilder.appendParam("shoot_way", shootWay);
        eventMapBuilder.appendParam("plus_icon_type", shortVideoContext.d5);
        EditReportModel editReportModel2 = shortVideoContext.getEditReportModel();
        if (editReportModel2 != null) {
            enterFrom = editReportModel2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilder.appendParam("enter_from", enterFrom);
        EditReportModel editReportModel3 = shortVideoContext.getEditReportModel();
        if (editReportModel3 != null) {
            shootEnterFrom = editReportModel3.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        eventMapBuilder.appendParam("shoot_enter_from", shootEnterFrom);
        eventMapBuilder.appendParam("page", "record");
        eventMapBuilder.appendParam("aigc_type", AigcTypeMobEnum.RealCameraAI.getValue());
        eventMapBuilder.appendParam("aigc_generated_mode", SyncSampleEntry.TYPE);
        if (effect != null) {
            int iLIZ = C0GM5.LIZ(effect, null) * 1000;
            eventMapBuilder.appendParam("prop_id", effect.getEffectId());
            eventMapBuilder.appendParam("effect_provider", effect.getProvider());
            eventMapBuilder.appendParam("aigc_estimated_duration", iLIZ);
            eventMapBuilder.appendParam("aigc_loading_type", AIGCMobUtils.LJIIJ(Integer.valueOf(iLIZ)));
        }
    }

    public static void LIZIZ(String clickType, long j, ShortVideoContext shortVideoContext, Effect effect, Integer num, int i) {
        Integer num2 = num;
        if ((i & 16) != 0) {
            num2 = null;
        }
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII("exit_ai_create_queue", new ALambdaS0S1400100_9(shortVideoContext, (ShortVideoContext) effect, (Effect) clickType, (String) j, (long) num2, (Integer) null, (Map<String, ? extends Object>) 1));
    }
}
