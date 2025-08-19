package X;

import android.net.Network;
import com.bytedance.kite_device.constants.NetworkMethodEnum;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.0HQR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HQR {
    public String LIZ;
    public final NetworkMethodEnum LIZIZ;
    public final Map<String, String> LIZJ;
    public final Map<String, String> LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final Network LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTRequest{baseUrl='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", method=");
        sb.append(this.LIZIZ);
        sb.append(", headers=");
        sb.append(this.LIZJ);
        sb.append(", queryParams=");
        sb.append(this.LIZLLL);
        sb.append(", body=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0HQR(String str, NetworkMethodEnum networkMethodEnum, Map<String, String> map, Map<String, String> map2, String str2) {
        this.LIZ = str;
        this.LIZIZ = networkMethodEnum;
        this.LIZJ = map;
        this.LIZLLL = map2;
        this.LJ = str2;
    }

    public C0HQR(String str, Network network, NetworkMethodEnum networkMethodEnum, Map map, Map map2, String str2) {
        this.LIZ = str;
        this.LJFF = true;
        this.LJI = network;
        this.LIZIZ = networkMethodEnum;
        this.LIZJ = map;
        this.LIZLLL = map2;
        this.LJ = str2;
    }
}
