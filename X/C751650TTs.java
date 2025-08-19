package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TTs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751650TTs {
    public static Set LIZIZ() {
        return C2268221DjV.LIZ().LIZ().getWhiteListService().getPrefixWhiteList();
    }

    @JvmStatic
    public static final String LIZ(AwemeDraft draft) {
        String strLJJIJLIJ;
        String draftDir;
        Intrinsics.checkNotNullParameter(draft, "draft");
        String strLIZJ = C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(draft.LJJIII());
        if (FileUtils.LIZJ(strLIZJ)) {
            return strLIZJ;
        }
        if (draft.LLJILJIL()) {
            EditPreviewInfo editPreviewInfoLJIIJ = AwemeDraftExtension.LJIIJ(draft, false);
            if (editPreviewInfoLJIIJ == null || (draftDir = editPreviewInfoLJIIJ.getDraftDir()) == null) {
                return "";
            }
            return draftDir;
        }
        C750150TNy c750150TNyLJJJJI = draft.LJJJJI();
        if (c750150TNyLJJJJI != null) {
            strLJJIJLIJ = c750150TNyLJJJJI.LJJIJLIJ();
        } else {
            strLJJIJLIJ = null;
        }
        String strLIZJ2 = C1FEZ.LIZJ(strLJJIJLIJ);
        if (strLIZJ2 == null) {
            return "";
        }
        return strLIZJ2;
    }
}
