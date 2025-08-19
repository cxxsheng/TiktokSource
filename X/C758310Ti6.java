package X;

import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ti6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758310Ti6 {
    public static final boolean LIZ(NleCoverEditDraftModel nleCoverEditDraftModel) {
        String draftClipImageFilePath;
        String draftClipImageFilePath2;
        Intrinsics.checkNotNullParameter(nleCoverEditDraftModel, "<this>");
        String draftFilePath = nleCoverEditDraftModel.getDraftFilePath();
        String str = "";
        if (draftFilePath == null) {
            draftFilePath = "";
        }
        if (FileUtils.LIZJ(draftFilePath)) {
            String draftFilePath2 = nleCoverEditDraftModel.getDraftFilePath();
            if (draftFilePath2 == null) {
                draftFilePath2 = "";
            }
            if (FileUtils.LJIIJ(draftFilePath2) > 0) {
                CoverClipParams coverClipParams = nleCoverEditDraftModel.getCoverClipParams();
                if (coverClipParams == null || (draftClipImageFilePath = coverClipParams.getDraftClipImageFilePath()) == null) {
                    draftClipImageFilePath = "";
                }
                if (FileUtils.LIZJ(draftClipImageFilePath)) {
                    CoverClipParams coverClipParams2 = nleCoverEditDraftModel.getCoverClipParams();
                    if (coverClipParams2 == null || (draftClipImageFilePath2 = coverClipParams2.getDraftClipImageFilePath()) == null) {
                        draftClipImageFilePath2 = "";
                    }
                    if (FileUtils.LJIIJ(draftClipImageFilePath2) > 0) {
                        String editCoverPath = nleCoverEditDraftModel.getEditCoverPath();
                        if (editCoverPath == null) {
                            editCoverPath = "";
                        }
                        if (FileUtils.LIZJ(editCoverPath)) {
                            String editCoverPath2 = nleCoverEditDraftModel.getEditCoverPath();
                            if (editCoverPath2 != null) {
                                str = editCoverPath2;
                            }
                            if (FileUtils.LJIIJ(str) > 0) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
