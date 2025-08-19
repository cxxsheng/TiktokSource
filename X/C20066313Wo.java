package X;

import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import java.util.List;
import java.util.Map;

/* renamed from: X.13Wo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20066313Wo implements InterfaceC20055013Sf {
    public final InterfaceC20049613Qd a;

    @Override // X.InterfaceC20055013Sf
    public /* synthetic */ void LIZ(C13XJ c13xj) {
    }

    @Override // X.InterfaceC20055013Sf
    public /* synthetic */ void LIZJ(Map map) {
    }

    public String toString() {
        return "UrlDataSource";
    }

    public C20066313Wo(InterfaceC20049613Qd interfaceC20049613Qd) {
        this.a = interfaceC20049613Qd;
    }

    @Override // X.InterfaceC20055013Sf
    public void LIZIZ(C13XJ c13xj, String str, DashPlayInfo dashPlayInfo, Map<String, Object> map) {
        boolean z;
        boolean zBooleanValue;
        C08CK c08ck;
        String string;
        List<String> list;
        int iIntValue;
        if (this.a.getOptions().get(15) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (map.get("header_this_play_use_data_loader") != null && (map.get("header_this_play_use_data_loader") instanceof Boolean)) {
            zBooleanValue = ((Boolean) map.get("header_this_play_use_data_loader")).booleanValue();
        } else {
            zBooleanValue = true;
        }
        String string2 = null;
        if (map.get("url_data") instanceof C08CK) {
            c08ck = (C08CK) map.get("url_data");
        } else {
            c08ck = null;
        }
        if (map.get("key") != null) {
            string = map.get("key").toString();
        } else {
            string = null;
        }
        if (map.get("key2") != null) {
            string2 = map.get("key2").toString();
        }
        if (map.get("duration") != null && (iIntValue = ((Integer) map.get("duration")).intValue()) > 0) {
            c13xj.setIntOption(1074, iIntValue);
        }
        c13xj.setIntOption(203, 1);
        if (this.a.LJJJJL().LJIL) {
            c13xj.setIntOption(33, 1);
            c13xj.setIntOption(489, 6);
        } else {
            c13xj.setIntOption(33, 0);
            c13xj.setIntOption(17, 0);
            if (z) {
            }
            c13xj.setDirectURL(str);
        }
        if (zBooleanValue) {
            c13xj.setIntOption(BalanceExecutionNormalLow.ID, 1);
            if (PlayerSettingCenter.INSTANCE.getSLO_PROJECT_FAILED_OPT_UPDATE_URL_INTERNAL() && c08ck != null && (list = c08ck.LIZ) != null) {
                c13xj.setDirectUrlUseDataLoader(new C0ILW(string, c08ck.LIZIZ, (String[]) list.toArray(new String[list.size()]), string2));
                return;
            } else {
                c13xj.setDirectUrlUseDataLoader(str, string, string2);
                return;
            }
        }
        c13xj.setDirectURL(str);
    }
}
