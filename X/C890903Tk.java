package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.ChooseBestFeedPreloadConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.ChooseBestFeedPreloadConfigExp;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.03Tk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C890903Tk {
    public static final C890903Tk LIZ = new C890903Tk();
    public static final boolean LIZIZ;
    public static final C1240610iHQ LIZJ;
    public static final int LIZLLL;
    public static final boolean LJ;
    public static final ConcurrentHashMap<Aweme, Integer> LJFF;
    public static String LJI;
    public static String LJII;
    public static int LJIIIIZZ;

    static {
        ChooseBestFeedPreloadConfig chooseBestFeedPreloadConfig = ChooseBestFeedPreloadConfigExp.LIZ;
        LIZIZ = ((Boolean) ChooseBestFeedPreloadConfigExp.LIZLLL.getValue()).booleanValue();
        LIZJ = (C1240610iHQ) ChooseBestFeedPreloadConfigExp.LIZJ.getValue();
        LIZLLL = ((Number) ChooseBestFeedPreloadConfigExp.LJFF.getValue()).intValue();
        LJ = ((Boolean) ChooseBestFeedPreloadConfigExp.LJ.getValue()).booleanValue();
        LJFF = new ConcurrentHashMap<>();
    }
}
