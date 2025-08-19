package X;

import com.ss.android.ugc.aweme.discover.model.SearchPopInfo;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20856216cf {
    public static int LIZ(InterfaceC20856916cm interfaceC20856916cm) {
        int iIntValue;
        Integer priority;
        Map<String, SearchPopInfo> map = C20856116ce.LIZ;
        String popName = interfaceC20856916cm.LIZIZ();
        Intrinsics.checkNotNullParameter(popName, "popName");
        SearchPopInfo searchPopInfo = (SearchPopInfo) ((HashMap) C20856116ce.LIZ).get(popName);
        if (searchPopInfo != null && (priority = searchPopInfo.getPriority()) != null) {
            iIntValue = priority.intValue();
        } else {
            iIntValue = 0;
        }
        return -iIntValue;
    }
}
