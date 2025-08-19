package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.annie.AnnieEnv;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oZ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1482200oZ5 {
    public static C2399231IpK LIZ(Context context, String str, String str2, JsonObject queryItems, String containerId, C1538380q1h annieContext, boolean z) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(queryItems, "queryItems");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(annieContext, "annieContext");
        Bundle bundle = annieContext.getBundle();
        if (bundle != null) {
            lValueOf = Long.valueOf(bundle.getLong("open_time"));
        } else {
            lValueOf = null;
        }
        return LIZIZ(context, str, str2, queryItems, containerId, lValueOf, z, annieContext.getBizKey());
    }

    public static C2399231IpK LIZIZ(Context context, String str, String str2, JsonObject queryItems, String containerId, Long l, boolean z, String bizKey) {
        Intrinsics.checkNotNullParameter(queryItems, "queryItems");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        if (str == null) {
            str = "";
        }
        C2399231IpK c2399231IpKLIZ = AnnieEnv.LIZ(context, str, str2, bizKey, !C1429970nCq.LIZ());
        if (str2 == null) {
            str2 = "";
        }
        c2399231IpKLIZ.LLJILJIL(str2);
        c2399231IpKLIZ.LLJJIJIIJIL(z ? 1 : 0);
        c2399231IpKLIZ.LLIIIJ(containerId);
        if (l != null) {
            c2399231IpKLIZ.LLIZLLLIL(l.toString());
            c2399231IpKLIZ.LLIIIL(l.toString());
        }
        return c2399231IpKLIZ;
    }
}
