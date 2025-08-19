package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.ugc.aweme.ug.UgModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750560TPn {
    public static UgModel LIZ(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        String strLLJJIJIL = null;
        UgModel ugModel = new UgModel(null);
        C750150TNy c750150TNyLJJJJI = draft.LJJJJI();
        if (c750150TNyLJJJJI != null) {
            strLLJJIJIL = c750150TNyLJJJJI.LLJJIJIL();
        }
        ugModel.setUgData(strLLJJIJIL);
        return ugModel;
    }
}
