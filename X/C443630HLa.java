package X;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.LogUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

/* renamed from: X.0HLa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443630HLa extends AbstractC443690HLg {
    public static volatile Pair<byte[], String> LJIIIIZZ;
    public static volatile Pair<String, byte[]> LJIIIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public volatile Map<String, String> LJI;
    public final AtomicBoolean LJII = new AtomicBoolean(false);
    public final String LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState();

    public final String LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJFF);
        sb.append("/");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC443690HLg
    public final String LIZJ(String str) {
        return LJII("device_id");
    }

    @Override // X.AbstractC443690HLg
    public final void LIZ(String str) throws IOException {
        Logger.debug();
        LJIIIIZZ("device_id", str, false);
    }

    @Override // X.AbstractC443690HLg
    public final void LIZIZ(String str) throws IOException {
        LJIIIIZZ(str, null, true);
        String str2 = LogUtils.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExternalDirectoryCacheHelper#clear key=");
        sb.append(str);
        sb.append(" path=");
        sb.append(LJI());
        sb.append(" getCachedString(key)=");
        sb.append(LJII(str));
        LogUtils.d(str2, StringBuilderCache.release(sb));
        super.LIZIZ(str);
    }

    public final String LJ(byte[] bArr) {
        String str;
        if (LJIIIIZZ != null && Arrays.equals(bArr, (byte[]) LJIIIIZZ.first)) {
            return (String) LJIIIIZZ.second;
        }
        if (LJIIIZ != null && Arrays.equals(bArr, (byte[]) LJIIIZ.second)) {
            return (String) LJIIIZ.first;
        }
        try {
            String str2 = this.LJ;
            byte[] bArrDecode = Base64.decode(bArr, 0);
            SecureRandom secureRandom = new SecureRandom();
            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(str2.getBytes()));
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(2, secretKeyGenerateSecret, secureRandom);
            str = new String(cipher.doFinal(bArrDecode), "UTF-8");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dev4.co.ca.in.ExternalDirectoryCacheHelper", "dec1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            str = null;
        }
        if (str != null) {
            LJIIIIZZ = new Pair<>(bArr, str);
        }
        return str;
    }

    public final byte[] LJFF(String str) {
        byte[] bArrEncode;
        if (LJIIIZ != null && StringUtils.equal(str, (String) LJIIIZ.first)) {
            return (byte[]) LJIIIZ.second;
        }
        if (LJIIIIZZ != null && StringUtils.equal(str, (String) LJIIIIZZ.second)) {
            return (byte[]) LJIIIIZZ.first;
        }
        try {
            String str2 = this.LJ;
            SecureRandom secureRandom = new SecureRandom();
            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(str2.getBytes()));
            Cipher cipher = Cipher.getInstance("DES");
            cipher.init(1, secretKeyGenerateSecret, secureRandom);
            bArrEncode = Base64.encode(cipher.doFinal(str.getBytes("UTF-8")), 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dev4.co.ca.in.ExternalDirectoryCacheHelper", "enc1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            bArrEncode = null;
        }
        if (bArrEncode != null) {
            LJIIIZ = new Pair<>(str, bArrEncode);
        }
        return bArrEncode;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0166 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0178 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[Catch: all -> 0x01bb, DONT_GENERATE, FINALLY_INSNS, SYNTHETIC, TRY_LEAVE, TryCatch #13 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000b, B:10:0x0018, B:16:0x0032, B:18:0x0036, B:37:0x00ab, B:39:0x00af, B:41:0x00b8, B:44:0x00c8, B:46:0x00cd, B:43:0x00bd, B:50:0x00e5, B:52:0x00e9, B:54:0x00f2, B:57:0x0102, B:59:0x0107, B:56:0x00f7, B:62:0x0114, B:64:0x0118, B:66:0x0121, B:69:0x0131, B:92:0x0185, B:68:0x0126, B:81:0x0159, B:83:0x015d, B:85:0x0166, B:89:0x0178, B:87:0x016b, B:96:0x018b, B:98:0x018f, B:100:0x0198, B:104:0x01aa, B:107:0x01ba, B:106:0x01af, B:102:0x019d, B:78:0x0147, B:80:0x0156), top: B:137:0x0001, inners: #1, #2, #4, #5, #6, #8, #10, #11, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015d A[Catch: all -> 0x01bb, TryCatch #13 {, blocks: (B:3:0x0001, B:5:0x0007, B:7:0x000b, B:10:0x0018, B:16:0x0032, B:18:0x0036, B:37:0x00ab, B:39:0x00af, B:41:0x00b8, B:44:0x00c8, B:46:0x00cd, B:43:0x00bd, B:50:0x00e5, B:52:0x00e9, B:54:0x00f2, B:57:0x0102, B:59:0x0107, B:56:0x00f7, B:62:0x0114, B:64:0x0118, B:66:0x0121, B:69:0x0131, B:92:0x0185, B:68:0x0126, B:81:0x0159, B:83:0x015d, B:85:0x0166, B:89:0x0178, B:87:0x016b, B:96:0x018b, B:98:0x018f, B:100:0x0198, B:104:0x01aa, B:107:0x01ba, B:106:0x01af, B:102:0x019d, B:78:0x0147, B:80:0x0156), top: B:137:0x0001, inners: #1, #2, #4, #5, #6, #8, #10, #11, #12 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.lang.String LJII(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C443630HLa.LJII(java.lang.String):java.lang.String");
    }

    public final void LJIIIIZZ(String str, String str2, boolean z) throws IOException {
        if (this.LJI == null) {
            LJII(null);
            if (this.LJI == null) {
                this.LJI = new ConcurrentHashMap();
            }
        }
        if (StringUtils.equal(this.LJI.get(str), str2)) {
            return;
        }
        if (TextUtils.isEmpty(str2) && this.LJI.containsKey(str)) {
            this.LJI.remove(str);
        } else if (!TextUtils.isEmpty(str2)) {
            this.LJI.put(str, str2);
        }
        if (z) {
            new C0HLY(this).run();
        } else {
            if (!this.LIZJ || !this.LJII.compareAndSet(false, true)) {
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ExternalDirectoryCacheHelper_storeValue");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0HLZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ThreadPlus.submitRunnable(new C0HLY(this.a));
                }
            }, 1000L);
        }
    }

    public C443630HLa(String str, String str2, String str3, boolean z) {
        this.LJFF = str;
        this.LIZJ = z;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
