package X;

import com.bytedance.android.ad.preload.session.AdPreloadSession;
import com.bytedance.android.ad.preload.session.OrangeAdPreloadSession;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.0qqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569900qqX {
    public static final /* synthetic */ int LIZ = 0;

    public static AdPreloadSession LIZ(String key, C1569930qqa config, HashMap map) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(config, "config");
        config.LJI = map;
        return new AdPreloadSession(key, config, null, 12);
    }

    public static InterfaceC1570070qqo LIZIZ(C1569930qqa config, boolean z, HashMap map) {
        List<C1561400qcp> listLIZIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        config.LJI = map;
        String strLIZ = config.LIZ.LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            if (z) {
                return new AdPreloadSession(strLIZ, config, null, 12);
            }
            return new AdPreloadSession(strLIZ, config, Dispatchers.getMain(), 4);
        }
        String str = config.LIZ.LJIIIIZZ;
        if (str != null && str.length() != 0 && (listLIZIZ = config.LIZ.LIZIZ()) != null && !listLIZIZ.isEmpty()) {
            return new OrangeAdPreloadSession(str, config.LIZ.LIZIZ(), config);
        }
        return new C1570110qqs();
    }
}
