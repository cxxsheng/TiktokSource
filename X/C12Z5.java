package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork;
import com.bytedance.android.livesdk.config.LiveTraceCommonParamsOptConfig;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Endpoint;
import com.bytedance.retrofit2.client.Header;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: X.12Z5, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12Z5<T> {
    public static final Pattern LJIILJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final CallAdapter<?, ?> LJ;
    public final Type LJFF;
    public final AbstractC1291580jbd<?>[] LJI;
    public final Endpoint LJII;
    public LiveTraceCommonParamsOptConfig LJIIIIZZ;
    public long LJIIIZ = -1;
    public Map<String, String> LJIIJ = new HashMap();
    public Map<String, String> LJIIJJI = new HashMap();
    public final List<Header> LJIIL;
    public final String LJIILIIL;

    public static Map LIZIZ() {
        HashMap map = new HashMap(32);
        map.putAll(((IMiddlewareNetworkService) ServiceManager.getService(IMiddlewareNetworkService.class)).getCommonParams());
        map.putAll(((IMiddlewareHostNetwork) ServiceManager.getService(IMiddlewareHostNetwork.class)).getCommonParams());
        return map;
    }

    public static Class<?> LIZ(Class<?> cls) {
        if (Boolean.TYPE == cls) {
            return Boolean.class;
        }
        if (Byte.TYPE == cls) {
            return Byte.class;
        }
        if (Character.TYPE == cls) {
            return Character.class;
        }
        if (Double.TYPE == cls) {
            return Double.class;
        }
        if (Float.TYPE == cls) {
            return Float.class;
        }
        if (Integer.TYPE == cls) {
            return Integer.class;
        }
        if (Long.TYPE == cls) {
            return Long.class;
        }
        if (Short.TYPE == cls) {
            return Short.class;
        }
        return cls;
    }

    public C12Z5(C19877512jC<T> c19877512jC) {
        this.LIZ = c19877512jC.LJIILLIIL;
        this.LIZIZ = c19877512jC.LJIIJJI;
        this.LIZJ = c19877512jC.LJIILJJIL;
        this.LIZLLL = c19877512jC.LJIILIIL;
        this.LJ = c19877512jC.LJFF;
        this.LJFF = c19877512jC.LJI;
        this.LJI = c19877512jC.LJIILL;
        this.LJII = c19877512jC.LIZ.server();
        this.LJIIL = c19877512jC.LJIJ;
        this.LJIILIIL = c19877512jC.LJIJI;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C12Z6 LIZJ(java.lang.Object... r11) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C12Z5.LIZJ(java.lang.Object[]):X.12Z6");
    }
}
