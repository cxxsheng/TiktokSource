package X;

import android.os.SystemClock;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.security.Sword.Sword;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Hja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453470Hja {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJ() {
        String string = C378670EmE.LIZ().getString("reverse_table_sec_key", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i = 0;
        if (string.length() > 0) {
            return string;
        }
        SecureRandom secureRandom = new SecureRandom();
        StringBuffer stringBuffer = new StringBuffer();
        do {
            stringBuffer.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(secureRandom.nextInt(62)));
            i++;
        } while (i < 16);
        String string2 = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        C378670EmE.LIZ().storeString("reverse_table_sec_key", string2);
        return string2;
    }

    public static String LIZ(String str) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CFB/NoPadding");
            String strLJ = LJ();
            Charset charset = Charsets.UTF_8;
            byte[] bytes = strLJ.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            cipher.init(2, new SecretKeySpec(bytes, "AES"), new IvParameterSpec(new byte[16]));
            byte[] bArrDoFinal = cipher.doFinal(Base64.decode(str, 2));
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            return new String(bArrDoFinal, charset);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.ut.uce", "dec1baes", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("decryptByAES error: ");
            sb.append(th.getMessage());
            sb.append(", input string: ");
            sb.append(str);
            C379350EnK.LIZ(StringBuilderCache.release(sb));
            return "";
        }
    }

    public static String LIZIZ(String str) {
        boolean z;
        String strDecodeToString;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        try {
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            byte[] bArrClientUnpackedBase64 = Sword.clientUnpackedBase64(str);
            if (bArrClientUnpackedBase64 == null || (strDecodeToString = StringsKt__StringsJVMKt.decodeToString(bArrClientUnpackedBase64)) == null) {
                strDecodeToString = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("decrypt cost: ");
            sb.append(TimeUnit.NANOSECONDS.toMillis(SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos));
            sb.append("ms");
            C379350EnK.LIZ(StringBuilderCache.release(sb));
            return strDecodeToString;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.ut.uce", "dec1bswo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return "";
        }
    }

    public static String LIZJ(String str) {
        byte[] bytes;
        try {
            Cipher cipher = Cipher.getInstance("AES/CFB/NoPadding");
            String strLJ = LJ();
            Charset charset = Charsets.UTF_8;
            byte[] bytes2 = strLJ.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            cipher.init(1, new SecretKeySpec(bytes2, "AES"), new IvParameterSpec(new byte[16]));
            if (str == null) {
                bytes = null;
            } else {
                bytes = str.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            }
            String strEncodeToString = Base64.encodeToString(cipher.doFinal(bytes), 2);
            Intrinsics.checkNotNull(strEncodeToString);
            return strEncodeToString;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.ut.uce", "enc1baes", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("encryptByAES error: ");
            sb.append(th.getMessage());
            C379350EnK.LIZ(StringBuilderCache.release(sb));
            return "";
        }
    }

    public static String LIZLLL(byte[] bArr) {
        boolean z;
        if (bArr != null) {
            if (bArr.length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                try {
                    long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    String strClientPackedBase64 = Sword.clientPackedBase64(bArr, bArr.length);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("encrypt cost: ");
                    sb.append(TimeUnit.NANOSECONDS.toMillis(SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos));
                    sb.append("ms");
                    C379350EnK.LIZ(StringBuilderCache.release(sb));
                    Intrinsics.checkNotNull(strClientPackedBase64);
                    return strClientPackedBase64;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.ut.uce", "enc1bswo", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    return "";
                }
            }
            return "";
        }
        return "";
    }
}
