package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.1A2k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177151A2k {
    public static final Object LJ = new Object();
    public static volatile C2177151A2k LJFF;
    public final ConcurrentHashMap<String, Long> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C2177171A2m> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C2177161A2l> LIZJ = new ConcurrentHashMap<>();
    public final boolean LIZLLL = true;

    public static C2177151A2k LIZ() {
        if (LJFF == null) {
            synchronized (LJ) {
                if (LJFF == null) {
                    LJFF = new C2177151A2k();
                }
            }
        }
        return LJFF;
    }

    public final void LIZIZ(long j, String str, boolean z, boolean z2) {
        int value;
        int i;
        int i2;
        int i3;
        long j2;
        if (this.LIZLLL && !StringUtils.isEmpty(str)) {
            int i4 = 0;
            if (C2177181A2n.LJFF != null) {
                value = NetworkUtils.getNetworkType(C2177181A2n.LJFF.LIZ).getValue();
            } else {
                value = 0;
            }
            if (value == NetworkUtils.NetworkType.WIFI.getValue() || value == NetworkUtils.NetworkType.MOBILE_4G.getValue() || value == NetworkUtils.NetworkType.MOBILE_3G.getValue() || value == NetworkUtils.NetworkType.MOBILE_3G_H.getValue() || value == NetworkUtils.NetworkType.MOBILE_3G_HP.getValue() || value == NetworkUtils.NetworkType.MOBILE_5G.getValue()) {
                try {
                    if ((C2177181A2n.LJFF == null || C2177181A2n.LJFF.LIZIZ != 2) && z2) {
                        if (this.LIZJ.containsKey("p.pstap.com")) {
                            C2177161A2l c2177161A2l = this.LIZJ.get("p.pstap.com");
                            if (!z || j <= 0) {
                                c2177161A2l.LIZIZ++;
                            } else {
                                c2177161A2l.LIZ++;
                                c2177161A2l.LIZJ += j;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (jCurrentTimeMillis - c2177161A2l.LIZLLL > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                                int i5 = c2177161A2l.LIZ;
                                if (i5 > 0) {
                                    j2 = c2177161A2l.LIZJ / i5;
                                } else {
                                    j2 = 0;
                                }
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("error", c2177161A2l.LIZIZ);
                                jSONObject.put("success", c2177161A2l.LIZ);
                                jSONObject.put("average_duration", j2);
                                if (C2177181A2n.LJFF != null && C2177181A2n.LJFF.LIZIZ == 1) {
                                    jSONObject.put("has_opt", 1);
                                }
                                c2177161A2l.LIZIZ = 0;
                                c2177161A2l.LIZ = 0;
                                c2177161A2l.LIZJ = 0L;
                                c2177161A2l.LIZLLL = jCurrentTimeMillis;
                            }
                        } else {
                            if (z) {
                                i3 = 0;
                            } else {
                                i3 = 1;
                            }
                            this.LIZJ.put("p.pstap.com", new C2177161A2l(z ? 1 : 0, i3, j));
                        }
                    }
                } catch (Throwable unused) {
                }
                if (C2177181A2n.LJFF != null && C2177181A2n.LJFF.LIZIZ == 1) {
                    try {
                        String host = Uri.parse(str).getHost();
                        if (this.LIZIZ.containsKey(host)) {
                            C2177171A2m c2177171A2m = this.LIZIZ.get(host);
                            if (c2177171A2m == null || c2177171A2m.LIZJ) {
                                return;
                            }
                            if (!z) {
                                c2177171A2m.LIZ++;
                            }
                            c2177171A2m.LIZIZ++;
                            int i6 = c2177171A2m.LIZ;
                            if (C2177181A2n.LJFF != null && C2177181A2n.LJFF.LIZLLL > 0) {
                                i2 = C2177181A2n.LJFF.LIZLLL;
                            } else {
                                i2 = 5;
                            }
                            if (i6 >= i2 && (c2177171A2m.LIZ * 100) / c2177171A2m.LIZIZ >= 10) {
                                c2177171A2m.LIZJ = true;
                                c2177171A2m.LIZIZ = 0;
                                c2177171A2m.LIZ = 0;
                                this.LIZ.put(host, Long.valueOf(System.currentTimeMillis()));
                                return;
                            }
                            if (c2177171A2m.LIZIZ > c2177171A2m.LIZLLL) {
                                c2177171A2m.LIZIZ = 0;
                                c2177171A2m.LIZ = 0;
                                c2177171A2m.LIZJ = false;
                                return;
                            }
                            return;
                        }
                        if (!z) {
                            i4 = 1;
                        }
                        if (C2177181A2n.LJFF != null && C2177181A2n.LJFF.LJ > 0) {
                            i = C2177181A2n.LJFF.LJ;
                        } else {
                            i = 50;
                        }
                        this.LIZIZ.put(host, new C2177171A2m(i4, i));
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }
        }
    }
}
