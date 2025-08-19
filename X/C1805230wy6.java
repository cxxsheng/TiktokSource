package X;

import android.util.ArrayMap;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import org.json.JSONObject;

/* renamed from: X.0wy6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1805230wy6 {
    public static boolean LIZLLL;
    public final String LIZ;
    public final String LIZIZ;
    public final BdpAppContext LIZJ;

    public C1805230wy6(BdpAppContext bdpAppContext) {
        this.LIZJ = bdpAppContext;
        bdpAppContext.getApplicationContext();
        JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_ADD_DESKTOP_ICON_WITH_APK);
        if (jSONObjectLIZLLL != null) {
            this.LIZ = jSONObjectLIZLLL.optString("adCodeId");
            this.LIZIZ = jSONObjectLIZLLL.optString("adAppId");
        }
    }

    public static void LIZ(GameAdModel gameAdModel, boolean z) {
        LIZLLL = false;
        C477550IhK c477550IhK = new C477550IhK();
        ((ArrayMap) c477550IhK.LIZIZ).put("count", Integer.valueOf(z ? 1 : 0));
        gameAdModel.onAdStateChanged("close", c477550IhK.LIZ());
    }
}
