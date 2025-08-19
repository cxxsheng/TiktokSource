package X;

import android.util.Pair;
import com.ss.android.ugc.aweme.feed.controller.PlaySessionTracker;
import com.ss.android.ugc.aweme.feed.controller.refactor.base.MaxSizeAndSafeGetNullMap;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.session.SessionManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12lO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19891112lO {
    public String LIZ;
    public final int LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public int LJIIIIZZ;
    public Aweme LJIIIZ;
    public boolean LJIIJ;
    public Pair<String, Boolean> LJIIJJI;
    public ItemMobParam LJIIL;
    public Aweme LJIILIIL;
    public final MaxSizeAndSafeGetNullMap<String, Integer> LJIILJJIL;
    public AbstractC19517011Hh LJIILL;
    public double LJIILLIIL;
    public final MaxSizeAndSafeGetNullMap<String, Double> LJIIZILJ;
    public final PlaySessionTracker LJIJ;
    public final MaxSizeAndSafeGetNullMap<String, String> LJIJI;
    public int LJIJJ;

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Aweme LIZLLL() {
        return this.LJIIIZ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final MaxSizeAndSafeGetNullMap<String, Double> LJFF() {
        return this.LJIIZILJ;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public final int LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final ItemMobParam LJII() {
        ItemMobParam itemMobParamR = C1IUN.LIZJ.r();
        if (itemMobParamR != null) {
            this.LJIIL = itemMobParamR;
        }
        ItemMobParam itemMobParam = this.LJIIL;
        if (itemMobParam == null) {
            ItemMobParam.LJLIL.getClass();
            return new ItemMobParam();
        }
        return itemMobParam;
    }

    public final void LJIIJ(Aweme aweme) {
        this.LJIIIZ = aweme;
    }

    public final String LJIIIIZZ(String str) {
        if (PlayerSettingCenter.INSTANCE.getShouldUsePlaySessionIdV2()) {
            return SessionManager.LJJIIZ.LJIIJJI(str);
        }
        if (str != null) {
            return this.LJIJI.get(str);
        }
        return "";
    }

    public C19891112lO(String eventType, int i) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = eventType;
        this.LIZIZ = i;
        this.LJ = "click";
        this.LJIIJJI = new Pair<>("", Boolean.FALSE);
        this.LJIILJJIL = new MaxSizeAndSafeGetNullMap<>(100, 0);
        this.LJIILL = C19517111Hi.LIZ;
        this.LJIIZILJ = new MaxSizeAndSafeGetNullMap<>(100);
        this.LJIJ = new PlaySessionTracker();
        this.LJIJI = new MaxSizeAndSafeGetNullMap<>(5);
    }
}
