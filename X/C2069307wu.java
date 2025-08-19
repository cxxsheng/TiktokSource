package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07wu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2069307wu {
    public final Map<String, String> LIZ;

    public C2069307wu() {
        this("", new HashMap());
    }

    public C2069307wu(String channel, Map bundleVersionMap) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundleVersionMap, "bundleVersionMap");
        this.LIZ = bundleVersionMap;
    }
}
