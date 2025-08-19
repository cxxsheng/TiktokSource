package X;

import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostNetworkDepend;
import com.bytedance.sdk.xbridge.cn.runtime.network.RequestMethod;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KYT, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KYT {
    public final String LIZ;
    public LinkedHashMap<String, String> LIZIZ;
    public boolean LIZJ;
    public Map<String, String> LIZLLL;
    public byte[] LJ;
    public String LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public LinkedHashMap<String, File> LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;

    public C0KYT(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LJIIJJI = -1;
    }

    public final C0KYU LIZ(IHostNetworkDepend hostNetworkDepend) {
        Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
        C1295480jhv c1295480jhv = C1295480jhv.LIZ;
        RequestMethod requestMethod = RequestMethod.POST;
        c1295480jhv.getClass();
        return C1295480jhv.LJFF(requestMethod, this, hostNetworkDepend);
    }
}
