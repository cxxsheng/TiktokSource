package X;

import com.ss.android.ugc.aweme.shortvideo.edit.MemoriesMobModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0S7M, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S7M {
    @JvmStatic
    public static final boolean LIZ(VideoPublishEditModel videoPublishEditModel) {
        EditReportModel editReportModel;
        MemoriesMobModel memoriesMobModel;
        Integer awemeMementoCount;
        if (videoPublishEditModel != null) {
            if (videoPublishEditModel.editUiConfig != null || (videoPublishEditModel != null && (editReportModel = videoPublishEditModel.getEditReportModel()) != null && (memoriesMobModel = editReportModel.getMemoriesMobModel()) != null && (awemeMementoCount = memoriesMobModel.getAwemeMementoCount()) != null && awemeMementoCount.intValue() > 0)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
