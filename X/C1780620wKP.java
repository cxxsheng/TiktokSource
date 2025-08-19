package X;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.zip.Adler32;

/* renamed from: X.0wKP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780620wKP {
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x024c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1780630wKQ LIZIZ(java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1780620wKP.LIZIZ(java.lang.String):X.0wKQ");
    }

    public static C1780630wKQ LIZ(String str, long j, long[] jArr, long j2) throws IOException {
        long j3 = j;
        File file = new File(str);
        Adler32 adler32 = new Adler32();
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            if (j3 == -1) {
                byte[] bArr = new byte[LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP];
                long length = file.length();
                GameCPLogger.LIZJ("game_apk_md5_ApkMd5Calculator", "calculateAdler32() 当前处理部分：整个文件");
                GameCPLogger.LIZJ("game_apk_md5_ApkMd5Calculator", "calculateAdler32() 开始偏移值: 0");
                GameCPLogger.LIZJ("game_apk_md5_ApkMd5Calculator", "calculateAdler32() 结束偏移值: " + length);
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    adler32.update(bArr, 0, i);
                }
            } else {
                byte[] bArr2 = new byte[LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP];
                GameCPLogger.LIZJ("game_apk_md5_ApkMd5Calculator", "calculateAdler32() 当前处理部分：第一部分");
                GameCPLogger.LIZJ("game_apk_md5_ApkMd5Calculator", "calculateAdler32() 开始偏移值: 0");
                GameCPLogger.LIZJ("game_apk_md5_ApkMd5Calculator", "calculateAdler32() 结束偏移值: " + (j3 - 1));
                while (j3 > 0) {
                    int i2 = fileInputStream.read(bArr2, 0, (int) Math.min(j3, 65536L));
                    if (i2 != -1) {
                        adler32.update(bArr2, 0, i2);
                        j3 -= i2;
                    }
                }
                if (jArr != null) {
                    long j4 = jArr[0];
                    long j5 = (j4 + jArr[1]) - 1;
                    GameCPLogger.LIZJ("game_apk_md5_ApkMd5Calculator", "calculateAdler32() 当前处理部分：第二部分");
                    GameCPLogger.LIZJ("game_apk_md5_ApkMd5Calculator", "calculateAdler32() 开始偏移值: " + j4);
                    GameCPLogger.LIZJ("game_apk_md5_ApkMd5Calculator", "calculateAdler32() 结束偏移值: " + j5);
                    fileInputStream.getChannel().position(jArr[0]);
                    long j6 = jArr[1];
                    while (j6 > 0) {
                        int i3 = fileInputStream.read(bArr2, 0, (int) Math.min(j6, 65536L));
                        if (i3 != -1) {
                            adler32.update(bArr2, 0, i3);
                            j6 -= i3;
                        }
                    }
                }
                long length2 = file.length() - 1;
                GameCPLogger.LIZJ("game_apk_md5_ApkMd5Calculator", "calculateAdler32() 当前处理部分：第三部分");
                GameCPLogger.LIZJ("game_apk_md5_ApkMd5Calculator", "calculateAdler32() 开始偏移值: " + j2);
                GameCPLogger.LIZJ("game_apk_md5_ApkMd5Calculator", "calculateAdler32() 结束偏移值: " + length2);
                fileInputStream.getChannel().position(j2);
                while (true) {
                    int i4 = fileInputStream.read(bArr2);
                    if (i4 == -1) {
                        break;
                    }
                    adler32.update(bArr2, 0, i4);
                }
            }
            fileInputStream.close();
            C1780630wKQ c1780630wKQ = new C1780630wKQ();
            c1780630wKQ.LIZ = adler32.getValue();
            c1780630wKQ.LIZIZ = file.length();
            return c1780630wKQ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.patch.ApkMd5Calculator", "calculateAdler32", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                fileInputStream.close();
                throw th;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.patch.ApkMd5Calculator", "calculateAdler32", "java/lang/Throwable", ProfileManager.VERSION);
                th.addSuppressed(th2);
                throw th;
            }
        }
    }
}
