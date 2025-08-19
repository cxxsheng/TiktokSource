package com.amap.api.mapcore2d;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes41.dex */
public class cx {
    public static byte[] b(byte[] bArr) {
        return a(bArr, "MD5");
    }

    public static String a(byte[] bArr) {
        return db.e(b(bArr));
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        return db.e(d(str));
    }

    public static String c(String str) {
        return db.f(e(str));
    }

    public static byte[] e(String str) {
        try {
            return f(str);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return new byte[0];
        }
    }

    public static byte[] d(String str) {
        try {
            return f(str);
        } catch (Throwable th) {
            dl.a(th, "MD5", "gmb");
            return new byte[0];
        }
    }

    public static byte[] f(String str) throws NoSuchAlgorithmException {
        if (str == null) {
            return null;
        }
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        messageDigest.update(db.a(str));
        return messageDigest.digest();
    }

    public static String a(String str) throws IOException {
        FileInputStream fileInputStream;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            File file = new File(str);
            if (!file.isFile() || !file.exists()) {
                return null;
            }
            byte[] bArr = new byte[2048];
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            fileInputStream = new FileInputStream(file);
            while (true) {
                try {
                    int i = fileInputStream.read(bArr);
                    if (i != -1) {
                        messageDigest.update(bArr, 0, i);
                    } else {
                        String strE = db.e(messageDigest.digest());
                        try {
                            fileInputStream.close();
                            return strE;
                        } catch (IOException e) {
                            dl.a(e, "MD5", "gfm");
                            return strE;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        dl.a(th, "MD5", "gfm");
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                                return null;
                            } catch (IOException e2) {
                                dl.a(e2, "MD5", "gfm");
                                return null;
                            }
                        }
                        return null;
                    } catch (Throwable th2) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                                throw th2;
                            } catch (IOException e3) {
                                dl.a(e3, "MD5", "gfm");
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    public static byte[] a(byte[] bArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Throwable th) {
            dl.a(th, "MD5", "gmb");
            return null;
        }
    }
}
