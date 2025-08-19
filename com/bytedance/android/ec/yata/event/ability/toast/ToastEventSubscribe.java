package com.bytedance.android.ec.yata.event.ability.toast;

import X.C0E62;
import X.C0E64;
import X.C0E66;
import X.C0E67;
import X.C363340E6f;
import X.C363640E7j;
import X.C363660E7l;
import X.C363730E7s;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

/* loaded from: classes53.dex */
public final class ToastEventSubscribe extends C0E64 {
    public final IYaTaInstance LIZ;

    @Override // X.C0E64, X.InterfaceC20318814Vr
    public final C363730E7s LIZ() {
        return new C363730E7s(true, CollectionsKt__CollectionsKt.emptyList());
    }

    public ToastEventSubscribe(IYaTaInstance iYaTaInstance) {
        this.LIZ = iYaTaInstance;
    }

    @Override // X.C0E64
    public final C0E66 LIZJ(C0E62 c0e62) {
        IYaTaInstance iYaTaInstance = this.LIZ;
        Map<String, Object> mapLJJII = c0e62.LJJII();
        if (mapLJJII == null) {
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            AFLambdaS303S0000000_7 aFLambdaS303S0000000_7 = AFLambdaS303S0000000_7.get$arr$(192);
            yaTaLog.getClass();
            YaTaLog.LIZJ("toast_ToastEventSubscribe", aFLambdaS303S0000000_7);
            YataErrorManager yataErrorManagerLIZLLL = iYaTaInstance.LIZLLL();
            C363660E7l c363660E7lLIZLLL = C363640E7j.LIZLLL();
            c363660E7lLIZLLL.LIZ("toast_fields_empty");
            C363340E6f.LIZ(c363660E7lLIZLLL, c0e62);
            c363660E7lLIZLLL.LJIIIZ = true;
            c363660E7lLIZLLL.LJIIJ = "toast_fields_empty";
            yataErrorManagerLIZLLL.LIZIZ(c363660E7lLIZLLL);
            return C0E67.LIZIZ(false, false, "toast_fields_empty", null, 59);
        }
        Object obj = mapLJJII.get("message");
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str != null && str.length() != 0) {
            Object obj2 = mapLJJII.get("message");
            if (obj2 != null) {
                iYaTaInstance.LJ().LJ().toast(iYaTaInstance.LJI(), (String) obj2);
                return C0E67.LIZJ(false, null, null, 7);
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        YaTaLog yaTaLog2 = YaTaLog.INSTANCE;
        AFLambdaS303S0000000_7 aFLambdaS303S0000000_72 = AFLambdaS303S0000000_7.get$arr$(193);
        yaTaLog2.getClass();
        YaTaLog.LIZJ("toast_ToastEventSubscribe", aFLambdaS303S0000000_72);
        YataErrorManager yataErrorManagerLIZLLL2 = iYaTaInstance.LIZLLL();
        C363660E7l c363660E7lLIZLLL2 = C363640E7j.LIZLLL();
        c363660E7lLIZLLL2.LIZ("toast_msg_empty");
        C363340E6f.LIZ(c363660E7lLIZLLL2, c0e62);
        c363660E7lLIZLLL2.LJIIIZ = true;
        c363660E7lLIZLLL2.LJIIJ = "toast_msg_empty";
        yataErrorManagerLIZLLL2.LIZIZ(c363660E7lLIZLLL2);
        return C0E67.LIZIZ(false, false, "toast_msg_empty", null, 59);
    }
}
