package X;

import com.google.common.collect.HashBiMap;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BNI, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BNI {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C2207911BMs LIZ = new C2207911BMs("home_bottom");

    public final C1BN7 LIZ(String str) {
        HashBiMap<String, String> hashBiMap = C2208711BPu.LIZ;
        if (str == null) {
            str = "HOME";
        }
        String strLIZIZ = C2208711BPu.LIZIZ(str);
        if (strLIZIZ == null) {
            strLIZIZ = "homepage_home";
        }
        C2207911BMs c2207911BMsLIZIZ = LIZIZ(strLIZIZ);
        if (c2207911BMsLIZIZ != null) {
            return c2207911BMsLIZIZ.LJI;
        }
        return null;
    }

    public final C2207911BMs LIZIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Iterator it = ((ArrayList) this.LIZ.LIZJ).iterator();
        while (it.hasNext()) {
            C2207911BMs c2207911BMs = (C2207911BMs) it.next();
            if (Intrinsics.areEqual(tabId, c2207911BMs.LIZ)) {
                return c2207911BMs;
            }
        }
        return null;
    }
}
