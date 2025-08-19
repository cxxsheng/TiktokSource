package X;

import com.ss.android.ugc.aweme.experiment.DetailPageAddAigcWarning;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kvC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1342150kvC {
    public static boolean LIZ(C1342200kvH data) {
        TemplateResponseItem templateResponseItemLIZLLL;
        String extra;
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!((Boolean) DetailPageAddAigcWarning.LIZ.getValue()).booleanValue() || (templateResponseItemLIZLLL = data.LIZIZ.LIZLLL()) == null || (extra = templateResponseItemLIZLLL.getExtra()) == null || (listLIZ = C1344100kyL.LIZ(extra)) == null) {
            return false;
        }
        return listLIZ.contains("TEMPLATE_PRE_AIGC");
    }
}
