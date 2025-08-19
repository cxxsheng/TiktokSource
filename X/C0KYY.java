package X;

import com.bytedance.ies.xbridge.base.runtime.depend.IHostNetworkDepend;
import com.bytedance.ies.xbridge.base.runtime.network.RequestMethod;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KYY, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KYY {
    public final String LIZ;
    public LinkedHashMap<String, String> LIZIZ;
    public boolean LIZJ;
    public Map<String, String> LIZLLL;
    public byte[] LJ;
    public String LJFF;
    public LinkedHashMap<String, File> LJI;

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url:");
        sb.append(this.LIZ);
        sb.append(",params:");
        sb.append(this.LIZLLL);
        sb.append(",headers:");
        sb.append(this.LIZIZ);
        sb.append(",contentType:");
        sb.append(this.LJFF);
        sb.append(",postFilePart:");
        sb.append(this.LJI);
        return StringBuilderCache.release(sb);
    }

    public C0KYY(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
    }

    public final C0KYZ LIZ(IHostNetworkDepend hostNetworkDepend) {
        Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
        C1295490jhw c1295490jhw = C1295490jhw.LIZ;
        RequestMethod requestMethod = RequestMethod.POST;
        c1295490jhw.getClass();
        return C1295490jhw.LJFF(requestMethod, this, hostNetworkDepend);
    }
}
