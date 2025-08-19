package X;

import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import java.io.File;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1464590o6g {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Map<String, ? extends Object> LIZLLL;
    public C1465560o8F LJ;
    public File LJFF;
    public final String LJI;
    public final PluginType LJII;
    public final boolean LJIIIIZZ;
    public long LJIIIZ;
    public String LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public volatile boolean LJIILLIIL;

    public final String LIZ() {
        C1463530o4y c1463530o4yLJ = LJ();
        if (c1463530o4yLJ != null) {
            return c1463530o4yLJ.b;
        }
        return null;
    }

    public final String LIZJ() {
        Object obj = this.LIZLLL.get("OPEN_APP_NAME");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final C1463530o4y LJ() {
        Object obj = this.LIZLLL.get("game");
        if (obj instanceof C1463530o4y) {
            return (C1463530o4y) obj;
        }
        return null;
    }

    public final String LIZIZ(boolean z) {
        String strLIZJ;
        if (z) {
            strLIZJ = LIZ();
            if (strLIZJ == null) {
                return "";
            }
        } else {
            strLIZJ = LIZJ();
            if (strLIZJ == null) {
                return "";
            }
        }
        return strLIZJ;
    }

    public final int LIZLLL(boolean z) {
        Integer num;
        C1463530o4y c1463530o4y;
        C1464280o6B c1464280o6BLIZ;
        if (z) {
            Object obj = this.LIZLLL.get("game");
            if (!(obj instanceof C1463530o4y) || (c1463530o4y = (C1463530o4y) obj) == null || (c1464280o6BLIZ = c1463530o4y.LIZ()) == null) {
                return 0;
            }
            return c1464280o6BLIZ.LJI();
        }
        Object obj2 = this.LIZLLL.get("business_type");
        if (!(obj2 instanceof Integer) || (num = (Integer) obj2) == null) {
            return 0;
        }
        return num.intValue();
    }

    public C1464590o6g(long j, String appId, String appVersion, Map params, String schemaUrl, PluginType pluginType) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(schemaUrl, "schemaUrl");
        Intrinsics.checkNotNullParameter(pluginType, "pluginType");
        this.LIZ = j;
        this.LIZIZ = appId;
        this.LIZJ = appVersion;
        this.LIZLLL = params;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = schemaUrl;
        this.LJII = pluginType;
        this.LJIIIIZZ = false;
        this.LJIIIZ = -1L;
        this.LJIIJ = "";
        Object obj = params.get("is_support_single_game_cast");
        Boolean bool = Boolean.TRUE;
        this.LJIILJJIL = Intrinsics.areEqual(obj, bool);
        this.LJIILL = Intrinsics.areEqual(params.get("auto_cast_game"), bool);
    }
}
