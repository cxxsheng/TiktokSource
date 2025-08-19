package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* renamed from: X.1A78, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A78 {
    public final List<C2395101Iif> LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    public C1A78(List<C2395101Iif> list) {
        this.LIZ = list;
    }

    public final C2395101Iif LIZ(SSLSocket sSLSocket) throws UnknownServiceException {
        boolean z;
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        int size = this.LIZ.size();
        for (int i = this.LIZIZ; i < size; i++) {
            C2395101Iif c2395101Iif = this.LIZ.get(i);
            if (c2395101Iif.LIZ(sSLSocket)) {
                this.LIZIZ = i + 1;
                int i2 = this.LIZIZ;
                while (true) {
                    if (i2 < this.LIZ.size()) {
                        if (this.LIZ.get(i2).LIZ(sSLSocket)) {
                            z = true;
                            break;
                        }
                        i2++;
                    } else {
                        z = false;
                        break;
                    }
                }
                this.LIZJ = z;
                C1A79 c1a79 = C1A7B.LIZIZ;
                boolean z2 = this.LIZLLL;
                c1a79.getClass();
                String[] strArr = c2395101Iif.LIZJ;
                if (strArr != null) {
                    enabledCipherSuites = (String[]) C1292090jcS.LJIIIIZZ(String.class, strArr, sSLSocket.getEnabledCipherSuites());
                } else {
                    enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
                }
                String[] strArr2 = c2395101Iif.LIZLLL;
                if (strArr2 != null) {
                    enabledProtocols = (String[]) C1292090jcS.LJIIIIZZ(String.class, strArr2, sSLSocket.getEnabledProtocols());
                } else {
                    enabledProtocols = sSLSocket.getEnabledProtocols();
                }
                if (z2 && Arrays.asList(sSLSocket.getSupportedCipherSuites()).contains("TLS_FALLBACK_SCSV")) {
                    int length = enabledCipherSuites.length + 1;
                    String[] strArr3 = new String[length];
                    System.arraycopy(enabledCipherSuites, 0, strArr3, 0, enabledCipherSuites.length);
                    strArr3[length - 1] = "TLS_FALLBACK_SCSV";
                    enabledCipherSuites = strArr3;
                }
                C2395091Iie c2395091Iie = new C2395091Iie(c2395101Iif);
                c2395091Iie.LIZ(enabledCipherSuites);
                c2395091Iie.LIZJ(enabledProtocols);
                C2395101Iif c2395101Iif2 = new C2395101Iif(c2395091Iie);
                String[] strArr4 = c2395101Iif2.LIZLLL;
                if (strArr4 != null) {
                    sSLSocket.setEnabledProtocols(strArr4);
                }
                String[] strArr5 = c2395101Iif2.LIZJ;
                if (strArr5 != null) {
                    sSLSocket.setEnabledCipherSuites(strArr5);
                }
                return c2395101Iif;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unable to find acceptable protocols. isFallback=");
        sb.append(this.LIZLLL);
        sb.append(", modes=");
        sb.append(this.LIZ);
        sb.append(", supported protocols=");
        sb.append(Arrays.toString(sSLSocket.getEnabledProtocols()));
        throw new UnknownServiceException(StringBuilderCache.release(sb));
    }
}
