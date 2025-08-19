package X;

import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.model.PrepareData;
import java.util.HashMap;

/* renamed from: X.13ao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20080313ao {
    public static boolean LIZ;
    public static final HashMap<String, Long> LIZIZ = new HashMap<>(1);

    public static boolean LIZ(PrepareData prepareData) {
        if (prepareData == null || !LIZ || Config.getInstance().getPlayerBackgroundSleepStrategy() != 2 || prepareData.LJLJL) {
            return false;
        }
        return true;
    }
}
