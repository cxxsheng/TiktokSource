package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.io.FileInputStream;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hsx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459280Hsx {
    public static byte[] LIZ(String filePath) throws Throwable {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            FileInputStream fileInputStream = new FileInputStream(filePath);
            Throwable th = null;
            try {
                DigestInputStream digestInputStream = new DigestInputStream(fileInputStream, messageDigest);
                try {
                    while (digestInputStream.read(new byte[LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP]) != -1) {
                    }
                    byte[] bArrDigest = messageDigest.digest();
                    CloseableKt.closeFinally(digestInputStream, null);
                    CloseableKt.closeFinally(fileInputStream, null);
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "{\n                val md…          }\n            }");
                    return bArrDigest;
                } finally {
                    th = th;
                }
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.s.a.tecommonenvinitializer.ut.FileComparator$Companion", "calculateHash", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(fileInputStream, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.tecommonenvinitializer.ut.FileComparator$Companion", "calculateHash", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(Intrinsics.stringPlus("Failed to calculate hash for file: ", filePath), e);
        }
    }

    public static boolean LIZIZ(String file1, String file2) {
        Intrinsics.checkNotNullParameter(file1, "file1");
        Intrinsics.checkNotNullParameter(file2, "file2");
        return Arrays.equals(LIZ(file1), LIZ(file2));
    }
}
