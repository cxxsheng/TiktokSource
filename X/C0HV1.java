package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.Character;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.0HV1, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HV1 {
    public static final boolean LIZ(char c) {
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(c);
        if (unicodeBlockOf != Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS && unicodeBlockOf != Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS && unicodeBlockOf != Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A && unicodeBlockOf != Character.UnicodeBlock.GENERAL_PUNCTUATION && unicodeBlockOf != Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION && unicodeBlockOf != Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS) {
            return false;
        }
        return true;
    }

    public static String LIZIZ(String str) throws NoSuchAlgorithmException {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    messageDigest.update(str.getBytes("UTF-8"));
                    byte[] bArrDigest = messageDigest.digest();
                    char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
                    char[] cArr2 = new char[bArrDigest.length * 2];
                    int i = 0;
                    for (int i2 : bArrDigest) {
                        if (i2 < 0) {
                            i2 += 256;
                        }
                        int i3 = i + 1;
                        cArr2[i] = cArr[i2 >>> 4];
                        i = i3 + 1;
                        cArr2[i3] = cArr[i2 & 15];
                    }
                    return new String(cArr2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.uti.cha30", "mdhex", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.stacktrace(6, "CharacterUtils", e.getStackTrace());
            }
        }
        return null;
    }
}
