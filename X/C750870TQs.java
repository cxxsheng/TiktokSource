package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.ugc.aweme.creative.SmartMovieModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TQs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750870TQs {
    public static SmartMovieModel LIZ(AwemeDraft awemeDraft, SmartMovieModel smartMovieModel) {
        Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
        if (smartMovieModel != null) {
            String nleDraftPath = smartMovieModel.getNleDraftPath();
            if (nleDraftPath != null && nleDraftPath.length() != 0) {
                String strLIZIZ = C755520Tdb.LIZIZ(awemeDraft);
                String nleDraftPath2 = smartMovieModel.getNleDraftPath();
                Intrinsics.checkNotNull(nleDraftPath2);
                smartMovieModel.setNleDraftPath(C0TXE.LIZLLL(strLIZIZ, nleDraftPath2));
            }
            return smartMovieModel;
        }
        return null;
    }
}
