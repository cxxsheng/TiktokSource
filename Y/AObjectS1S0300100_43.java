package Y;

import X.C0PMO;
import X.C1442730nXQ;
import X.C173B;
import X.C173C;
import X.C20867316eS;
import X.C20893516ig;
import X.C20901916k2;
import X.C20912616ll;
import X.C20924616nh;
import X.C20927016o5;
import X.C20928316oI;
import X.C20928416oJ;
import X.C20929116oQ;
import X.C20943016qf;
import X.C20987816xt;
import X.C210076172p;
import X.C210077172q;
import X.C210080172t;
import X.C21198317qk;
import X.InterfaceC1095710eVi;
import X.InterfaceC20928216oH;
import X.InterfaceC20945616r5;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IAnchorPermitData;
import com.bytedance.android.livesdk.link.model.IChangeMultiPkModeTabResponse;
import com.bytedance.android.livesdk.link.model.IMultiPKModeInfo;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class AObjectS1S0300100_43 implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS1S0300100_43 aObjectS1S0300100_43, Object obj) throws JSONException {
        C20987816xt c20987816xt = (C20987816xt) aObjectS1S0300100_43.l0;
        C20943016qf c20943016qf = (C20943016qf) aObjectS1S0300100_43.l1;
        IAnchorPermitData iAnchorPermitData = (IAnchorPermitData) aObjectS1S0300100_43.l2;
        long j = aObjectS1S0300100_43.j3;
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BaseMonitor.LJIILJJIL(it, "permit_type", String.valueOf(c20987816xt.LIZJ));
        Iterator<InterfaceC20945616r5> it2 = c20943016qf.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            InterfaceC20945616r5 next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LJ(c20987816xt, iAnchorPermitData, j, it);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS1S0300100_43 aObjectS1S0300100_43, Object obj) throws JSONException {
        PkAnchorLauncher pkAnchorLauncher = (PkAnchorLauncher) aObjectS1S0300100_43.l0;
        C20928316oI bizEndParams = (C20928316oI) aObjectS1S0300100_43.l1;
        long j = aObjectS1S0300100_43.j3;
        InterfaceC20928216oH interfaceC20928216oH = (InterfaceC20928216oH) aObjectS1S0300100_43.l2;
        C20927016o5 c20927016o5LJIILLIIL = pkAnchorLauncher.LJIILLIIL();
        if (c20927016o5LJIILLIIL != null) {
            long jLIZ = C20867316eS.LIZ(j);
            int iIntValue = pkAnchorLauncher.LIZ.invoke().intValue();
            Intrinsics.checkNotNullParameter(bizEndParams, "bizEndParams");
            HashMap map = new HashMap();
            C20927016o5.LIZ(map, bizEndParams);
            C20924616nh c20924616nhLIZLLL = c20927016o5LJIILLIIL.LIZLLL();
            if (c20924616nhLIZLLL != null) {
                C20924616nh.LJIJ(c20924616nhLIZLLL, "linkmic/biz/end", jLIZ, 0, iIntValue, map, 4);
            }
        }
        pkAnchorLauncher.LJIIL = false;
        C0PMO c0pmo = new C0PMO();
        c0pmo.LIZ = 1;
        if (interfaceC20928216oH != null) {
            interfaceC20928216oH.LIZ(c0pmo);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS1S0300100_43 aObjectS1S0300100_43, Object obj) throws JSONException {
        ApiServerException apiServerException;
        String errorMsg;
        PkAnchorLauncher pkAnchorLauncher = (PkAnchorLauncher) aObjectS1S0300100_43.l0;
        C20928316oI bizEndParams = (C20928316oI) aObjectS1S0300100_43.l1;
        long j = aObjectS1S0300100_43.j3;
        InterfaceC20928216oH interfaceC20928216oH = (InterfaceC20928216oH) aObjectS1S0300100_43.l2;
        Throwable throwable = (Throwable) obj;
        if ((throwable instanceof ApiServerException) && (errorMsg = (apiServerException = (ApiServerException) throwable).getErrorMsg()) != null && errorMsg.length() != 0) {
            String errorMsg2 = apiServerException.getErrorMsg();
            if (errorMsg2 == null) {
                errorMsg2 = "";
            }
            C1442730nXQ.LIZJ(errorMsg2, throwable);
        } else {
            C1442730nXQ.LIZLLL(throwable);
        }
        pkAnchorLauncher.LJIIL = false;
        C20927016o5 c20927016o5LJIILLIIL = pkAnchorLauncher.LJIILLIIL();
        if (c20927016o5LJIILLIIL != null) {
            long jLIZ = C20867316eS.LIZ(j);
            int iIntValue = pkAnchorLauncher.LIZ.invoke().intValue();
            Intrinsics.checkNotNull(throwable);
            Intrinsics.checkNotNullParameter(bizEndParams, "bizEndParams");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            HashMap map = new HashMap();
            C20927016o5.LIZ(map, bizEndParams);
            C20924616nh c20924616nhLIZLLL = c20927016o5LJIILLIIL.LIZLLL();
            if (c20924616nhLIZLLL != null) {
                C20924616nh.LJIIZILJ(c20924616nhLIZLLL, "linkmic/biz/end", throwable, jLIZ, 0, iIntValue, map, 8);
            }
        }
        if (interfaceC20928216oH != null) {
            interfaceC20928216oH.onFailed(throwable);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS1S0300100_43 aObjectS1S0300100_43, Object obj) throws JSONException {
        PkAnchorLauncher pkAnchorLauncher = (PkAnchorLauncher) aObjectS1S0300100_43.l0;
        C20928416oJ bizInviteParams = (C20928416oJ) aObjectS1S0300100_43.l1;
        long j = aObjectS1S0300100_43.j3;
        InterfaceC20928216oH interfaceC20928216oH = (InterfaceC20928216oH) aObjectS1S0300100_43.l2;
        C20927016o5 c20927016o5LJIILLIIL = pkAnchorLauncher.LJIILLIIL();
        if (c20927016o5LJIILLIIL != null) {
            long jLIZ = C20867316eS.LIZ(j);
            int iIntValue = pkAnchorLauncher.LIZ.invoke().intValue();
            Intrinsics.checkNotNullParameter(bizInviteParams, "bizInviteParams");
            HashMap map = new HashMap();
            C20927016o5.LIZIZ(map, bizInviteParams);
            C20924616nh c20924616nhLIZLLL = c20927016o5LJIILLIIL.LIZLLL();
            if (c20924616nhLIZLLL != null) {
                C20924616nh.LJIJ(c20924616nhLIZLLL, "linkmic/biz/invite", jLIZ, 0, iIntValue, map, 4);
            }
        }
        pkAnchorLauncher.LJIIIIZZ = true;
        pkAnchorLauncher.LJIIJ = false;
        pkAnchorLauncher.LJIILL.setValue(new C20929116oQ(0));
        if (interfaceC20928216oH == null) {
            C21198317qk.LIZ(R.string.__res_0x7f119b6b, 0);
        }
        C0PMO c0pmo = new C0PMO();
        c0pmo.LIZ = 1;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("toast", R.string.__res_0x7f119b6b);
        c0pmo.LIZIZ = jSONObject;
        if (interfaceC20928216oH != null) {
            interfaceC20928216oH.LIZ(c0pmo);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS1S0300100_43 aObjectS1S0300100_43, Object obj) throws JSONException {
        IChangeMultiPkModeTabResponse iChangeMultiPkModeTabResponse;
        IMultiPKModeInfo multiPKModeInfo;
        InterfaceC1095710eVi interfaceC1095710eVi;
        InterfaceC1095710eVi interfaceC1095710eVi2;
        long jLIZ;
        long j = aObjectS1S0300100_43.j3;
        PlayMode playMode = (PlayMode) aObjectS1S0300100_43.l0;
        C173C c173c = (C173C) aObjectS1S0300100_43.l1;
        C173B c173b = (C173B) aObjectS1S0300100_43.l2;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        C20924616nh c20924616nhLJIILLIIL = C20901916k2.LJIILLIIL();
        if (c20924616nhLJIILLIIL != null) {
            C20924616nh.LJIJ(c20924616nhLJIILLIIL, "linkmic/change_multi_pk_mode_tab", System.currentTimeMillis() - j, 0, 0, null, 28);
        }
        C20912616ll c20912616llLJJIJL = C20901916k2.LJJIJL();
        if (c20912616llLJJIJL != null) {
            C20893516ig c20893516igLJIJJLI = C20901916k2.LJIJJLI();
            if (c20893516igLJIJJLI != null) {
                jLIZ = c20893516igLJIJJLI.LIZ();
            } else {
                jLIZ = 0;
            }
            c20912616llLJJIJL.LJIIL(jLIZ, playMode.toString(), null);
        }
        if (extraResponse != null && (iChangeMultiPkModeTabResponse = (IChangeMultiPkModeTabResponse) extraResponse.LIZJ) != null && (multiPKModeInfo = iChangeMultiPkModeTabResponse.getMultiPKModeInfo()) != null) {
            if (!C210080172t.LIZ(c173b.LIZ, C210077172q.LIZ(multiPKModeInfo))) {
                return Unit.INSTANCE;
            }
            C210076172p c210076172pLJJI = C20901916k2.LJJI();
            if (c210076172pLJJI != null) {
                c210076172pLJJI.al1(multiPKModeInfo, null, "oldPanelSwitcher");
            }
            if (multiPKModeInfo.getModeTab() == 1 && (interfaceC1095710eVi2 = c173b.LIZIZ) != null) {
                interfaceC1095710eVi2.LJII(multiPKModeInfo.getVersion());
            }
            Map<String, Long> revUserIdToTeamId = multiPKModeInfo.getRevUserIdToTeamId();
            if (multiPKModeInfo.getModeTab() == 2 && revUserIdToTeamId != null && (interfaceC1095710eVi = c173b.LIZIZ) != null) {
                interfaceC1095710eVi.LIZLLL(multiPKModeInfo.getVersion(), revUserIdToTeamId);
            }
        }
        if (c173c != null) {
            c173c.onSuccess();
        }
        return Unit.INSTANCE;
    }

    public AObjectS1S0300100_43(long j, Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.j3 = j;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
