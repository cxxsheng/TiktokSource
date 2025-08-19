package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.0iyP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267260iyP {
    public final List<InterfaceC1267250iyO> LIZ;
    public final int LIZIZ;
    public final C1267240iyN LIZJ;
    public int LIZLLL;

    public final C1267240iyN LIZ(C1267240iyN c1267240iyN) {
        String string;
        if (this.LIZIZ >= this.LIZ.size()) {
            if (c1267240iyN.LIZ == null && c1267240iyN.LIZJ != null) {
                String str = c1267240iyN.LIZIZ;
                if (str != null && !str.isEmpty()) {
                    String strRelease = c1267240iyN.LIZIZ;
                    String strRelease2 = c1267240iyN.LIZJ;
                    if (!strRelease2.isEmpty() && !strRelease2.equals("/")) {
                        if (strRelease2.charAt(0) == '/') {
                            if (!strRelease.equals("/")) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strRelease);
                                sb.append(strRelease2);
                                strRelease2 = StringBuilderCache.release(sb);
                            }
                        } else if (strRelease.equals("/")) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strRelease);
                            sb2.append(strRelease2);
                            strRelease2 = StringBuilderCache.release(sb2);
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strRelease);
                            sb3.append('/');
                            sb3.append(strRelease2);
                            strRelease = StringBuilderCache.release(sb3);
                            strRelease2 = strRelease;
                        }
                        c1267240iyN.LIZ = strRelease2;
                    } else {
                        strRelease2 = strRelease;
                        c1267240iyN.LIZ = strRelease2;
                    }
                } else {
                    c1267240iyN.LIZ = c1267240iyN.LIZJ;
                    return c1267240iyN;
                }
            }
            return c1267240iyN;
        }
        int i = this.LIZLLL + 1;
        this.LIZLLL = i;
        if (i <= 1) {
            List<InterfaceC1267250iyO> list = this.LIZ;
            int i2 = this.LIZIZ;
            C1267260iyP c1267260iyP = new C1267260iyP(list, i2 + 1, c1267240iyN);
            InterfaceC1267250iyO interfaceC1267250iyO = list.get(i2);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("FileResolver = ");
            if (interfaceC1267250iyO != null) {
                string = interfaceC1267250iyO.toString();
            } else {
                string = "";
            }
            sb4.append(string);
            sb4.append(" file = ");
            sb4.append(c1267240iyN.LIZ);
            StringBuilderCache.release(sb4);
            C1267240iyN c1267240iyNLIZ = interfaceC1267250iyO.LIZ(c1267260iyP);
            if (c1267240iyNLIZ != null) {
                if (c1267240iyNLIZ.LIZ != null) {
                    return c1267240iyNLIZ;
                }
                C1267320iyV.LIZ.getClass();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("resolver ");
                sb5.append(interfaceC1267250iyO);
                sb5.append(" returned a file with no body");
                throw new IllegalStateException(StringBuilderCache.release(sb5));
            }
            C1267320iyV.LIZ.getClass();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("resolver ");
            sb6.append(interfaceC1267250iyO);
            sb6.append(" returned null");
            throw new NullPointerException(StringBuilderCache.release(sb6));
        }
        C1267320iyV.LIZ.getClass();
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("FileResolver ");
        sb7.append(this.LIZ.get(this.LIZIZ - 1));
        sb7.append(" must call handle() exactly once");
        throw new IllegalStateException(StringBuilderCache.release(sb7));
    }

    public C1267260iyP(List<InterfaceC1267250iyO> list, int i, C1267240iyN c1267240iyN) {
        this.LIZ = list;
        this.LIZIZ = i;
        this.LIZJ = c1267240iyN;
    }
}
