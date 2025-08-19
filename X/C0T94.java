package X;

import android.content.Context;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T94, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T94 {
    public static final void LIZ(Context context, VideoPublishEditModel videoPublishEditModel) {
        UploadSaveModel uploadSaveModelLIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.getPublishModel().getSaveModel() != null) {
            uploadSaveModelLIZ = videoPublishEditModel.getPublishModel().getSaveModel();
        } else {
            uploadSaveModelLIZ = C749400TLb.LIZ(videoPublishEditModel.getPublishModel().getSaveModel(), 1, false);
        }
        videoPublishEditModel.getPublishModel().setSaveModel(uploadSaveModelLIZ);
        if (videoPublishEditModel.isImageEditMode()) {
            UploadSaveModel saveModel = videoPublishEditModel.getPublishModel().getSaveModel();
            if (saveModel != null) {
                saveModel.setSaveLocal(false);
                return;
            }
            return;
        }
        UploadSaveModel saveModel2 = videoPublishEditModel.getPublishModel().getSaveModel();
        if (saveModel2 == null) {
            return;
        }
        saveModel2.setSaveLocal(C0TCX.LIZIZ(context, videoPublishEditModel));
    }

    public static final void LIZIZ(CreationData creationData, Context context) {
        UploadSaveModel uploadSaveModelLIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getPublishModel().getSaveModel() != null) {
            uploadSaveModelLIZ = creationData.getPublishModel().getSaveModel();
        } else {
            uploadSaveModelLIZ = C749400TLb.LIZ(creationData.getPublishModel().getSaveModel(), 1, false);
        }
        creationData.getPublishModel().setSaveModel(uploadSaveModelLIZ);
        if (!CreationReviewerExtKt.LLLLLLZ(creationData) && !CreationReviewerExtKt.j(creationData)) {
            UploadSaveModel saveModel = creationData.getPublishModel().getSaveModel();
            if (saveModel != null) {
                saveModel.setSaveLocal(C0TCX.LIZJ(creationData, context));
                return;
            }
            return;
        }
        if (C746210T8u.LIZ()) {
            UploadSaveModel saveModel2 = creationData.getPublishModel().getSaveModel();
            if (saveModel2 == null) {
                return;
            }
            saveModel2.setSaveLocal(C0TCX.LIZJ(creationData, context));
            return;
        }
        UploadSaveModel saveModel3 = creationData.getPublishModel().getSaveModel();
        if (saveModel3 == null) {
            return;
        }
        saveModel3.setSaveLocal(false);
    }
}
