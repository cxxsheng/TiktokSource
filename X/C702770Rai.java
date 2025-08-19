package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.EditFrameStageModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Rai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702770Rai {
    public static final float LJ(Float f) {
        if (f == null || Intrinsics.areEqual(f, Float.NEGATIVE_INFINITY) || Intrinsics.areEqual(f, Float.POSITIVE_INFINITY)) {
            return 0.0f;
        }
        return f.floatValue();
    }

    public static final void LIZ(EventMapBuilder eventMapBuilder, C0TM6 c0tm6) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (c0tm6 != null) {
            eventMapBuilder.appendParam(C0TM4.LIZ(c0tm6).getBeautyParams());
        }
    }

    public static final void LIZJ(EventMapBuilder eventMapBuilder, C702790Rak c702790Rak) {
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Float fValueOf4 = null;
        if (c702790Rak != null) {
            try {
                fValueOf = Float.valueOf(LJ(Float.valueOf(c702790Rak.LIZ)));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.cre19", "apeffracos", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        } else {
            fValueOf = null;
        }
        eventMapBuilder.appendParam("process_texture_time", fValueOf);
        if (c702790Rak != null) {
            fValueOf2 = Float.valueOf(LJ(Float.valueOf(c702790Rak.LIZIZ)));
        } else {
            fValueOf2 = null;
        }
        eventMapBuilder.appendParam("pure_render_time", fValueOf2);
        if (c702790Rak != null) {
            fValueOf3 = Float.valueOf(LJ(Float.valueOf(c702790Rak.LIZJ)));
        } else {
            fValueOf3 = null;
        }
        eventMapBuilder.appendParam("wait_algorithm_time", fValueOf3);
        if (c702790Rak != null) {
            fValueOf4 = Float.valueOf(LJ(Float.valueOf(c702790Rak.LIZLLL)));
        }
        eventMapBuilder.appendParam("pure_algorithm_time", fValueOf4);
    }

    public static final void LIZLLL(String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (str != null) {
            try {
                for (Map.Entry entry : ((HashMap) C01ZR.LJ(new JSONObject(str))).entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        eventMapBuilder.appendParam(str2, (String) value);
                    } else {
                        eventMapBuilder.appendParam(str2, value);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.cre19", "apeftra8", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static final EventMapBuilder LIZIZ(EventMapBuilder eventMapBuilder, EditReportModel editReportModel, long j, long j2, long j3, long j4) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(editReportModel, "editReportModel");
        EditFrameStageModel editFrameStageModel = editReportModel.getEditFrameStageModel();
        if (editFrameStageModel == null) {
            return eventMapBuilder;
        }
        eventMapBuilder.appendParam("stage_edit_root_scene_create_view_duration", editFrameStageModel.getRootSceneCreateViewDuration());
        eventMapBuilder.appendParam("stage_edit_root_scene_activity_create_duration", editFrameStageModel.getRootSceneActivityCreatedDuration());
        eventMapBuilder.appendParam("stage_edit_root_attach_component_duration", editFrameStageModel.getRootAttachComponentDuration());
        eventMapBuilder.appendParam("stage_edit_root_load_ui_duration", editFrameStageModel.getRootLoadUIDuration());
        editFrameStageModel.setEditFrameTime(j);
        if (j2 > 0 && j4 > 0) {
            editFrameStageModel.setEditStartTime(j2, j4);
            if (1 <= j3 && j3 <= j4) {
                editFrameStageModel.setFillCreationDataDuration(j4 - j3);
            }
        }
        if (!editFrameStageModel.isEditFrameValid()) {
            return eventMapBuilder;
        }
        eventMapBuilder.appendParam("stage_start_edit_activity", editFrameStageModel.getStartActivityStageTime());
        eventMapBuilder.appendParam("stage_edit_activity_create", editFrameStageModel.getActivityCreateStageTime());
        eventMapBuilder.appendParam("stage_edit_activity_start", editFrameStageModel.getActivityStartStageTime());
        eventMapBuilder.appendParam("stage_edit_activity_resume", editFrameStageModel.getActivityResumeStageTime());
        eventMapBuilder.appendParam("start_edit_frame_end", editFrameStageModel.getCameraFrameEndStageTime());
        eventMapBuilder.appendParam("stage_edit_fill_creation_data_duration", editFrameStageModel.getFillCreationDataDuration());
        return eventMapBuilder;
    }
}
