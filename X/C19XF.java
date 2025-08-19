package X;

import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19XF, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19XF extends AbstractC1410350mhC<C19XG, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C19XG params = (C19XG) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        String str = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        String strLIZJ = params.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        String strLIZIZ = params.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        String strLIZLLL = params.LIZLLL();
        if (strLIZLLL != null) {
            str = strLIZLLL;
        }
        C20663215md.LIZ(new C0KK5(strLIZ, strLIZJ, strLIZIZ, str));
    }
}
