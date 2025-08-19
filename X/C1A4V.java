package X;

import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider;
import com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager;
import com.bytedance.ttnet.tnc.TNCManager;
import org.json.JSONObject;

/* renamed from: X.1A4V, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A4V implements C1A4W {
    public final /* synthetic */ ICronetAppProvider LIZ;

    public C1A4V(ICronetAppProvider iCronetAppProvider) {
        this.LIZ = iCronetAppProvider;
    }

    public final boolean LIZ(String str, String str2, boolean z, JSONObject jSONObject) {
        boolean zLIZ;
        C2177581A4b c2177581A4b;
        TNCManager tNCManager = TNCManager.getInstance();
        tNCManager.getClass();
        Logger.debug();
        if (jSONObject != null && (c2177581A4b = tNCManager.LJIILIIL) != null) {
            c2177581A4b.LIZLLL = "";
            C1894690zIO.LJI().LJIIJJI = "";
            zLIZ = tNCManager.LJIILIIL.LIZ(jSONObject, TNCManager.TNCUpdateSource.TTSERVER, str, System.currentTimeMillis());
            if (zLIZ) {
                StoreRegionManager.inst().LJII();
            }
        } else {
            zLIZ = false;
        }
        if (!z || zLIZ) {
            return false;
        }
        tNCManager.LJ(TNCManager.TNCUpdateSource.TTREGION, true);
        return true;
    }
}
