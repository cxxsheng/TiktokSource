package X;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.repository.api.IMediaItem;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568020M9l {
    public static final boolean LIZLLL() {
        C568030M9m c568030M9m = C0M9X.LIZJ;
        if (c568030M9m == null) {
            c568030M9m = new C568030M9m(0);
        }
        if (!c568030M9m.LIZIZ.invoke().booleanValue() || Build.VERSION.SDK_INT < 29) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(InterfaceC568000M9j materialItem) {
        Intrinsics.checkNotNullParameter(materialItem, "materialItem");
        if (materialItem instanceof IMediaItem) {
            return LIZIZ(materialItem.getUri(), materialItem.getPath());
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(com.bytedance.creativex.mediaimport.repository.api.IMediaItem r5) {
        /*
            if (r5 == 0) goto L66
            java.lang.String r1 = r5.getPath()
            r2 = 1
            if (r1 == 0) goto L13
            int r0 = r1.length()
            if (r0 == 0) goto L13
            r0 = 0
        L10:
            if (r0 != 0) goto L34
            goto L15
        L13:
            r0 = 1
            goto L10
        L15:
            android.net.Uri r0 = android.net.Uri.parse(r1)     // Catch: java.lang.Exception -> L28
            java.lang.String r1 = "content"
            if (r0 == 0) goto L26
            java.lang.String r0 = r0.getScheme()     // Catch: java.lang.Exception -> L28
        L21:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L28
            goto L36
        L26:
            r0 = 0
            goto L21
        L28:
            r4 = move-exception
            java.lang.String r3 = "c.b.cre.med4.uti.MediaImportUtilsKt"
            java.lang.String r2 = "ismeduripat"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L34:
            r2 = 0
            goto L38
        L36:
            if (r0 == 0) goto L34
        L38:
            if (r2 == 0) goto L61
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory()
            java.lang.String r0 = r0.getPath()
            r1.append(r0)
            java.lang.String r0 = java.io.File.separator
            r1.append(r0)
            java.lang.String r0 = r5.getRelativePath()
            r1.append(r0)
            java.lang.String r0 = r5.getName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L61:
            java.lang.String r0 = r5.getPath()
            return r0
        L66:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C568020M9l.LIZ(com.bytedance.creativex.mediaimport.repository.api.IMediaItem):java.lang.String");
    }

    public static final boolean LIZIZ(Uri uri, String str) throws IOException {
        if (LIZLLL()) {
            Context contextLIZ = C0M9X.LIZ();
            if (uri != null) {
                try {
                    AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contextLIZ.getContentResolver().openAssetFileDescriptor(uri, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                        try {
                            assetFileDescriptorOpenAssetFileDescriptor.close();
                            return true;
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.cre.med4.uti.MediaImportUtilsKt", "isUriExists", "java/io/IOException", ProfileManager.VERSION);
                            return true;
                        }
                    }
                    return false;
                } catch (FileNotFoundException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.cre.med4.uti.MediaImportUtilsKt", "isUriExists", "java/io/FileNotFoundException", ProfileManager.VERSION);
                    return false;
                }
            }
            return false;
        }
        if (str != null && str.length() != 0 && new File(str).exists()) {
            return true;
        }
        return false;
    }
}
