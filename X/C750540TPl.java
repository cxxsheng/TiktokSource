package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.ugc.aweme.tech.TechModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750540TPl {
    public static TechModel LIZ(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        String strLLJJI = null;
        TechModel techModel = new TechModel(null);
        C750150TNy c750150TNyLJJJJI = draft.LJJJJI();
        if (c750150TNyLJJJJI != null) {
            strLLJJI = c750150TNyLJJJJI.LLJJI();
        }
        techModel.setTechData(strLLJJI);
        return techModel;
    }
}
