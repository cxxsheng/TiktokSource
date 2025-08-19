package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.log.MiraLogger;
import java.io.ByteArrayInputStream;
import java.io.IOException;

/* renamed from: X.19sR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21718419sR {
    public static int LIZ(C21718819sV c21718819sV) {
        long j;
        C21718919sW c21718919sWLIZ = c21718819sV.a.LIZ();
        synchronized (c21718919sWLIZ) {
            j = c21718919sWLIZ.a;
        }
        return (int) j;
    }

    public static void LIZIZ(byte[] bArr, C21719219sZ c21719219sZ) throws IOException {
        C21718519sS c21718519sS = new C21718519sS(bArr, c21719219sZ);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        if (c21718519sS.LJFF) {
            c21718519sS.LJFF = false;
            c21718519sS.LJ = null;
            c21718519sS.LJI = null;
            C21719119sY c21719119sY = c21718519sS.LJII;
            c21719119sY.LIZIZ = 0;
            c21719119sY.LIZJ = 0;
            c21718519sS.LJIIIZ = -1;
            c21718519sS.LJIIJ = null;
        }
        c21718519sS.LJ = new C21718819sV(new C21718719sU(new C21718919sW(byteArrayInputStream)));
        while (c21718519sS.LJ != null) {
            try {
                c21718519sS.LIZ();
                if (c21718519sS.LJIIIZ == 1) {
                    return;
                }
            } catch (IOException e) {
                if (c21718519sS.LJFF) {
                    c21718519sS.LJFF = false;
                    c21718519sS.LJ = null;
                    c21718519sS.LJI = null;
                    C21719119sY c21719119sY2 = c21718519sS.LJII;
                    c21719119sY2.LIZIZ = 0;
                    c21719119sY2.LIZJ = 0;
                }
                throw e;
            }
        }
        throw new RuntimeException("Parser is not opened.");
    }

    public static void LIZLLL(String str, byte[] bArr, C21719219sZ c21719219sZ) throws IOException {
        if (TextUtils.isEmpty(str) || !c21719219sZ.LIZLLL.contains(str)) {
            return;
        }
        if (str.equals("AndroidManifest.xml")) {
            LIZIZ(bArr, c21719219sZ);
            return;
        }
        if ((!str.endsWith(".xml") || !str.startsWith("res/")) && !TextUtils.equals(str, "AndroidManifest.xml")) {
            if (!str.equals("resources.arsc")) {
                return;
            }
            C21718319sQ c21718319sQ = new C21718319sQ(bArr, c21719219sZ);
            c21718319sQ.LIZIZ();
            c21718319sQ.LIZ(2);
            int i = c21718319sQ.LIZJ.readInt();
            C21719319sa.LIZ(c21718319sQ.LIZJ);
            c21718319sQ.LIZIZ();
            for (int i2 = 0; i2 < i; i2++) {
                c21718319sQ.LIZ(512);
                c21718319sQ.LIZJ.readInt();
                c21718319sQ.LIZJ.skipBytes(256);
                c21718319sQ.LIZJ.skipBytes(4);
                c21718319sQ.LIZJ.skipBytes(4);
                c21718319sQ.LIZJ.skipBytes(4);
                c21718319sQ.LIZJ.skipBytes(4);
                if (c21718319sQ.LJ.LIZIZ == 288 && c21718319sQ.LIZJ.readInt() > 0) {
                    throw new RuntimeException("don't support");
                }
                C21719319sa.LIZ(c21718319sQ.LIZJ);
                C21719319sa.LIZ(c21718319sQ.LIZJ);
                c21718319sQ.LIZIZ();
                while (true) {
                    short s = c21718319sQ.LJ.LIZ;
                    if (s != 514) {
                        if (s != 515) {
                            break;
                        }
                        c21718319sQ.LIZ(515);
                        int i3 = c21718319sQ.LIZJ.readInt();
                        for (int i4 = 0; i4 < i3; i4++) {
                            c21718319sQ.LIZJ.readInt();
                            c21718319sQ.LIZJ.skipBytes(256);
                        }
                        while (c21718319sQ.LIZIZ().LIZ == 513) {
                            c21718319sQ.LJ();
                        }
                    } else {
                        c21718319sQ.LJ();
                    }
                }
            }
            return;
        }
        LIZIZ(bArr, c21719219sZ);
    }

    public static int LIZJ(byte[] bArr, int i, int i2, InterfaceC21719519sc interfaceC21719519sc) {
        if (i >= 2130706432) {
            C21719219sZ c21719219sZ = (C21719219sZ) interfaceC21719519sc;
            c21719219sZ.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("0x");
            sb.append(Integer.toHexString(i));
            String strRelease = StringBuilderCache.release(sb);
            String str = (String) c21719219sZ.LIZ.opt(strRelease);
            if (str != null) {
                int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(Mira.LIZ.getResources(), str.split(" ")[1], str.split(" ")[0], Mira.LIZ.getPackageName());
                if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier == 0) {
                    iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(Mira.LIZ.getResources(), str.split(" ")[1].replaceAll("_", "."), str.split(" ")[0], Mira.LIZ.getPackageName());
                }
                if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier == 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getIdentifier failed. resName is ");
                    sb2.append(str);
                    MiraLogger.LJ("mira/install", StringBuilderCache.release(sb2));
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("0x");
                    sb3.append(Integer.toHexString(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier));
                    String strRelease2 = StringBuilderCache.release(sb3);
                    if (TextUtils.equals(c21719219sZ.LIZIZ.optString(strRelease), str)) {
                        c21719219sZ.LIZIZ.remove(strRelease);
                    }
                    try {
                        c21719219sZ.LIZIZ.put(strRelease2, str);
                    } catch (Throwable th) {
                        MiraLogger.LJFF("mira/install", "update resMappingBak failed.", th);
                    }
                    if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != i) {
                        int[] iArr = c21719219sZ.LIZJ;
                        iArr[0] = iArr[0] + 1;
                    }
                    i = iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
                }
            }
            byte b = (byte) (i >> 0);
            byte[] bArr2 = {b, (byte) (i >> 8), (byte) (i >> 16), (byte) (i >> 24)};
            bArr[i2] = b;
            bArr[i2 + 1] = bArr2[1];
            bArr[i2 + 2] = bArr2[2];
            bArr[i2 + 3] = bArr2[3];
        }
        return i;
    }
}
