package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.ugc.aweme.creative.DraftModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TQq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750850TQq {
    public static DraftModel LIZ(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        DraftModel draftModel = new DraftModel(null, null, 0.0d, null, 3, null, null, null);
        draftModel.setUserId(draft.LJ());
        draftModel.setSaveTime(draft.LIZLLL());
        draftModel.setVersion(draft.LJLIIL());
        draftModel.setDraftId(draft.LJJIII());
        draftModel.setDraftIdForReport(Integer.valueOf(draft.LJJIIZI()));
        return draftModel;
    }
}
