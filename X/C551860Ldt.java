package X;

import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ldt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551860Ldt {
    public static final void LIZ(String str, DetailFeedScene enterFrom, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        String value = enterFrom.getValue();
        if (str != null) {
            InterfaceC20123613hn interfaceC20123613hnLIZJ = C20123513hm.LJJIJLIJ.get(str);
            if (interfaceC20123613hnLIZJ != null || (interfaceC20123613hnLIZJ = C20123413hl.LIZJ(str, value)) != null) {
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    interfaceC20123613hnLIZJ.LIZJ(entry.getValue(), (String) entry.getKey());
                }
            }
        }
    }
}
