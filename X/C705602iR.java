package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02iR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C705602iR {
    public final String LIZ = "hotspot_channel_storage";

    public final void LIZ() {
        Object objCreateFailure;
        try {
            File fileLIZJ = LIZJ();
            if (fileLIZJ != null) {
                objCreateFailure = Boolean.valueOf(FilesKt__UtilsKt.deleteRecursively(fileLIZJ));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.ut.AwemeCacheStorage", "erase", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }

    public final File LIZJ() {
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
        if (absolutePath == null) {
            return null;
        }
        File file = new File(absolutePath, this.LIZ);
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Throwable] */
    public static Aweme LIZIZ(C705602iR c705602iR, Function0 function0, Function1 function1) {
        Aweme awemeCreateFailure;
        File file;
        c705602iR.getClass();
        Object obj = null;
        try {
            File fileLIZJ = c705602iR.LIZJ();
            if (fileLIZJ == null) {
                file = null;
            } else {
                file = new File(fileLIZJ, "aweme.pb");
                if (!file.exists()) {
                    file.createNewFile();
                }
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                awemeCreateFailure = Aweme.ADAPTER.decode(fileInputStream);
                CloseableKt.closeFinally(fileInputStream, null);
                Result.m1866constructorimpl(awemeCreateFailure);
            } finally {
                th = th;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.ut.AwemeCacheStorage", "gaw", "java/lang/Throwable", ProfileManager.VERSION);
            awemeCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(awemeCreateFailure);
        }
        if (Result.m1873isSuccessimpl(awemeCreateFailure)) {
            function0.invoke();
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(awemeCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            function1.invoke(thM1869exceptionOrNullimpl);
        }
        if (!Result.m1872isFailureimpl(awemeCreateFailure)) {
            obj = awemeCreateFailure;
        }
        return (Aweme) obj;
    }

    public static void LIZLLL(C705602iR c705602iR, Aweme aweme, Function0 function0, Function1 function1) {
        Object objCreateFailure;
        File file;
        c705602iR.getClass();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        try {
            File fileLIZJ = c705602iR.LIZJ();
            Throwable th = null;
            if (fileLIZJ == null) {
                file = null;
            } else {
                file = new File(fileLIZJ, "aweme.pb");
                if (!file.exists()) {
                    file.createNewFile();
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                Aweme.ADAPTER.encode((OutputStream) fileOutputStream, (FileOutputStream) aweme);
                CloseableKt.closeFinally(fileOutputStream, null);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.hot.ut.AwemeCacheStorage", "saveAweme", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.hot.ut.AwemeCacheStorage", "saveAweme", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th5);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            function0.invoke();
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            function1.invoke(thM1869exceptionOrNullimpl);
        }
    }
}
