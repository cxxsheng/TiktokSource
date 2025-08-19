package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XeA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857790XeA {
    public static final File LIZ(InterfaceC857810XeC interfaceC857810XeC, String str) {
        new StringBuilder();
        String strC = O.C(interfaceC857810XeC.getPath(), str);
        Intrinsics.checkExpressionValueIsNotNull(strC, "StringBuilder().apply {\n…append(name)\n}.toString()");
        File file = new File(strC);
        try {
            file.createNewFile();
            return file;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.filecache.ext1.FileExtensionKt", "ensureFileExist", "java/lang/Throwable", ProfileManager.VERSION);
            return file;
        }
    }
}
