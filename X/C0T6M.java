package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.ugc.aweme.creative.TranscodingModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T6M, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T6M {
    public static TranscodingModel LIZ(AwemeDraft draft) {
        int iLLJLL;
        Intrinsics.checkNotNullParameter(draft, "draft");
        TranscodingModel transcodingModel = new TranscodingModel(null, 0, 0);
        C750150TNy c750150TNyLJJJJI = draft.LJJJJI();
        int iLLJJL = 0;
        if (c750150TNyLJJJJI != null) {
            iLLJLL = c750150TNyLJJJJI.LLJLL();
        } else {
            iLLJLL = 0;
        }
        transcodingModel.setOutputWidth(iLLJLL);
        C750150TNy c750150TNyLJJJJI2 = draft.LJJJJI();
        if (c750150TNyLJJJJI2 != null) {
            iLLJJL = c750150TNyLJJJJI2.LLJJL();
        }
        transcodingModel.setOutputHeight(iLLJJL);
        return transcodingModel;
    }
}
