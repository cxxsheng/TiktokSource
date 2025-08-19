package Y;

import X.C20900316jm;
import X.C20906016kh;
import X.C20922316nK;
import X.C20926216nx;
import X.C20961916ti;
import X.C20964416u7;
import X.C210017170i;
import X.C21223317um;
import X.InterfaceC1162204Zt;
import X.InterfaceC20893416if;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkerKickOutContent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS33S1300000_43 implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static final Object invoke$0(AObjectS33S1300000_43 aObjectS33S1300000_43, Object obj) {
        C20922316nK c20922316nK = (C20922316nK) aObjectS33S1300000_43.l1;
        Function1 function1 = (Function1) aObjectS33S1300000_43.l2;
        String str = aObjectS33S1300000_43.s0;
        ILinkerKickOutContent.KickOutSource kickOutSource = (ILinkerKickOutContent.KickOutSource) aObjectS33S1300000_43.l3;
        C210017170i c210017170i = (C210017170i) obj;
        Intrinsics.checkNotNullParameter(c210017170i, "<this>");
        c20922316nK.LIZLLL.c2().LJIILLIIL(c20922316nK.LIZ, "yes");
        if (((Boolean) function1.invoke(c20922316nK.LIZ)).booleanValue()) {
            c20922316nK.LIZJ.LJ(new C20961916ti(c20922316nK.LIZLLL.getScene(), kickOutSource.ordinal(), 64, c20922316nK.LIZLLL.getChannelID(), 0L, c20922316nK.LIZ, c20922316nK.LIZIZ, str));
        }
        c210017170i.LIZ.invoke();
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS33S1300000_43 aObjectS33S1300000_43, Object obj) {
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtFY0;
        InterfaceC1162204Zt<String> interfaceC1162204ZtFY02;
        InterfaceC1162204Zt<String> interfaceC1162204ZtFY03;
        C20906016kh c20906016kh = (C20906016kh) aObjectS33S1300000_43.l1;
        IClientAttachedInfo iClientAttachedInfo = (IClientAttachedInfo) aObjectS33S1300000_43.l2;
        IBattleAttachedInfo iBattleAttachedInfo = (IBattleAttachedInfo) aObjectS33S1300000_43.l3;
        String str = aObjectS33S1300000_43.s0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delay logConnectSuccess ");
        sb.append(C20900316jm.LJJIIJ(c20906016kh));
        sb.append(' ');
        InterfaceC20893416if interfaceC20893416ifLJJIJL = C20900316jm.LJJIJL(c20906016kh);
        if (interfaceC20893416ifLJJIJL != null && (interfaceC1162204ZtFY03 = interfaceC20893416ifLJJIJL.FY0()) != null) {
            value = interfaceC1162204ZtFY03.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        C21223317um.LJ("ttlive_anchor_link", StringBuilderCache.release(sb), null);
        String str2 = "random_individual";
        if (C20900316jm.LJJIIJ(c20906016kh) <= 2) {
            InterfaceC20893416if interfaceC20893416ifLJJIJL2 = C20900316jm.LJJIJL(c20906016kh);
            if (interfaceC20893416ifLJJIJL2 != null && (interfaceC1162204ZtFY02 = interfaceC20893416ifLJJIJL2.FY0()) != null) {
                if (!C20964416u7.LIZJ(C20900316jm.LJJIJLIJ(c20906016kh).LIZLLL())) {
                    str2 = "";
                }
                interfaceC1162204ZtFY02.setValue(str2);
            }
        } else {
            InterfaceC20893416if interfaceC20893416ifLJJIJL3 = C20900316jm.LJJIJL(c20906016kh);
            if (interfaceC20893416ifLJJIJL3 != null && (interfaceC1162204ZtFY0 = interfaceC20893416ifLJJIJL3.FY0()) != null) {
                if (!C20964416u7.LIZJ(C20900316jm.LJJIJLIJ(c20906016kh).LIZLLL())) {
                    str2 = "manual_nlink";
                }
                interfaceC1162204ZtFY0.setValue(str2);
            }
        }
        c20906016kh.LJFF(iBattleAttachedInfo, iClientAttachedInfo, str);
        C20926216nx c20926216nxLJJ = C20900316jm.LJJ(c20906016kh);
        c20926216nxLJJ.getClass();
        c20926216nxLJJ.LIZLLL = "";
        return Unit.INSTANCE;
    }

    public AObjectS33S1300000_43(Object obj, Object obj2, String str, Object obj3, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
        this.l3 = obj3;
    }
}
