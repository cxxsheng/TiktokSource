package X;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.hotfix.runtime.exception.SoLoadException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* renamed from: X.1Dsi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273931Dsi {
    public static void LIZ(File file) {
        SoLoadException soLoadException;
        if (!C444720HPf.LJ(file)) {
            C2331081G6l.LIZIZ("SoLibraryHooker", String.format("library dir %s not exist, hook failed.", file.getAbsolutePath()));
            return;
        }
        ClassLoader classLoader = C2273931Dsi.class.getClassLoader();
        int i = Build.VERSION.SDK_INT;
        if (i != 25 ? i > 25 : Build.VERSION.PREVIEW_SDK_INT != 0) {
            try {
                C2273921Dsh.LIZ(classLoader, file);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.hot3.ru.hoo.SoLibraryHooker", "ho", "java/lang/Throwable", ProfileManager.VERSION);
                C2331081G6l.LIZIZ("SoLibraryHooker", String.format("installNativeLibraryPath, v25 fail, sdk: %s, error: %s, try to fallback to V23", String.valueOf(Build.VERSION.SDK_INT), th.getMessage()));
                try {
                    C2273911Dsg.LIZ(classLoader, file);
                    return;
                } finally {
                }
            }
        }
        try {
            C2273911Dsg.LIZ(classLoader, file);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.hot3.ru.hoo.SoLibraryHooker", "ho", "java/lang/Throwable", ProfileManager.VERSION);
            C2331081G6l.LIZIZ("SoLibraryHooker", String.format("installNativeLibraryPath, v23 fail, sdk: %s, error: %s, try to fallback to V14", String.valueOf(Build.VERSION.SDK_INT), th2.getMessage()));
            try {
                Object obj = C02PK.LIZ(classLoader, "pathList").get(classLoader);
                Field fieldLIZ = C02PK.LIZ(obj, "nativeLibraryDirectories");
                File[] fileArr = (File[]) fieldLIZ.get(obj);
                ArrayList arrayList = new ArrayList(fileArr.length + 1);
                arrayList.add(file);
                for (File file2 : fileArr) {
                    if (!file.equals(file2)) {
                        arrayList.add(file2);
                    }
                }
                fieldLIZ.set(obj, arrayList.toArray(new File[0]));
            } finally {
            }
        }
    }
}
