package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.0jJL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1280240jJL {
    public static String LIZ(File file) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[8192];
                int i = 0;
                while (true) {
                    try {
                        try {
                            int i2 = fileInputStream.read(bArr);
                            if (i2 <= 0) {
                                break;
                            }
                            i += i2;
                            int i3 = i - 524288;
                            if (i3 < 0) {
                                messageDigest.update(bArr, 0, i2);
                            } else {
                                messageDigest.update(bArr, 0, i2 - i3);
                                break;
                            }
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.con1.met6", "cal2md5", "java/io/IOException", ProfileManager.VERSION);
                            C1G59.LJIIIZ(C530450KkS.LIZIZ, e);
                            try {
                                fileInputStream.close();
                                return null;
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.con1.met6", "cal2md5", "java/io/IOException", ProfileManager.VERSION);
                                return null;
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                            throw th;
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.con1.met6", "cal2md5", "java/io/IOException", ProfileManager.VERSION);
                            throw th;
                        }
                    }
                }
                String strReplace = String.format("%32s", new BigInteger(1, messageDigest.digest()).toString(16)).replace(' ', '0');
                try {
                    fileInputStream.close();
                    return strReplace;
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sho.con1.met6", "cal2md5", "java/io/IOException", ProfileManager.VERSION);
                    return strReplace;
                }
            } catch (FileNotFoundException e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sho.con1.met6", "cal2md5", "java/io/FileNotFoundException", ProfileManager.VERSION);
                return null;
            }
        } catch (NoSuchAlgorithmException e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.sho.con1.met6", "cal2md5", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            return null;
        }
    }
}
