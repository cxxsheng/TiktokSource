package X;

import O.O;
import java.util.Arrays;
import java.util.Map;

/* renamed from: X.1F3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304761F3f {
    public final Map<String, String> LIZ;
    public String LIZIZ;
    public int[] LIZJ;
    public int LIZLLL;

    public C2304761F3f() {
        throw null;
    }

    public final String toString() {
        return O.C("{ modelNamePrefix: ", this.LIZIZ, ", groupIds: ", Arrays.toString(this.LIZJ), ", downsample: ", Integer.valueOf(this.LIZLLL), ", host: ", this.LIZ.get("host"), ", accessKey: ", this.LIZ.get("accessKey"), ", deviceId: ", this.LIZ.get("deviceId"), ", appVersion: ", this.LIZ.get("appVersion"), ", appID: ", this.LIZ.get("appID"), ", platformSdkVersion: ", this.LIZ.get("platformSdkVersion"), " }");
    }

    public C2304761F3f(Map map) {
        this.LIZIZ = "";
        this.LIZLLL = 1;
        this.LIZ = map;
    }
}
