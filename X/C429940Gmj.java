package X;

import O.O;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gmj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429940Gmj {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Context context, String str) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
        if (str == null) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        File fileLJIIZILJ = interfaceC753170TZoLJJIIJ.LJIIZILJ(str);
        new StringBuilder();
        String strC = O.C(fileLJIIZILJ.getAbsolutePath(), "native_text_empty_image");
        if (FileUtils.LIZ(strC)) {
            return strC;
        }
        try {
            String absolutePath = fileLJIIZILJ.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            C1898770zOy.LJIIJ(absolutePath);
            File fileLIZ = C1898770zOy.LIZ(strC, false);
            fileLIZ.createNewFile();
            InputStream inputStreamOpen = context.getAssets().open("native_text_empty_image.png");
            Throwable th = null;
            try {
                FileOutputStream fileOutputStreamLJ = C1898770zOy.LJ(fileLIZ);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i > 0) {
                            fileOutputStreamLJ.write(bArr, 0, i);
                        } else {
                            String absolutePath2 = fileLIZ.getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                            CloseableKt.closeFinally(fileOutputStreamLJ, null);
                            CloseableKt.closeFinally(inputStreamOpen, null);
                            return absolutePath2;
                        }
                    }
                } finally {
                    th = th;
                }
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.nativetext.NativeTextEmptyBGFilePathGetter", "copyEmptyImageAssetToCache", "java/lang/Throwable", ProfileManager.VERSION);
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    throw th2;
                } catch (Throwable th4) {
                    th = th4;
                    th = th2;
                    CloseableKt.closeFinally(inputStreamOpen, th);
                    throw th;
                }
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.nativetext.NativeTextEmptyBGFilePathGetter", "copyEmptyImageAssetToCache", "java/io/IOException", ProfileManager.VERSION);
            return "";
        }
    }
}
