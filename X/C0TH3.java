package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;

/* renamed from: X.0TH3, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TH3 {
    public static final int LIZ(Bundle bundle, VideoPublishEditModel videoPublishEditModel) {
        EditImportModel editImportModel;
        int i = bundle.getInt("extra_stick_point_type", 0);
        if (i != 0) {
            return i;
        }
        if (videoPublishEditModel == null || (editImportModel = videoPublishEditModel.getEditImportModel()) == null) {
            return 0;
        }
        return editImportModel.getClipSourceType();
    }
}
