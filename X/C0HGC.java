package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.0HGC, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HGC {
    public final C0HGE LIZ(File file) throws NoSuchAlgorithmException, IOException {
        String strLIZIZ = "";
        if (file != null && file.exists()) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                if (messageDigest != null) {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = fileInputStream.read(bArr, 0, 8192);
                        if (i <= 0) {
                            break;
                        }
                        messageDigest.update(bArr, 0, i);
                    }
                    fileInputStream.close();
                    strLIZIZ = C0HGB.LIZIZ(messageDigest.digest());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.diff.co.ut.dig", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return new C0HGE(strLIZIZ.length(), 1, file.length(), strLIZIZ);
    }
}
