package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.BaseGetResourceException;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.Md5InvalidException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttmd5.TTMd5;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.HashMap;

/* renamed from: X.17tb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21216017tb implements InterfaceC21216217td<String>, InterfaceC21216117tc<String> {
    public final InterfaceC21216217td<String> a;
    public InterfaceC21216117tc<String> b;

    public C21216017tb(InterfaceC21216217td interfaceC21216217td) {
        this.a = interfaceC21216217td;
    }

    @Override // X.InterfaceC21216217td
    public final void LIZ(C21215217tT c21215217tT, InterfaceC21216117tc<String> interfaceC21216117tc) {
        this.b = interfaceC21216117tc;
        this.a.LIZ(c21215217tT, this);
    }

    @Override // X.InterfaceC21216117tc
    public final void LJI(C21215217tT c21215217tT, BaseGetResourceException baseGetResourceException) {
        InterfaceC21216117tc<String> interfaceC21216117tc = this.b;
        if (interfaceC21216117tc != null) {
            interfaceC21216117tc.LJI(c21215217tT, baseGetResourceException);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0147: IGET (r0 I:long) = (r4 I:X.17tT) (LINE:34013511) X.17tT.LIZ long, block:B:36:0x0137 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0179: INVOKE 
      (r5 I:X.17tb)
      (r4 I:X.17tT)
      (r2 I:com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.BaseGetResourceException)
     VIRTUAL call: X.17tb.LJI(X.17tT, com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.BaseGetResourceException):void A[MD:(X.17tT, com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.BaseGetResourceException):void (m)] (LINE:34013561), block:B:36:0x0137 */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.17tT] */
    @Override // X.InterfaceC21216117tc
    public final void LJFF(C21215217tT c21215217tT, String str) throws Throwable {
        ?? r4;
        C21216017tb c21216017tbLJI;
        String strLIZ;
        boolean zEquals;
        String str2;
        String str3 = str;
        try {
            File file = new File(str3);
            final HashMap map = new HashMap();
            map.put("assets", String.valueOf(c21215217tT.LIZ));
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str4 = "md5";
            if (C1641000shD.LIZ() && (c21215217tT instanceof C21214117tI) && ((C21214117tI) c21215217tT).LJIILJJIL != null && !((C21214117tI) c21215217tT).LJIILJJIL.isEmpty()) {
                strLIZ = TTMd5.ttmd5(file);
                zEquals = ((C21214117tI) c21215217tT).LJIILJJIL.equals(strLIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TTMD5 isOK:");
                sb.append(zEquals);
                sb.append(" file:");
                sb.append(str3);
                C21223317um.LIZIZ("OptMD5Producer", StringBuilderCache.release(sb), null);
                if (!zEquals) {
                    str2 = "ttmd5E";
                } else {
                    str2 = "ttmd5";
                }
                map.put("type", str2);
                if (!zEquals) {
                    strLIZ = C0HG6.LIZ(file);
                    zEquals = c21215217tT.LIZJ.equals(strLIZ);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MD5 isOK:");
                    sb2.append(zEquals);
                    sb2.append(" file:");
                    sb2.append(str3);
                    C21223317um.LIZIZ("OptMD5Producer", StringBuilderCache.release(sb2), null);
                    if (!zEquals) {
                        str4 = "md5E";
                    }
                    map.put("type", str4);
                }
            } else {
                strLIZ = C0HG6.LIZ(file);
                zEquals = c21215217tT.LIZJ.equals(strLIZ);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("MD5 isOK:");
                sb3.append(zEquals);
                sb3.append(" file:");
                sb3.append(str3);
                C21223317um.LIZIZ("OptMD5Producer", StringBuilderCache.release(sb3), null);
                if (!zEquals) {
                    str4 = "md5E";
                }
                map.put("type", str4);
            }
            map.put("time", String.valueOf((int) (System.currentTimeMillis() - jCurrentTimeMillis)));
            GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0svU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1645650soi.LJJJLIIL("livesdk_live_asset_download_md5", map);
                }
            });
            if (!zEquals) {
                LJI(c21215217tT, new Md5InvalidException(String.format("File %1$s md5 is not equals", str3), c21215217tT, strLIZ));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(str3.substring(0, str3.lastIndexOf(File.separator) + 1));
                InterfaceC21215417tV interfaceC21215417tV = C1645910sp8.LIZ;
                sb4.append(".fetched");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(StringBuilderCache.release(sb4)));
                return;
            }
            InterfaceC21216117tc<String> interfaceC21216117tc = this.b;
            if (interfaceC21216117tc != null) {
                interfaceC21216117tc.LJFF(c21215217tT, str3);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.do.opt6", "ores", "java/lang/Exception", ProfileManager.VERSION);
            final HashMap map2 = new HashMap();
            map2.put("assets", String.valueOf(r4.LIZ));
            map2.put("type", "error");
            map2.put("time", "0");
            GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0svU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1645650soi.LJJJLIIL("livesdk_live_asset_download_md5", map2);
                }
            });
            c21216017tbLJI.LJI(r4, new Md5InvalidException(String.format("File %1$s md5 error", str3), e, r4, ""));
        }
    }
}
