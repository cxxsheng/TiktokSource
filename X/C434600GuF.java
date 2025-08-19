package X;

import O.O;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.videoarch.liveplayer.INetworkClient;
import com.ss.videoarch.liveplayer.log.LiveError;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.text.Normalizer;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.regex.Pattern;

/* renamed from: X.0GuF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C434600GuF {
    public static volatile long LJIIIIZZ;
    public static final Pattern LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$");
    public static final Pattern LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$");
    public final ExecutorService LIZ;
    public INetworkClient LIZIZ;
    public final Context LIZJ;
    public Future LIZLLL;
    public volatile boolean LJ;
    public String LJFF;
    public volatile InterfaceC434540Gu9 LJI;
    public volatile String LJII;

    public static String LIZ(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1385953652);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public final String LIZIZ() {
        LJIIL();
        return this.LJII;
    }

    public final void LJIIL() {
        ExecutorService executorService;
        if (SystemClock.elapsedRealtime() - LJIIIIZZ < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL || (executorService = this.LIZ) == null || executorService.isShutdown()) {
            return;
        }
        this.LIZ.submit(new Runnable() { // from class: X.0GuH
            public CallbackRunnable _d_p;

            public static String LIZ(InetAddress inetAddress) {
                if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
                    return inetAddress.getHostAddress();
                }
                Object[] objArr = new Object[0];
                if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
                    return inetAddress.getHostAddress();
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                extraInfo.setHashTokenValue(-2130110462);
                extraInfo.psm = 1;
                Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                    return (String) resultPreInvoke.getReturnValue();
                }
                String hostAddress = inetAddress.getHostAddress();
                heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
                return hostAddress;
            }

            @Override // java.lang.Runnable
            public final void run() throws UnknownHostException {
                try {
                    InetAddress byName = InetAddress.getByName("whoami.akamai.net");
                    if (byName != null) {
                        this.a.LJII = LIZ(byName);
                        C434600GuF.LJIIIIZZ = SystemClock.elapsedRealtime();
                        MyLog.d("DnsHelper", O.C("update dns server ip:", this.a.LJII));
                    }
                } catch (UnknownHostException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.n.DnsHelper$3", "ru", "java/net/UnknownHostException", ProfileManager.VERSION);
                }
            }
        });
    }

    public static String LIZLLL(String str) {
        if (str != null && str.length() != 0) {
            C434640GuJ c434640GuJLIZJ = LIZJ(str);
            return str.substring(c434640GuJLIZJ.LIZ, c434640GuJLIZJ.LIZIZ);
        }
        return null;
    }

    public static boolean LJI(String str) {
        if (str != null && str.length() >= 7 && str.length() <= 15 && !"".equals(str)) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([1-9]|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])(\\.(\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])){3}").matcher(str).find();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.n.DnsHelper", "isip", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static C434640GuJ LIZJ(String str) {
        if (str != null && str.length() != 0) {
            int iIndexOf = str.indexOf("://") + 3;
            int length = str.length();
            int i = iIndexOf;
            int i2 = -1;
            while (iIndexOf < length) {
                char cCharAt = str.charAt(iIndexOf);
                if (cCharAt == '#' || cCharAt == '/') {
                    break;
                }
                if (cCharAt != ':') {
                    if (cCharAt == '?') {
                        break;
                    }
                    if (cCharAt == '@') {
                        i = iIndexOf + 1;
                    }
                } else {
                    i2 = iIndexOf;
                }
                iIndexOf++;
            }
            if (i2 == -1) {
                i2 = iIndexOf;
            }
            return new C434640GuJ(i, i2, iIndexOf);
        }
        return null;
    }

    public static boolean LJII(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            MyLog.i("DnsHelper", "IP address is null");
            return false;
        }
        if (z) {
            return str.contains(".");
        }
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(([0-9])|([1-9]\\d)|(([1]\\d{2})|(([2][0-4]\\d)|([2][5][0-5]))))(.(([0-9])|([1-9]\\d)|(([1]\\d{2})|(([2][0-4]\\d)|([2][5][0-5]))))){3}").matcher(Normalizer.normalize(str, Normalizer.Form.NFKC)).matches();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.n.DnsHelper", "isValidIPv4Addr", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LJIIIIZZ(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            MyLog.d("DnsHelper", "IP address is null");
            return false;
        }
        if (z) {
            return str.contains(Constants.COLON_SEPARATOR);
        }
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFKC);
        try {
            if (!LJIIIZ.matcher(strNormalize).matches()) {
                if (!LJIIJ.matcher(strNormalize).matches()) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.n.DnsHelper", "isValidIpv6Addr", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public C434600GuF(Context context, ExecutorService executorService, INetworkClient iNetworkClient) {
        this.LIZJ = context;
        this.LIZ = executorService;
        this.LIZIZ = iNetworkClient;
    }

    public static String LJ(String str, String str2, boolean z) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            C434640GuJ c434640GuJLIZJ = LIZJ(str);
            boolean zStartsWith = str.startsWith("http");
            boolean zLJIIIIZZ = LJIIIIZZ(str2, z);
            if (z) {
                if (zLJIIIIZZ && !str2.contains("[")) {
                    str2 = String.format("[%s]", str2);
                }
            } else if (zLJIIIIZZ) {
                str2 = String.format("[%s]", str2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str.substring(0, c434640GuJLIZJ.LIZ));
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            int i = c434640GuJLIZJ.LIZIZ;
            if (c434640GuJLIZJ.LIZJ != -1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(str.substring(c434640GuJLIZJ.LIZIZ, c434640GuJLIZJ.LIZJ));
                strRelease = StringBuilderCache.release(sb2);
                i = c434640GuJLIZJ.LIZJ;
            }
            if (!zStartsWith) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("/");
                sb3.append(LIZLLL(str));
                strRelease = StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append(str.substring(i));
            return StringBuilderCache.release(sb4);
        }
        return null;
    }

    public static String LJFF(String str, String str2, boolean z) {
        C434640GuJ c434640GuJ = null;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return null;
        }
        if (str != null && str.length() != 0) {
            int iIndexOf = str.indexOf("://") + 3;
            int length = str.length();
            int i = -1;
            int i2 = iIndexOf;
            while (iIndexOf < length) {
                char cCharAt = str.charAt(iIndexOf);
                if (cCharAt == '#' || cCharAt == '/') {
                    break;
                }
                if (cCharAt != ':') {
                    if (cCharAt != ']') {
                        if (cCharAt == '?') {
                            break;
                        }
                        if (cCharAt == '@') {
                            i2 = iIndexOf + 1;
                        }
                    } else if (z) {
                    }
                    iIndexOf++;
                } else if (!z) {
                }
                i = iIndexOf;
                iIndexOf++;
            }
            if (i == -1) {
                i = iIndexOf;
            }
            c434640GuJ = new C434640GuJ(i2, i, iIndexOf);
        }
        str.startsWith("http");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str.substring(0, c434640GuJ.LIZ));
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        int i3 = c434640GuJ.LIZIZ;
        if (c434640GuJ.LIZJ != -1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(str.substring(c434640GuJ.LIZIZ, c434640GuJ.LIZJ));
            strRelease = StringBuilderCache.release(sb2);
            i3 = c434640GuJ.LIZJ;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(str.substring(i3));
        return StringBuilderCache.release(sb3);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(final java.lang.String r17, final java.util.List<java.lang.String> r18, X.InterfaceC434540Gu9 r19) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C434600GuF.LJIIJJI(java.lang.String, java.util.List, X.0Gu9):void");
    }

    public final void LJIIIZ(boolean z, String str, String str2, LiveError liveError, boolean z2) {
        LJIIJ(z, str, str2, null, liveError, z2);
    }

    public final void LJIIJ(boolean z, String str, String str2, List<String> list, LiveError liveError, boolean z2) {
        InterfaceC434540Gu9 interfaceC434540Gu9;
        if (this.LJ == z && (interfaceC434540Gu9 = this.LJI) != null) {
            if (z2 && str2 != null) {
                C434550GuA c434550GuA = new C434550GuA();
                c434550GuA.LIZIZ = System.currentTimeMillis();
                c434550GuA.LIZ = str2;
                c434550GuA.LIZJ = false;
                ConcurrentHashMap<String, C434550GuA> concurrentHashMap = C434360Gtr.LIZ().LIZ;
                if (concurrentHashMap != null) {
                    concurrentHashMap.put(str, c434550GuA);
                }
                ConcurrentHashMap<String, List<String>> concurrentHashMap2 = C434360Gtr.LIZ().LIZIZ;
                if (concurrentHashMap2 != null) {
                    concurrentHashMap2.put(str, list);
                }
            }
            interfaceC434540Gu9.LIZ(str, str2, liveError, z2);
        }
    }
}
