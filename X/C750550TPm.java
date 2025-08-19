package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.ugc.aweme.creative.TextModeModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750550TPm {
    public static TextModeModel LIZ(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        boolean zLLLJ = false;
        TextModeModel textModeModel = new TextModeModel(false);
        C750150TNy c750150TNyLJJJJI = draft.LJJJJI();
        if (c750150TNyLJJJJI != null) {
            zLLLJ = c750150TNyLJJJJI.LLLJ();
        }
        textModeModel.setTextMode(zLLLJ);
        return textModeModel;
    }
}
