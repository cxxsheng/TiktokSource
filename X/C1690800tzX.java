package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0tzX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1690800tzX {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Aweme aweme) {
        if (C1693080u3D.LJIILL(aweme) && !C1693090u3E.LJJ(aweme)) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(Aweme aweme) {
        if (C1693080u3D.LJIILL(aweme) && !C1693090u3E.LJIL(aweme) && !C1693090u3E.LJJ(aweme)) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(Aweme aweme) {
        boolean z;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        if (aweme == null || (entertainmentUIConfig = aweme.entertainmentUiConfig) == null || (list = entertainmentUIConfig.blockCardButtons) == null || ((list instanceof Collection) && list.isEmpty())) {
            z = false;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((EntertainmentButtonInfo) it.next()).type == 1) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (C1692470u2E.LJ(aweme) && !z) {
            return true;
        }
        return false;
    }
}
