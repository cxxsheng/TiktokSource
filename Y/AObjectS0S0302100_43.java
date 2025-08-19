package Y;

import X.C0PMN;
import X.C0PMO;
import X.C1442730nXQ;
import X.C1635610sYW;
import X.C20867316eS;
import X.C20899316jc;
import X.C20899416jd;
import X.C20924616nh;
import X.C20926516o0;
import X.C20929116oQ;
import X.C20929216oR;
import X.InterfaceC20928216oH;
import com.GlobalProxyLancet;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.livesdk.link.model.IBattleInviteResult;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class AObjectS0S0302100_43 implements Function1 {
    public final int $t;
    public int i3;
    public int i4;
    public long j5;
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
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS0S0302100_43 aObjectS0S0302100_43, Object obj) throws JSONException {
        int i;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        PkAnchorLauncher pkAnchorLauncher = (PkAnchorLauncher) aObjectS0S0302100_43.l0;
        int i2 = aObjectS0S0302100_43.i3;
        int i3 = aObjectS0S0302100_43.i4;
        long j = aObjectS0S0302100_43.j5;
        JSONObject jSONObject = (JSONObject) aObjectS0S0302100_43.l1;
        InterfaceC20928216oH interfaceC20928216oH = (InterfaceC20928216oH) aObjectS0S0302100_43.l2;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        Disposable disposable = pkAnchorLauncher.LJIILIIL;
        if (disposable != null) {
            disposable.dispose();
        }
        pkAnchorLauncher.LJIIJ = false;
        if (Intrinsics.areEqual(((IBattleInviteResult) extraResponse.LIZJ).getNotInviteReason(), "in_team_inviting")) {
            return Unit.INSTANCE;
        }
        pkAnchorLauncher.LJIIIIZZ = true;
        pkAnchorLauncher.LJIILL.setValue(new C20929116oQ(0));
        pkAnchorLauncher.LJJI();
        C20899316jc c20899316jcLJIJI = pkAnchorLauncher.LJIJI();
        if (c20899316jcLJIJI != null) {
            i = 1;
            c20899316jcLJIJI.LJ("linkmic/battle/invite/", new C20899416jd(0, i2, 0, 0, null, 0, i3, null, null, null, null, 4029), C20867316eS.LIZ(j));
        } else {
            i = 1;
        }
        C20926516o0 c20926516o0LJIJ = pkAnchorLauncher.LJIJ();
        if (c20926516o0LJIJ != null) {
            long jLIZ = C20867316eS.LIZ(j);
            int iIntValue = pkAnchorLauncher.LIZ.invoke().intValue();
            HashMap<String, String> map = new HashMap<>();
            c20926516o0LJIJ.LIZIZ(map);
            if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            map.put(MiPushMessage.KEY_EXTRA, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            C20924616nh c20924616nhLIZJ = c20926516o0LJIJ.LIZJ();
            if (c20924616nhLIZJ != null) {
                C20924616nh.LJIJ(c20924616nhLIZJ, "linkmic/battle/invite", jLIZ, 0, iIntValue, map, 4);
            }
        }
        C0PMO c0pmo = new C0PMO();
        c0pmo.LIZ = Integer.valueOf(i);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("toast", ((IBattleInviteResult) extraResponse.LIZJ).getToast());
        c0pmo.LIZIZ = jSONObject2;
        if (interfaceC20928216oH != null) {
            interfaceC20928216oH.LIZ(c0pmo);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS0S0302100_43 aObjectS0S0302100_43, Object obj) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        PkAnchorLauncher pkAnchorLauncher = (PkAnchorLauncher) aObjectS0S0302100_43.l0;
        int i = aObjectS0S0302100_43.i3;
        int i2 = aObjectS0S0302100_43.i4;
        long j = aObjectS0S0302100_43.j5;
        JSONObject jSONObject = (JSONObject) aObjectS0S0302100_43.l1;
        InterfaceC20928216oH interfaceC20928216oH = (InterfaceC20928216oH) aObjectS0S0302100_43.l2;
        Throwable throwable = (Throwable) obj;
        Disposable disposable = pkAnchorLauncher.LJIILIIL;
        if (disposable != null) {
            disposable.dispose();
        }
        pkAnchorLauncher.LJIIJ = false;
        pkAnchorLauncher.LJIILL.setValue(C20929216oR.LIZ);
        C20899316jc c20899316jcLJIJI = pkAnchorLauncher.LJIJI();
        if (c20899316jcLJIJI != null) {
            c20899316jcLJIJI.LIZJ("linkmic/battle/invite/", new C20899416jd(0, i, 0, 0, null, 0, i2, null, null, null, null, 4029), throwable, C20867316eS.LIZ(j));
        }
        C20926516o0 c20926516o0LJIJ = pkAnchorLauncher.LJIJ();
        if (c20926516o0LJIJ != null) {
            long jLIZ = C20867316eS.LIZ(j);
            int iIntValue = pkAnchorLauncher.LIZ.invoke().intValue();
            Intrinsics.checkNotNull(throwable);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            HashMap<String, String> map = new HashMap<>();
            c20926516o0LJIJ.LIZIZ(map);
            if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            map.put(MiPushMessage.KEY_EXTRA, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            C20924616nh c20924616nhLIZJ = c20926516o0LJIJ.LIZJ();
            if (c20924616nhLIZJ != null) {
                C20924616nh.LJIIZILJ(c20924616nhLIZJ, "linkmic/battle/invite", throwable, jLIZ, 0, iIntValue, map, 8);
            }
        }
        if (interfaceC20928216oH != null) {
            interfaceC20928216oH.onFailed(throwable);
        }
        C1635610sYW.LIZ(throwable);
        C1442730nXQ.LIZLLL(throwable);
        return Unit.INSTANCE;
    }

    public AObjectS0S0302100_43(PkAnchorLauncher pkAnchorLauncher, int i, int i2, long j, JSONObject jSONObject, C0PMN c0pmn, int i3) {
        this.$t = i3;
        this.l0 = pkAnchorLauncher;
        this.i3 = i;
        this.i4 = i2;
        this.j5 = j;
        this.l1 = jSONObject;
        this.l2 = c0pmn;
    }
}
