package X;

import com.bytedance.forest.model.GeckoConfig;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0qdw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562090qdw implements InterfaceC1562250qeC {
    public final C1562160qe3 LIZ;

    public C1562090qdw(C1562160qe3 c1562160qe3) {
        this.LIZ = c1562160qe3;
    }

    public final GeckoConfig LIZ(com.bytedance.lynx.hybrid.resource.config.GeckoConfig geckoConfig) {
        long jLongValue;
        String accessKey = geckoConfig.getAccessKey();
        String offlineDir = geckoConfig.getOfflineDir();
        this.LIZ.getClass();
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(C1562160qe3.LIZ());
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        this.LIZ.getClass();
        String strLIZIZ = C1562160qe3.LIZIZ();
        this.LIZ.getClass();
        String strLIZJ = C1562160qe3.LIZJ();
        this.LIZ.getClass();
        return new GeckoConfig(accessKey, offlineDir, jLongValue, strLIZIZ, strLIZJ, C1562160qe3.LIZLLL(), geckoConfig.isRelativePath(), geckoConfig.getLoopCheck());
    }
}
