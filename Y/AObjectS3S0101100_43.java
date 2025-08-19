package Y;

import X.C173G;
import X.C20867316eS;
import X.C20901916k2;
import X.C20903816kL;
import X.C20912616ll;
import X.C20924616nh;
import X.C20939316q4;
import X.C210074172n;
import X.C210075172o;
import X.C210076172p;
import X.C210081172u;
import X.InterfaceC1616790s4A;
import X.InterfaceC20901816k1;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.link.model.IChangeMultiPkModeTabResponse;
import com.bytedance.android.livesdk.link.model.IMultiPKModeInfo;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes39.dex */
public class AObjectS3S0101100_43 implements Function1 {
    public final int $t;
    public int i1;
    public long j2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS3S0101100_43 aObjectS3S0101100_43, Object obj) throws JSONException {
        C20924616nh c20924616nhA;
        C20939316q4 c20939316q4X1;
        C173G c173g = (C173G) aObjectS3S0101100_43.l0;
        int i = aObjectS3S0101100_43.i1;
        long j = aObjectS3S0101100_43.j2;
        Throwable th = (Throwable) obj;
        InterfaceC20901816k1 interfaceC20901816k1 = c173g.LIZ;
        if (interfaceC20901816k1 != null && (c20939316q4X1 = interfaceC20901816k1.x1()) != null) {
            c20939316q4X1.LJIILLIIL(C20867316eS.LIZ(j), i, "linking_invite", th);
        }
        InterfaceC20901816k1 interfaceC20901816k12 = c173g.LIZ;
        if (interfaceC20901816k12 != null && (c20924616nhA = interfaceC20901816k12.A()) != null) {
            C20924616nh.LJIIZILJ(c20924616nhA, "battle/rivals/recommend", th, System.currentTimeMillis() - j, 0, 0, null, 56);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS3S0101100_43 aObjectS3S0101100_43, Object obj) {
        C20939316q4 c20939316q4X1;
        C210075172o c210075172o = (C210075172o) aObjectS3S0101100_43.l0;
        int i = aObjectS3S0101100_43.i1;
        long j = aObjectS3S0101100_43.j2;
        Throwable th = (Throwable) obj;
        InterfaceC20901816k1 interfaceC20901816k1 = c210075172o.LIZIZ;
        if (interfaceC20901816k1 != null && (c20939316q4X1 = interfaceC20901816k1.x1()) != null) {
            c20939316q4X1.LJIILLIIL(C20867316eS.LIZ(j), i, "preload", th);
        }
        c210075172o.LIZIZ("preloadFailed");
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS3S0101100_43 aObjectS3S0101100_43, Object obj) throws JSONException {
        IRivalRankRecommendResponse iRivalRankRecommendResponse;
        C210076172p c210076172pLLLLLZIL;
        InterfaceC1616790s4A interfaceC1616790s4A;
        C20939316q4 c20939316q4X1;
        C210075172o c210075172o = (C210075172o) aObjectS3S0101100_43.l0;
        int i = aObjectS3S0101100_43.i1;
        long j = aObjectS3S0101100_43.j2;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        InterfaceC20901816k1 interfaceC20901816k1 = c210075172o.LIZIZ;
        if (interfaceC20901816k1 != null && (c20939316q4X1 = interfaceC20901816k1.x1()) != null) {
            c20939316q4X1.LJIIZILJ(i, C20867316eS.LIZ(j), "preload");
        }
        c210075172o.LJFF = false;
        c210075172o.LJI = 0;
        ((HashSet) c210075172o.LJIIJJI.getValue()).clear();
        if (extraResponse != null && (iRivalRankRecommendResponse = (IRivalRankRecommendResponse) extraResponse.LIZJ) != null) {
            C210081172u c210081172u = new C210081172u(iRivalRankRecommendResponse, i, j, System.currentTimeMillis());
            c210075172o.LJII = c210081172u;
            InterfaceC20901816k1 interfaceC20901816k12 = c210075172o.LIZIZ;
            if (interfaceC20901816k12 != null && (c210076172pLLLLLZIL = interfaceC20901816k12.LLLLLZIL()) != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c210076172pLLLLLZIL.e.LIZ(c210076172pLLLLLZIL, C210076172p.h[2])) != null) {
                interfaceC1616790s4A.LIZ(c210081172u);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS3S0101100_43 aObjectS3S0101100_43, Object obj) throws JSONException {
        IChangeMultiPkModeTabResponse iChangeMultiPkModeTabResponse;
        IMultiPKModeInfo multiPKModeInfo;
        C210076172p c210076172p;
        long jLIZJ;
        long j = aObjectS3S0101100_43.j2;
        int i = aObjectS3S0101100_43.i1;
        C210074172n c210074172n = (C210074172n) aObjectS3S0101100_43.l0;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        C20924616nh c20924616nhLJIILLIIL = C20901916k2.LJIILLIIL();
        if (c20924616nhLJIILLIIL != null) {
            C20924616nh.LJIJ(c20924616nhLJIILLIIL, "linkmic/change_multi_pk_mode_tab", System.currentTimeMillis() - j, 0, 0, null, 28);
        }
        C20912616ll c20912616llLJJIJL = C20901916k2.LJJIJL();
        if (c20912616llLJJIJL != null) {
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            if (c20903816kLLJIIIZ != null) {
                jLIZJ = c20903816kLLJIIIZ.LIZJ();
            } else {
                jLIZJ = 0;
            }
            c20912616llLJJIJL.LJIIL(jLIZJ, String.valueOf(i), null);
        }
        if (extraResponse != null && (iChangeMultiPkModeTabResponse = (IChangeMultiPkModeTabResponse) extraResponse.LIZJ) != null && (multiPKModeInfo = iChangeMultiPkModeTabResponse.getMultiPKModeInfo()) != null && (c210076172p = c210074172n.c) != null) {
            c210076172p.al1(multiPKModeInfo, null, "switchPkMode");
        }
        return Unit.INSTANCE;
    }

    public AObjectS3S0101100_43(long j, int i, Object obj, int i2) {
        this.$t = i2;
        this.j2 = j;
        this.i1 = i;
        this.l0 = obj;
    }
}
