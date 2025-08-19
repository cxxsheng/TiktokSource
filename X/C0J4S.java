package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import org.json.JSONObject;

/* renamed from: X.0J4S, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J4S extends AbstractC490240J4h {
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";
    public int LJIIIIZZ;

    @Override // X.AbstractC490240J4h
    public final int LIZ() {
        return 0;
    }

    @Override // X.AbstractC490240J4h
    public final boolean LIZIZ(BdpAppContext bdpAppContext) {
        return true;
    }

    @Override // X.AbstractC490240J4h
    public final JSONObject LIZLLL() {
        C477550IhK c477550IhK = new C477550IhK();
        c477550IhK.LIZIZ(this.LIZLLL, "slogan");
        c477550IhK.LIZIZ(this.LJFF, "banner_picture_address");
        c477550IhK.LIZIZ(this.LJI, "target_appId");
        c477550IhK.LIZIZ(this.LJII, "target_address");
        c477550IhK.LIZIZ(Integer.valueOf(this.LJIIIIZZ), "duration");
        c477550IhK.LIZIZ(Long.valueOf(this.LIZIZ), "__TS__");
        return c477550IhK.LIZ();
    }

    @Override // X.AbstractC490240J4h
    public final boolean LIZJ(BdpAppContext bdpAppContext) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
        long j = ((MGDataManager) bdpAppContext.getService(MGDataManager.class)).getSetting().LJIJJ * 1000;
        if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= j) {
            return false;
        }
        return true;
    }
}
