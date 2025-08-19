package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.IBattleDataSetting;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16iF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20890816iF {
    public static final /* synthetic */ int LJIIJ = 0;
    public final InterfaceC20901816k1 LIZ;
    public final InterfaceC20941316qO LIZIZ;
    public final CompositeDisposable LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public int LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;

    public final boolean LIZIZ() {
        if (this.LJIIIZ != 0 && this.LJIIIIZZ != 0) {
            C20888216hp c20888216hp = C20888216hp.LIZ;
            c20888216hp.getClass();
            long jLongValue = ((Number) C20888216hp.LJ.getValue(c20888216hp, C20888216hp.LIZIZ[2])).longValue();
            if (Math.abs(this.LJIIIIZZ - this.LJI) <= jLongValue || Math.abs(this.LJIIIZ - this.LJI) <= jLongValue) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZLLL() {
        C20888216hp c20888216hp = C20888216hp.LIZ;
        c20888216hp.getClass();
        if (((Boolean) C20888216hp.LIZLLL.getValue(c20888216hp, C20888216hp.LIZIZ[1])).booleanValue() && this.LJIIIIZZ != 0 && this.LJIIIZ != 0 && this.LJI != 0 && LIZIZ()) {
            C21223317um.LIZJ(4, "link_preload", "start tryWRDSBackup for multi", null);
            this.LIZIZ.LJI(new AObjectS332S0100000_43(this, 366));
        }
    }

    public final void LIZJ() {
        InterfaceC20901816k1 interfaceC20901816k1;
        C20939316q4 c20939316q4X1;
        if (this.LIZLLL && this.LJ) {
            if (this.LJFF > 0 && LIZIZ()) {
                this.LJFF |= 1;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("error_code", String.valueOf(this.LJFF));
            linkedHashMap.put("battle_start_diff", String.valueOf(this.LJII - this.LJI));
            linkedHashMap.put("near_mode_change", String.valueOf(LIZIZ()));
            linkedHashMap.put("server_time_diff", String.valueOf(Math.abs(C946800adX.LIZIZ() - this.LJI)));
            if (this.LJFF > 0) {
                C20892416iV c20892416iV = C20892416iV.LIZ;
                c20892416iV.getClass();
                if (((Boolean) C20892416iV.LJIIL.getValue(c20892416iV, C20892416iV.LIZIZ[10])).booleanValue() && (interfaceC20901816k1 = this.LIZ) != null && (c20939316q4X1 = interfaceC20901816k1.x1()) != null) {
                    JSONObject jSONObject = new JSONObject(linkedHashMap);
                    c20939316q4X1.LIZJ(jSONObject);
                    c20939316q4X1.LJJJJJ("multi_audience_enter_diff_check", jSONObject, false);
                }
            }
            C21223317um.LIZJ(4, "link_preload", linkedHashMap.toString(), null);
        }
    }

    public final boolean LIZ(ExtraResponse<IAnchorLinkUserList, Extra> resp) {
        long battleId;
        InterfaceC20912116lg interfaceC20912116lgU1;
        boolean z;
        boolean z2;
        IBattleStatsMeta battleStatsMeta;
        IBattleDataSetting battleSetting;
        List<IAnchorLinkUser> linkUsers;
        InterfaceC20912116lg interfaceC20912116lgU12;
        AbstractC20930516oe abstractC20930516oeOv0;
        IBattleStatsMeta battleStatsMeta2;
        IBattleDataSetting battleSetting2;
        IBattleStatsMeta battleStatsMeta3;
        IBattleDataSetting battleSetting3;
        Intrinsics.checkNotNullParameter(resp, "resp");
        IAnchorLinkUserList iAnchorLinkUserList = resp.LIZJ;
        long startTimeMs = 0;
        if (iAnchorLinkUserList != null && (battleStatsMeta3 = iAnchorLinkUserList.getBattleStatsMeta()) != null && (battleSetting3 = battleStatsMeta3.getBattleSetting()) != null) {
            battleId = battleSetting3.getBattleId();
        } else {
            battleId = 0;
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        Integer numValueOf = null;
        if (interfaceC20901816k1 != null) {
            interfaceC20912116lgU1 = interfaceC20901816k1.U1();
        } else {
            interfaceC20912116lgU1 = null;
        }
        if (interfaceC20912116lgU1 == null || battleId != interfaceC20912116lgU1.LJJJJLL()) {
            this.LJFF |= 2;
        }
        IAnchorLinkUserList iAnchorLinkUserList2 = resp.LIZJ;
        if (iAnchorLinkUserList2 != null && (battleStatsMeta2 = iAnchorLinkUserList2.getBattleStatsMeta()) != null && (battleSetting2 = battleStatsMeta2.getBattleSetting()) != null && battleSetting2.getFinished() > 0) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
        if (interfaceC20901816k12 != null && (interfaceC20912116lgU12 = interfaceC20901816k12.U1()) != null && (abstractC20930516oeOv0 = interfaceC20912116lgU12.Ov0()) != null && (abstractC20930516oeOv0 instanceof C20959516tK)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z != z2) {
            this.LJFF |= 4;
        }
        IAnchorLinkUserList iAnchorLinkUserList3 = resp.LIZJ;
        if (iAnchorLinkUserList3 != null && (linkUsers = iAnchorLinkUserList3.getLinkUsers()) != null) {
            numValueOf = Integer.valueOf(linkUsers.size());
        }
        int iLLILZ = this.LIZIZ.LLILZ();
        if (numValueOf == null || numValueOf.intValue() != iLLILZ) {
            this.LJFF |= 8;
        }
        this.LJ = true;
        IAnchorLinkUserList iAnchorLinkUserList4 = resp.LIZJ;
        if (iAnchorLinkUserList4 != null && (battleStatsMeta = iAnchorLinkUserList4.getBattleStatsMeta()) != null && (battleSetting = battleStatsMeta.getBattleSetting()) != null) {
            startTimeMs = battleSetting.getStartTimeMs();
        }
        this.LJII = startTimeMs;
        LIZJ();
        if (this.LJFF != 0) {
            return true;
        }
        return false;
    }

    public C20890816iF(InterfaceC20900516jo interfaceC20900516jo, AnchorLinkUserCenterV2 userCenter) {
        Intrinsics.checkNotNullParameter(userCenter, "userCenter");
        this.LIZ = interfaceC20900516jo;
        this.LIZIZ = userCenter;
        this.LIZJ = new CompositeDisposable();
    }
}
