package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0J4Q, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J4Q extends AbstractC490240J4h {
    public static volatile boolean LJFF;
    public static final HashMap<String, Boolean> LJI = new HashMap<>();
    public String LIZLLL = "";
    public String LJ = "";

    @Override // X.AbstractC490240J4h
    public final int LIZ() {
        return 1;
    }

    @Override // X.AbstractC490240J4h
    public final JSONObject LIZLLL() {
        C477550IhK c477550IhK = new C477550IhK();
        c477550IhK.LIZIZ(this.LIZLLL, "slogan");
        c477550IhK.LIZIZ(Long.valueOf(this.LIZIZ), "__TS__");
        c477550IhK.LIZIZ(this.LJ, "target_address");
        return c477550IhK.LIZ();
    }

    @Override // X.AbstractC490240J4h
    public final boolean LIZJ(BdpAppContext bdpAppContext) {
        if (!LIZIZ(bdpAppContext)) {
            return false;
        }
        long j = ((MGDataManager) bdpAppContext.getService(MGDataManager.class)).getSetting().LJIJJLI * 1000;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
        if (LJFF) {
            LJFF = false;
            return true;
        }
        if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= j) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC490240J4h
    public final boolean LIZIZ(BdpAppContext bdpAppContext) {
        Long lValueOf;
        String appId = bdpAppContext.getAppInfo().getAppId();
        HashMap<String, Boolean> map = LJI;
        if (map.containsKey(appId)) {
            return map.get(appId).booleanValue();
        }
        boolean z = false;
        if (((MGDataManager) bdpAppContext.getService(MGDataManager.class)).getSetting().LJIL == 0) {
            map.put(appId, Boolean.FALSE);
            return false;
        }
        C0J4R c0j4r = new C0J4R(bdpAppContext);
        SharedPreferencesC490270J4k sharedPreferencesC490270J4k = C0J4R.LIZIZ;
        if (sharedPreferencesC490270J4k == null) {
            lValueOf = -1L;
        } else {
            lValueOf = Long.valueOf(sharedPreferencesC490270J4k.getLong("mg_last_time_enter_gc", -1L));
        }
        long jLongValue = lValueOf.longValue();
        if (jLongValue <= 0) {
            jLongValue = System.currentTimeMillis();
            c0j4r.LJ(Long.valueOf(jLongValue));
            c0j4r.LIZ();
        }
        if (System.currentTimeMillis() - jLongValue <= 259200000) {
            z = true;
        }
        map.put(appId, Boolean.valueOf(z));
        return map.get(appId).booleanValue();
    }
}
