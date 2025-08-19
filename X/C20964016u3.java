package X;

import com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16u3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20964016u3 {
    public static final PkBaseResult LIZ(Map<String, ? extends PkBaseResult> map, InterfaceC20901816k1 interfaceC20901816k1) {
        String strLIZJ;
        C20880916ge c20880916geLLLLZLL;
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (interfaceC20901816k1 != null && (c20880916geLLLLZLL = interfaceC20901816k1.LLLLZLL()) != null) {
            strLIZJ = c20880916geLLLLZLL.LIZJ();
        } else {
            strLIZJ = null;
        }
        PkBaseResult pkBaseResult = map.get(strLIZJ);
        if (pkBaseResult == null) {
            return PkBaseResult.NOT_FINISH;
        }
        return pkBaseResult;
    }
}
