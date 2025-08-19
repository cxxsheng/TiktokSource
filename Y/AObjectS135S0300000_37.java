package Y;

import X.C1908520zeh;
import X.C1908530zei;
import X.C1910330zhc;
import X.C1911940zkD;
import X.C1911960zkF;
import X.C1912220zkf;
import X.C1915450zps;
import X.C1915460zpt;
import com.bytedance.ies.ugc.aweme.dito.provider.handler.DitoLocateActionHandler;
import com.bytedance.locallife.dito.common.view.DitoLoadMoreModel;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS181S0101000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class AObjectS135S0300000_37 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$2(AObjectS135S0300000_37 aObjectS135S0300000_37, Object obj) {
        Pair pair = (Pair) obj;
        Object first = pair.getFirst();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        if (Intrinsics.areEqual(first, ((C1910330zhc) aObjectS135S0300000_37.l0).LIZIZ)) {
            C1912220zkf.LJIILJJIL((DitoViewModel) aObjectS135S0300000_37.l1, 0L, new ALambdaS181S0101000_37((DitoLoadMoreModel) aObjectS135S0300000_37.l2, iIntValue, 3));
        }
    }

    public static final void onChanged$0(AObjectS135S0300000_37 aObjectS135S0300000_37, Object obj) {
        String str;
        String str2;
        String str3;
        C1908530zei c1908530zei = (C1908530zei) obj;
        String str4 = null;
        if (c1908530zei != null) {
            str = c1908530zei.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "REQUEST_COMPLETE")) {
            ((DitoLocateActionHandler) aObjectS135S0300000_37.l0).LIZJ((C1911940zkD) aObjectS135S0300000_37.l1, (C1915450zps) aObjectS135S0300000_37.l2);
            ((DitoLocateActionHandler) aObjectS135S0300000_37.l0).a.g.LJJIJIIJI().removeObserver(aObjectS135S0300000_37);
            return;
        }
        if (c1908530zei != null) {
            str2 = c1908530zei.LIZ;
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(str2, "REQUEST_ERROR")) {
            if (c1908530zei != null) {
                str3 = c1908530zei.LIZ;
            } else {
                str3 = null;
            }
            if (!Intrinsics.areEqual(str3, "DATA_PARSE_ERROR")) {
                if (c1908530zei != null) {
                    str4 = c1908530zei.LIZ;
                }
                if (!Intrinsics.areEqual(str4, "API_REQUEST_ERROR")) {
                    return;
                }
            }
        }
        ((DitoLocateActionHandler) aObjectS135S0300000_37.l0).a.g.LJJIJIIJI().removeObserver(aObjectS135S0300000_37);
    }

    public static final void onChanged$1(AObjectS135S0300000_37 aObjectS135S0300000_37, Object obj) {
        String str;
        String str2;
        String str3;
        C1908520zeh c1908520zeh = (C1908520zeh) obj;
        String str4 = null;
        if (c1908520zeh != null) {
            str = c1908520zeh.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "REQUEST_COMPLETE")) {
            ((com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler) aObjectS135S0300000_37.l0).LIZJ((C1911960zkF) aObjectS135S0300000_37.l1, (C1915460zpt) aObjectS135S0300000_37.l2);
            ((com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler) aObjectS135S0300000_37.l0).a.g.LJJIJIIJI().removeObserver(aObjectS135S0300000_37);
            return;
        }
        if (c1908520zeh != null) {
            str2 = c1908520zeh.LIZ;
        } else {
            str2 = null;
        }
        if (!Intrinsics.areEqual(str2, "REQUEST_ERROR")) {
            if (c1908520zeh != null) {
                str3 = c1908520zeh.LIZ;
            } else {
                str3 = null;
            }
            if (!Intrinsics.areEqual(str3, "DATA_PARSE_ERROR")) {
                if (c1908520zeh != null) {
                    str4 = c1908520zeh.LIZ;
                }
                if (!Intrinsics.areEqual(str4, "API_REQUEST_ERROR")) {
                    return;
                }
            }
        }
        ((com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler) aObjectS135S0300000_37.l0).a.g.LJJIJIIJI().removeObserver(aObjectS135S0300000_37);
    }

    public AObjectS135S0300000_37(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
