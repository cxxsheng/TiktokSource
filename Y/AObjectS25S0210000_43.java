package Y;

import X.AbstractC20909216lD;
import X.AbstractC20964916uC;
import X.C1419670mwE;
import X.C171M;
import X.C17MI;
import X.C20881916go;
import X.C20922616nN;
import X.InterfaceC1162204Zt;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.MultiDynamicManager;
import com.bytedance.android.live.revlink.impl.multianchor.match.MultiPkMatchWidget;
import com.bytedance.android.live.revlink.link.biz.component.MultiMuteManager;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class AObjectS25S0210000_43 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS25S0210000_43 aObjectS25S0210000_43, Object obj) {
        MultiMuteManager multiMuteManager = (MultiMuteManager) aObjectS25S0210000_43.l0;
        boolean z = aObjectS25S0210000_43.z2;
        AbstractC20909216lD abstractC20909216lD = (AbstractC20909216lD) aObjectS25S0210000_43.l1;
        C20922616nN showMuteCheckDialog = (C20922616nN) obj;
        Intrinsics.checkNotNullParameter(showMuteCheckDialog, "$this$showMuteCheckDialog");
        showMuteCheckDialog.LIZ = new AObjectS44S0110000_43(multiMuteManager, z, abstractC20909216lD, 3);
        showMuteCheckDialog.LIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f119b82, new Object[0]);
        showMuteCheckDialog.LIZJ = Boolean.TRUE;
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS25S0210000_43 aObjectS25S0210000_43, Object obj) {
        C20881916go c20881916go;
        InterfaceC1162204Zt<AbstractC20964916uC> interfaceC1162204ZtCl1;
        AbstractC20964916uC value;
        boolean z = aObjectS25S0210000_43.z2;
        MultiPkMatchWidget multiPkMatchWidget = (MultiPkMatchWidget) aObjectS25S0210000_43.l0;
        Function1 function1 = (Function1) aObjectS25S0210000_43.l1;
        if (z && (c20881916go = multiPkMatchWidget.h) != null && (interfaceC1162204ZtCl1 = c20881916go.cl1()) != null && (value = interfaceC1162204ZtCl1.getValue()) != null && value.LIZ) {
            multiPkMatchWidget.A8(null);
        }
        if (function1 != null) {
            function1.invoke(obj);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS25S0210000_43 aObjectS25S0210000_43, Object obj) {
        MultiDynamicManager multiDynamicManager = (MultiDynamicManager) aObjectS25S0210000_43.l0;
        boolean z = aObjectS25S0210000_43.z2;
        C17MI c17mi = (C17MI) aObjectS25S0210000_43.l1;
        multiDynamicManager.LJIJ(((Boolean) obj).booleanValue(), z);
        C171M c171m = multiDynamicManager.d;
        if (c171m != null) {
            c171m.fd(c17mi);
        }
        Iterator<JSONObject> it = multiDynamicManager.l.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            JSONObject next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C17MI c17mi2 = multiDynamicManager.n;
            String strLJIILLIIL = MultiDynamicManager.LJIILLIIL();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(next);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            multiDynamicManager.LJIJJ(c17mi2, strLJIILLIIL, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        multiDynamicManager.l.clear();
        return Unit.INSTANCE;
    }

    public AObjectS25S0210000_43(Object obj, boolean z, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z2 = z;
        this.l1 = obj2;
    }
}
