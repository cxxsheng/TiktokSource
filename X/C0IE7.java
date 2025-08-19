package X;

import android.text.TextUtils;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.core.encrypt.TTEncryptUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.List;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: X.0IE7, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IE7 {
    public static final List<String> LIZIZ = Collections.singletonList("EncryptUtils");
    public static final String[] LIZJ = {"aid", "version_code", "ab_version", "iid", "device_platform", "device_id", "app_log_priority"};
    public static final String[] LIZLLL = {"tt_data", "device_platform"};
    public final C21664919jo LIZ;

    public static String[] LIZLLL() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            SecureRandom secureRandom = new SecureRandom();
            keyGenerator.init(128, secureRandom);
            byte[] bArr = new byte[8];
            secureRandom.nextBytes(bArr);
            String[] strArr = {LIZ(keyGenerator.generateKey().getEncoded()), LIZ(bArr)};
            if (LJFF(strArr)) {
                return strArr;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.uti.EncryptUtils", "genRandomKeyAndIv", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public C0IE7(C21664919jo c21664919jo) {
        this.LIZ = c21664919jo;
    }

    public static String LIZ(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr != null) {
            for (byte b : bArr) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
        }
        return sb.toString();
    }

    public static boolean LJFF(String[] strArr) {
        if (strArr == null || strArr.length != 2 || TextUtils.isEmpty(strArr[0]) || strArr[0].length() != 32 || TextUtils.isEmpty(strArr[1]) || strArr[1].length() != 16) {
            return false;
        }
        return true;
    }

    public final byte[] LIZJ(byte[] bArr) {
        if (bArr == null) {
            return new byte[0];
        }
        if (this.LIZ.LJIJJ) {
            if (this.LIZ.getInitConfig() != null) {
                this.LIZ.getInitConfig().getClass();
            }
            bArr = TTEncryptUtils.encrypt(bArr, bArr.length);
            if (bArr == null) {
                this.LIZ.LJJJJL.LJ(StatsCountKeys.ENCRYPT_ERROR_COUNT, 1);
            }
        }
        return bArr;
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0043: MOVE (r2 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:17104963), block:B:25:0x0043 */
    public static byte[] LJ(byte[] bArr) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        GZIPInputStream gZIPInputStream;
        GZIPInputStream gZIPInputStream2;
        GZIPInputStream gZIPInputStream3 = null;
        if (bArr.length <= 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                byteArrayInputStream = new ByteArrayInputStream(bArr);
            } catch (Throwable th) {
                th = th;
                gZIPInputStream3 = gZIPInputStream2;
            }
            try {
                gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                try {
                    byte[] bArr2 = new byte[1024];
                    while (true) {
                        int i = gZIPInputStream.read(bArr2);
                        if (i >= 0) {
                            byteArrayOutputStream.write(bArr2, 0, i);
                        } else {
                            try {
                                break;
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.b.app1.uti.EncryptUtils", "gzipUncompress", "java/io/IOException", ProfileManager.VERSION);
                            }
                        }
                    }
                    gZIPInputStream.close();
                } catch (IOException e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.app1.uti.EncryptUtils", "gzipUncompress", "java/io/IOException", ProfileManager.VERSION);
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.app1.uti.EncryptUtils", "gzipUncompress", "java/io/IOException", ProfileManager.VERSION);
                        }
                    }
                    if (byteArrayInputStream != null) {
                        byteArrayInputStream.close();
                    }
                    return byteArrayOutputStream.toByteArray();
                }
            } catch (IOException e4) {
                e = e4;
                gZIPInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (gZIPInputStream3 != null) {
                    try {
                        gZIPInputStream3.close();
                    } catch (IOException e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.app1.uti.EncryptUtils", "gzipUncompress", "java/io/IOException", ProfileManager.VERSION);
                    }
                }
                if (byteArrayInputStream != null) {
                    try {
                        byteArrayInputStream.close();
                        throw th;
                    } catch (IOException e6) {
                        CatcherTrace.reportThrowable(e6, "c.b.app1.uti.EncryptUtils", "gzipUncompress", "java/io/IOException", ProfileManager.VERSION);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (IOException e7) {
            e = e7;
            byteArrayInputStream = null;
            gZIPInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayInputStream = null;
        }
        try {
            byteArrayInputStream.close();
        } catch (IOException e8) {
            CatcherTrace.reportThrowable(e8, "c.b.app1.uti.EncryptUtils", "gzipUncompress", "java/io/IOException", ProfileManager.VERSION);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public final byte[] LJI(String str) throws IOException {
        byte[] byteArray;
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
            byteArray = str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.app1.uti.EncryptUtils", "transformStrToByte", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            this.LIZ.LJJLIL.LJIILLIIL(LIZIZ, "get bytes failed", e, new Object[0]);
            byteArray = null;
        }
        if (this.LIZ.LJIJJ) {
            if (byteArray == null) {
                byteArray = new byte[0];
            } else {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
                try {
                    try {
                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    } catch (IOException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.app1.uti.EncryptUtils", "gzip", "java/io/IOException", ProfileManager.VERSION);
                    }
                    try {
                        gZIPOutputStream.write(byteArray);
                        gZIPOutputStream.close();
                    } catch (Throwable th) {
                        th = th;
                        gZIPOutputStream2 = gZIPOutputStream;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.app1.uti.EncryptUtils", "gzip", "java/lang/Throwable", ProfileManager.VERSION);
                            C21668519kO.LJIJJ().LJIILLIIL(LIZIZ, "gzip write failed", th, new Object[0]);
                            if (gZIPOutputStream2 != null) {
                                gZIPOutputStream2.close();
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                            return LIZJ(byteArray);
                        } catch (Throwable th2) {
                            if (gZIPOutputStream2 != null) {
                                try {
                                    gZIPOutputStream2.close();
                                    throw th2;
                                } catch (IOException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.app1.uti.EncryptUtils", "gzip", "java/io/IOException", ProfileManager.VERSION);
                                    throw th2;
                                }
                            }
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                byteArray = byteArrayOutputStream.toByteArray();
            }
        }
        return LIZJ(byteArray);
    }

    public static byte[] LIZIZ(String str, String str2, byte[] bArr) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7PADDING");
            int length = str.length();
            byte[] bArr2 = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr2[i] = (byte) str.charAt(i);
            }
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            int length2 = str2.length();
            byte[] bArr3 = new byte[length2];
            for (int i2 = 0; i2 < length2; i2++) {
                bArr3[i2] = (byte) str2.charAt(i2);
            }
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
            return cipher.doFinal(bArr);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.uti.EncryptUtils", "decryptAesCbc", "java/lang/Throwable", ProfileManager.VERSION);
            C21668519kO.LJIJJ().LJIILLIIL(LIZIZ, "Cannot decrypt aes cbc", th, new Object[0]);
            return null;
        }
    }
}
