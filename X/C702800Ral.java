package X;

import com.ss.android.ugc.aweme.shortvideo.edit.EditFrameStageModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;

/* renamed from: X.0Ral, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702800Ral {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(EditReportModel editReportModel) {
        EditFrameStageModel editFrameStageModel;
        if (editReportModel != null && (editFrameStageModel = editReportModel.getEditFrameStageModel()) != null) {
            editFrameStageModel.setActivityResumeTime(System.currentTimeMillis());
        }
    }

    public static void LIZIZ(EditReportModel editReportModel) {
        EditFrameStageModel editFrameStageModel;
        if (editReportModel != null && (editFrameStageModel = editReportModel.getEditFrameStageModel()) != null) {
            editFrameStageModel.setActivityStartTime(System.currentTimeMillis());
        }
    }
}
