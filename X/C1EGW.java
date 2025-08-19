package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1EGW, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EGW {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final JSONObject LIZJ;

    public C1EGW(String path, String version, JSONObject apiConfig, JSONObject pageDsl) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(apiConfig, "apiConfig");
        Intrinsics.checkNotNullParameter(pageDsl, "pageDsl");
        this.LIZ = version;
        this.LIZIZ = apiConfig;
        this.LIZJ = pageDsl;
    }
}
