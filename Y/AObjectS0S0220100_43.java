package Y;

import X.C0QCL;
import X.C1442730nXQ;
import X.C20876516fw;
import X.C20939316q4;
import X.InterfaceC1162204Zt;
import X.InterfaceC20901816k1;
import android.content.Context;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.MultiLinkConfig;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.MultiLinkConfigManager;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS0S0220100_43 implements Function1 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS0S0220100_43 aObjectS0S0220100_43, Object obj) {
        C20939316q4 c20939316q4X1;
        boolean zBooleanValue;
        C20876516fw c20876516fwD1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        MultiLinkConfigManager multiLinkConfigManager = (MultiLinkConfigManager) aObjectS0S0220100_43.l0;
        MultiLinkConfig config = (MultiLinkConfig) aObjectS0S0220100_43.l1;
        boolean z = aObjectS0S0220100_43.z2;
        boolean z2 = aObjectS0S0220100_43.z3;
        long j = aObjectS0S0220100_43.j4;
        InterfaceC20901816k1 interfaceC20901816k1 = multiLinkConfigManager.LIZIZ;
        C20876516fw c20876516fwD12 = null;
        if (interfaceC20901816k1 != null && (c20939316q4X1 = interfaceC20901816k1.x1()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            Intrinsics.checkNotNullParameter(config, "config");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InterfaceC20901816k1 interfaceC20901816k12 = c20939316q4X1.d;
            if (interfaceC20901816k12 != null) {
                c20876516fwD12 = interfaceC20901816k12.d1();
            }
            boolean zBooleanValue2 = false;
            if (c20876516fwD12 != null && (interfaceC1162204ZtBl1 = c20876516fwD12.bl1()) != null) {
                zBooleanValue = interfaceC1162204ZtBl1.getValue().booleanValue();
            } else {
                zBooleanValue = false;
            }
            linkedHashMap.put("current_forbid_apply", Boolean.valueOf(zBooleanValue));
            InterfaceC20901816k1 interfaceC20901816k13 = c20939316q4X1.d;
            if (interfaceC20901816k13 != null && (c20876516fwD1 = interfaceC20901816k13.d1()) != null && (interfaceC1162204ZtCl1 = c20876516fwD1.cl1()) != null) {
                zBooleanValue2 = interfaceC1162204ZtCl1.getValue().booleanValue();
            }
            linkedHashMap.put("current_forbid_invite", Boolean.valueOf(zBooleanValue2));
            linkedHashMap.put("config", Integer.valueOf(config.ordinal()));
            linkedHashMap.put("expect_forbid_apply", Boolean.valueOf(z));
            linkedHashMap.put("expect_forbid_invite", Boolean.valueOf(z2));
            linkedHashMap.put("duration", Long.valueOf(jCurrentTimeMillis));
            c20939316q4X1.LJJJJIZL("anchor_update_link_config_success", linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS0S0220100_43 aObjectS0S0220100_43, Object obj) {
        C20939316q4 c20939316q4X1;
        boolean zBooleanValue;
        C20876516fw c20876516fwD1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        MultiLinkConfigManager multiLinkConfigManager = (MultiLinkConfigManager) aObjectS0S0220100_43.l0;
        MultiLinkConfig config = (MultiLinkConfig) aObjectS0S0220100_43.l1;
        boolean z = aObjectS0S0220100_43.z2;
        boolean z2 = aObjectS0S0220100_43.z3;
        long j = aObjectS0S0220100_43.j4;
        Throwable it = (Throwable) obj;
        C0QCL c0qcl = multiLinkConfigManager.LJ;
        if (c0qcl != null) {
            Context context = c0qcl.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1442730nXQ.LIZ(context, it);
        }
        InterfaceC20901816k1 interfaceC20901816k1 = multiLinkConfigManager.LIZIZ;
        C20876516fw c20876516fwD12 = null;
        if (interfaceC20901816k1 != null && (c20939316q4X1 = interfaceC20901816k1.x1()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            Intrinsics.checkNotNull(it);
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(it, "it");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InterfaceC20901816k1 interfaceC20901816k12 = c20939316q4X1.d;
            if (interfaceC20901816k12 != null) {
                c20876516fwD12 = interfaceC20901816k12.d1();
            }
            boolean zBooleanValue2 = false;
            if (c20876516fwD12 != null && (interfaceC1162204ZtBl1 = c20876516fwD12.bl1()) != null) {
                zBooleanValue = interfaceC1162204ZtBl1.getValue().booleanValue();
            } else {
                zBooleanValue = false;
            }
            linkedHashMap.put("current_forbid_apply", Boolean.valueOf(zBooleanValue));
            InterfaceC20901816k1 interfaceC20901816k13 = c20939316q4X1.d;
            if (interfaceC20901816k13 != null && (c20876516fwD1 = interfaceC20901816k13.d1()) != null && (interfaceC1162204ZtCl1 = c20876516fwD1.cl1()) != null) {
                zBooleanValue2 = interfaceC1162204ZtCl1.getValue().booleanValue();
            }
            linkedHashMap.put("current_forbid_invite", Boolean.valueOf(zBooleanValue2));
            linkedHashMap.put("config", Integer.valueOf(config.ordinal()));
            linkedHashMap.put("expect_forbid_apply", Boolean.valueOf(z));
            linkedHashMap.put("expect_forbid_invite", Boolean.valueOf(z2));
            linkedHashMap.put("duration", Long.valueOf(jCurrentTimeMillis));
            c20939316q4X1.LJJJJIZL("anchor_update_link_config_failed", linkedHashMap);
        }
        return Unit.INSTANCE;
    }

    public AObjectS0S0220100_43(MultiLinkConfigManager multiLinkConfigManager, MultiLinkConfig multiLinkConfig, boolean z, boolean z2, long j, int i) {
        this.$t = i;
        this.l0 = multiLinkConfigManager;
        this.l1 = multiLinkConfig;
        this.z2 = z;
        this.z3 = z2;
        this.j4 = j;
    }
}
