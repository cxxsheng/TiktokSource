package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.kit.fs.SecureFile;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.TextStreamsKt;

/* renamed from: X.0iIB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241080iIB {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        if (str != null && str.length() != 0) {
            try {
                SecureFile.Companion.getClass();
                SecureFile secureFileLIZIZ = C1241040iI7.LIZIZ(str);
                if (secureFileLIZIZ != null && secureFileLIZIZ.exists() && secureFileLIZIZ.isFile()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(secureFileLIZIZ);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.ut.FileUtils", "delfi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static String LIZIZ(File file) throws Throwable {
        FileReader fileReader;
        Object objCreateFailure;
        Object objCreateFailure2;
        BufferedReader bufferedReader;
        Object objCreateFailure3;
        Object objCreateFailure4;
        BufferedReader bufferedReader2 = null;
        String text = null;
        bufferedReader2 = null;
        try {
            if (!file.exists()) {
                return null;
            }
            try {
                fileReader = new FileReader(file);
            } catch (IOException e) {
                e = e;
                bufferedReader = null;
                fileReader = null;
            } catch (Throwable th) {
                th = th;
                fileReader = null;
            }
            try {
                bufferedReader = new BufferedReader(fileReader);
                try {
                    text = TextStreamsKt.readText(bufferedReader);
                    try {
                        bufferedReader.close();
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.squirtle.sec.ut.FileUtils", "readFileSafety", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                    try {
                        fileReader.close();
                        Result.m1866constructorimpl(Unit.INSTANCE);
                        return text;
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.squirtle.sec.ut.FileUtils", "readFileSafety", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th3));
                        return text;
                    }
                } catch (IOException e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.squirtle.sec.ut.FileUtils", "readFileSafety", "java/io/IOException", ProfileManager.VERSION);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            objCreateFailure3 = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure3);
                        } catch (Throwable th4) {
                            CatcherTrace.reportThrowable(th4, "c.b.squirtle.sec.ut.FileUtils", "readFileSafety", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure3 = ResultKt.createFailure(th4);
                            Result.m1866constructorimpl(objCreateFailure3);
                        }
                        Result.m1865boximpl(objCreateFailure3);
                    }
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                            objCreateFailure4 = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure4);
                        } catch (Throwable th5) {
                            CatcherTrace.reportThrowable(th5, "c.b.squirtle.sec.ut.FileUtils", "readFileSafety", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure4 = ResultKt.createFailure(th5);
                            Result.m1866constructorimpl(objCreateFailure4);
                        }
                        Result.m1865boximpl(objCreateFailure4);
                        return null;
                    }
                    return text;
                }
            } catch (IOException e3) {
                e = e3;
                bufferedReader = null;
            } catch (Throwable th6) {
                th = th6;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th7) {
                        CatcherTrace.reportThrowable(th7, "c.b.squirtle.sec.ut.FileUtils", "readFileSafety", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th7);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
                if (fileReader != null) {
                    try {
                        fileReader.close();
                        objCreateFailure2 = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th8) {
                        CatcherTrace.reportThrowable(th8, "c.b.squirtle.sec.ut.FileUtils", "readFileSafety", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th8);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    Result.m1865boximpl(objCreateFailure2);
                }
                throw th;
            }
        } catch (Throwable th9) {
            th = th9;
            bufferedReader2 = bufferedReader;
        }
    }
}
