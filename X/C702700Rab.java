package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.prop.RecordFrameStageModel;

/* renamed from: X.0Rab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702700Rab {
    public static final void LIZ(EventMapBuilder eventMapBuilder, RecordFrameStageModel recordFrameStageModel) {
        if (recordFrameStageModel.isCameraFrameValid()) {
            eventMapBuilder.appendParam("stage_start_activity", recordFrameStageModel.getStartActivityStageTime());
            eventMapBuilder.appendParam("stage_activity_create", recordFrameStageModel.getActivityCreateStageTime());
            eventMapBuilder.appendParam("stage_activity_start", recordFrameStageModel.getActivityStartStageTime());
            eventMapBuilder.appendParam("stage_activity_resume", recordFrameStageModel.getActivityResumeStageTime());
            eventMapBuilder.appendParam("stage_camera_frame_end", recordFrameStageModel.getCameraFrameEndStageTime());
        }
        if (recordFrameStageModel.isPropFrameValid()) {
            eventMapBuilder.appendParam("stage_camera_frame_on_event", recordFrameStageModel.getCameraFrameOnEventStageTime());
            eventMapBuilder.appendParam("stage_load_prop", recordFrameStageModel.getLoadPropStageTime());
            eventMapBuilder.appendParam("stage_download_prop_start", recordFrameStageModel.getDownloadPropStartStageTime());
            eventMapBuilder.appendParam("stage_download_prop_end", recordFrameStageModel.getDownloadPropEndStage());
            eventMapBuilder.appendParam("stage_apply_prop", recordFrameStageModel.getApplyPropStageTime());
            eventMapBuilder.appendParam("stage_prop_frame_end", recordFrameStageModel.getPropFrameEndStageTime());
        }
    }
}
