package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryOptExperiment;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uzz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729520uzz implements InterfaceC1729480uzv {
    @Override // X.InterfaceC1729480uzv
    public final boolean LIZ(C1729490uzw msg) {
        Aweme awemeLIZ;
        String strLIZ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!C1729080uzH.LIZJ) {
            return false;
        }
        String str = "";
        if (AwemePreloadMemoryOptExperiment.LIZ().LIZ()) {
            ComponentCallbacks2C1729540v01 componentCallbacks2C1729540v01 = ComponentCallbacks2C1729540v01.a;
            String str2 = msg.LIZIZ;
            if (str2 == null) {
                str2 = "";
            }
            awemeLIZ = componentCallbacks2C1729540v01.LIZ(str2);
        } else {
            AwemePreloadMemoryCacheModel awemePreloadMemoryCacheModel = AwemePreloadMemoryCacheModel.a;
            String str3 = msg.LIZIZ;
            if (str3 == null) {
                str3 = "";
            }
            awemeLIZ = awemePreloadMemoryCacheModel.LIZ(str3);
        }
        boolean zLJIIIIZZ = C1732790v5G.LJIIIIZZ(msg.LIZ);
        if (awemeLIZ == null && zLJIIIIZZ) {
            return true;
        }
        String str4 = msg.LIZ.getLocalExt().get("l:aweme_state");
        if (awemeLIZ != null) {
            C1732790v5G.LIZ.getClass();
            if (!Intrinsics.areEqual(str4, String.valueOf(C1732790v5G.LIZ(awemeLIZ)))) {
                return true;
            }
        }
        if (AwemePreloadMemoryOptExperiment.LIZ().LIZ()) {
            ComponentCallbacks2C1729540v01 componentCallbacks2C1729540v012 = ComponentCallbacks2C1729540v01.a;
            String str5 = msg.LIZIZ;
            if (str5 != null) {
                str = str5;
            }
            if (componentCallbacks2C1729540v012.LIZ(str) != null) {
                return false;
            }
        } else {
            AwemePreloadMemoryCacheModel awemePreloadMemoryCacheModel2 = AwemePreloadMemoryCacheModel.a;
            String str6 = msg.LIZIZ;
            LinkedHashMap linkedHashMapLIZIZ = AwemePreloadMemoryCacheModel.LIZIZ();
            if (str6 != null && (strLIZ = C01YA.LIZ(str6)) != null) {
                str = strLIZ;
            }
            if (linkedHashMapLIZIZ.containsKey(str)) {
                return false;
            }
        }
        return true;
    }
}
