package com.bytedance.android.ec.adapter.api.model.network.multipart;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.MessageDigest;

/* loaded from: classes3.dex */
public class DigestUtil {
    public static final char[] LIZ = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String md5Hex(byte[] bArr) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(bArr);
            char[] cArr = LIZ;
            char[] cArr2 = new char[bArrDigest.length << 1];
            int i = 0;
            for (byte b : bArrDigest) {
                int i2 = i + 1;
                cArr2[i] = cArr[(b & 240) >>> 4];
                i = i2 + 1;
                cArr2[i2] = cArr[b & 15];
            }
            return new String(cArr2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.ada.api.mo.n.mul44.dig5", "mdhex", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
