package X;

import Y.ARunnableS363S0100000_27;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0jLj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281720jLj {
    public static boolean LJI;
    public static boolean LJII;
    public static InterfaceC1095060eUf LJIIIIZZ;
    public final ConcurrentHashMap<String, Object> LIZ = new ConcurrentHashMap<>();
    public CopyOnWriteArrayList<C1281730jLk> LIZIZ = null;
    public CopyOnWriteArrayList<C1281730jLk> LIZJ = null;
    public CopyOnWriteArrayList<Integer> LIZLLL = null;
    public C1281730jLk LJ = null;
    public int LJFF = 0;

    public final void LJ() {
        CopyOnWriteArrayList<C1281730jLk> copyOnWriteArrayList = this.LIZJ;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            return;
        }
        if (this.LIZJ.size() > 0 && this.LIZJ.get(0).LJ == -1) {
            return;
        }
        C1C7B.LIZ(new ARunnableS363S0100000_27(this, 95), false);
    }

    public final void LIZ(C1281730jLk c1281730jLk) {
        if (LJII && LJIIIIZZ != null) {
            LIZIZ(null, c1281730jLk);
        } else {
            LIZIZ(LIZLLL("/proc/self/stat"), c1281730jLk);
        }
        float f = c1281730jLk.LJII;
        if (f > 0.0f) {
            this.LIZ.put("proc", Float.valueOf(f));
        }
    }

    public static long LIZJ(String str) {
        if (str != null && !str.isEmpty()) {
            char[] charArray = str.toCharArray();
            String str2 = null;
            int i = 0;
            String str3 = null;
            int i2 = 0;
            int i3 = 0;
            boolean z = false;
            while (true) {
                if (i >= charArray.length) {
                    break;
                }
                char c = charArray[i];
                if (c == ' ') {
                    if (i2 == 12) {
                        str3 = new String(charArray, i3, i - i3);
                    } else if (i2 == 13) {
                        str2 = new String(charArray, i3, i - i3);
                        break;
                    }
                    if (z) {
                        i2++;
                        i3 = i + 1;
                    }
                } else if (c == ')') {
                    z = true;
                }
                i++;
            }
            if (str3 != null && str2 != null) {
                try {
                    return (Integer.parseInt(str3) + Integer.parseInt(str2)) * 10;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.tt.pla11.thr1", "pati", "java/lang/Throwable", ProfileManager.VERSION);
                    return -1L;
                }
            }
            return -1L;
        }
        return -1L;
    }

    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0076: MOVE (r0 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]) (LINE:17170550), block:B:38:0x0076 */
    public static String LIZLLL(String str) throws Throwable {
        FileInputStream fileInputStream;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2;
        BufferedInputStream bufferedInputStream3 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Throwable th) {
                th = th;
                bufferedInputStream3 = bufferedInputStream2;
            }
        } catch (Exception e) {
            e = e;
            fileInputStream = null;
            bufferedInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        try {
            bufferedInputStream = new BufferedInputStream(fileInputStream);
            try {
                StringBuilder sb = new StringBuilder();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    sb.append(new String(bArr, 0, i));
                }
                String string = sb.toString();
                try {
                    bufferedInputStream.close();
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.tt.pla11.thr1", "reafi", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                try {
                    fileInputStream.close();
                    return string;
                } catch (IOException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.tt.pla11.thr1", "reafi", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    return string;
                }
            } catch (Exception e4) {
                e = e4;
                CatcherTrace.reportThrowable(e, "c.s.tt.pla11.thr1", "reafi", "java/lang/Exception", ProfileManager.VERSION);
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.tt.pla11.thr1", "reafi", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                    }
                }
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                        return "";
                    } catch (IOException e6) {
                        CatcherTrace.reportThrowable(e6, "c.s.tt.pla11.thr1", "reafi", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                        return "";
                    }
                }
                return "";
            }
        } catch (Exception e7) {
            e = e7;
            bufferedInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (bufferedInputStream3 != null) {
                try {
                    bufferedInputStream3.close();
                } catch (IOException e8) {
                    CatcherTrace.reportThrowable(e8, "c.s.tt.pla11.thr1", "reafi", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
                }
            }
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                    throw th;
                } catch (IOException e9) {
                    CatcherTrace.reportThrowable(e9, "c.s.tt.pla11.thr1", "reafi", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e9);
                    throw th;
                }
            }
            throw th;
        }
    }

    public final void LJI(String[] strArr) {
        HashSet<String> hashSet;
        for (int i = 1; i < this.LIZIZ.size() + 1; i++) {
            if (strArr.length == 2 && strArr[1].startsWith(this.LIZIZ.get(i).LIZ)) {
                if (this.LIZIZ.get(i).LJIIIIZZ == 2) {
                    if (this.LIZIZ.get(i).LIZJ == null) {
                        this.LIZIZ.get(i).LIZJ = new HashSet<>();
                    }
                    if (this.LIZIZ.get(i).LIZLLL == null) {
                        this.LIZIZ.get(i).LIZLLL = new HashMap<>();
                    }
                    if (this.LIZIZ.get(i).LIZJ != null && (hashSet = this.LIZIZ.get(i).LIZJ) != null && !hashSet.contains(strArr[0])) {
                        hashSet.add(strArr[0]);
                        return;
                    }
                    return;
                }
                C1281730jLk c1281730jLk = this.LIZIZ.get(i);
                c1281730jLk.LJFF = 0L;
                c1281730jLk.LJI = 0L;
                c1281730jLk.LJII = -1.0f;
                c1281730jLk.LJ = 0L;
                c1281730jLk.LIZIZ = strArr[0];
                c1281730jLk.LJFF = System.currentTimeMillis();
                return;
            }
        }
    }

    public final void LJFF(C1281730jLk c1281730jLk) {
        Object obj;
        String lowerCase;
        String strSubstring;
        if (c1281730jLk != null) {
            C1281730jLk c1281730jLk2 = this.LJ;
            if (c1281730jLk2 != null && !LJI) {
                LIZ(c1281730jLk2);
            }
            int i = c1281730jLk.LJIIIIZZ;
            if (i == 1) {
                String str = c1281730jLk.LIZIZ;
                if (str != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("/proc/self/task/");
                    sb.append(str);
                    sb.append("/stat");
                    LIZIZ(LIZLLL(StringBuilderCache.release(sb)), c1281730jLk);
                }
            } else if (i == 2 && c1281730jLk.LIZJ != null) {
                c1281730jLk.LJ = 0L;
                if (c1281730jLk.LJFF == 0) {
                    c1281730jLk.LJFF = System.currentTimeMillis();
                }
                HashSet<String> hashSet = c1281730jLk.LIZJ;
                this.LJFF = 0;
                Iterator<String> it = hashSet.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("/proc/self/task/");
                    sb2.append(next);
                    sb2.append("/stat");
                    String strLIZLLL = LIZLLL(StringBuilderCache.release(sb2));
                    if (strLIZLLL != null && !strLIZLLL.isEmpty()) {
                        long jLIZJ = LIZJ(strLIZLLL);
                        if (jLIZJ != -1) {
                            HashMap<String, Object> map = c1281730jLk.LIZLLL;
                            if (map != null) {
                                if (map.containsKey(next) && (obj = c1281730jLk.LIZLLL.get(next)) != null && jLIZJ - ((Long) obj).longValue() > 0) {
                                    this.LJFF++;
                                }
                                c1281730jLk.LIZLLL.put(next, Long.valueOf(jLIZJ));
                            }
                            c1281730jLk.LJ += jLIZJ;
                        }
                    } else {
                        it.remove();
                    }
                }
                if (c1281730jLk.LJI == 0) {
                    c1281730jLk.LJI = c1281730jLk.LJ;
                } else {
                    c1281730jLk.LJII = (c1281730jLk.LJ - r2) / (System.currentTimeMillis() - c1281730jLk.LJFF);
                }
            }
            String str2 = c1281730jLk.LIZ;
            if (str2 != null) {
                if (str2.contains(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                    int iIndexOf = c1281730jLk.LIZ.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    if (iIndexOf > 0 && (strSubstring = c1281730jLk.LIZ.substring(0, iIndexOf)) != null) {
                        lowerCase = strSubstring.toLowerCase(Locale.ROOT);
                    } else {
                        return;
                    }
                } else {
                    lowerCase = c1281730jLk.LIZ.toLowerCase(Locale.ROOT);
                }
                if (lowerCase != null) {
                    if (LJI) {
                        float f = c1281730jLk.LJII;
                        if (f != -1.0f) {
                            this.LIZ.put(lowerCase, Float.valueOf(f));
                            return;
                        }
                        return;
                    }
                    this.LIZ.put(lowerCase, Float.valueOf(c1281730jLk.LJII));
                }
            }
        }
    }

    public static void LIZIZ(String str, C1281730jLk c1281730jLk) {
        InterfaceC1095060eUf interfaceC1095060eUf;
        if (c1281730jLk == null) {
            c1281730jLk = new C1281730jLk();
        }
        if (LJII && (interfaceC1095060eUf = LJIIIIZZ) != null) {
            try {
                c1281730jLk.LJII = interfaceC1095060eUf.LIZ(Integer.parseInt(c1281730jLk.LIZIZ));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.pla11.thr1", "gsincpti", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        long jLIZJ = LIZJ(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1281730jLk.LJFF == 0 || jLIZJ == -1) {
            c1281730jLk.LJII = -1.0f;
        } else {
            c1281730jLk.LJII = (jLIZJ - c1281730jLk.LJ) / (jCurrentTimeMillis - r8);
        }
        c1281730jLk.LJ = jLIZJ;
        c1281730jLk.LJFF = jCurrentTimeMillis;
    }
}
