package androidx.compose.foundation.text.selection;

import X.C01FL;
import X.C385950Exy;
import X.InterfaceC372240Ebr;
import androidx.compose.runtime.CompositionLocalKt;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

/* loaded from: classes54.dex */
public final class SelectionRegistrarKt {
    public static final C385950Exy LIZ = CompositionLocalKt.LIZJ(AFLambdaS304S0000000_8.get$arr$(6));

    public static final boolean LIZ(InterfaceC372240Ebr interfaceC372240Ebr, long j) {
        Map<Long, C01FL> mapLIZLLL;
        if (interfaceC372240Ebr != null && (mapLIZLLL = interfaceC372240Ebr.LIZLLL()) != null) {
            return mapLIZLLL.containsKey(Long.valueOf(j));
        }
        return false;
    }
}
