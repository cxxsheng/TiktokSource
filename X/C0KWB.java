package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KWB, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KWB {
    public static final C0KWB LIZ = new C0KWB();

    public static void LIZ(String str) {
        if (str.length() > 0) {
            File file = new File(str);
            if (!file.exists()) {
                try {
                    File parentFile = file.getParentFile();
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    Result.m1866constructorimpl(Boolean.valueOf(file.createNewFile()));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.med.ut.app2", "cfi", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }

    public static boolean LJFF(Context context, Uri uri) throws IOException {
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return false;
            }
            inputStreamOpenInputStream.close();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.med.ut.app2", "hasReadPermissionOrExistsForContentUri", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static ArrayList LIZJ(Context context, List filePaths) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filePaths, "filePaths");
        ArrayList arrayList = new ArrayList();
        Iterator it = filePaths.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            LIZ.getClass();
            String strLIZIZ = LIZIZ(context, str);
            if (strLIZIZ != null) {
                arrayList.add(strLIZIZ);
            }
        }
        return arrayList;
    }

    public static boolean LIZLLL(Context context, List filePaths) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filePaths, "filePaths");
        Iterator it = filePaths.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            LIZ.getClass();
            if (!LJ(context, str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean LJ(Context context, String filePath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Uri uri = Uri.parse(filePath);
        String scheme = uri.getScheme();
        if (scheme != null && scheme.length() != 0 && !Intrinsics.areEqual(scheme, "file")) {
            if (!Intrinsics.areEqual(scheme, MiPushMessage.KEY_CONTENT)) {
                return false;
            }
            return LJFF(context, uri);
        }
        String path = uri.getPath();
        if (path == null || path.length() == 0) {
            return false;
        }
        File file = new File(path);
        if (file.exists() && file.canRead()) {
            return true;
        }
        return false;
    }

    public static boolean LJI(Context context, String filePath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Uri uri = Uri.parse(filePath);
        String scheme = uri.getScheme();
        if (scheme != null && scheme.length() != 0 && !Intrinsics.areEqual(scheme, "file")) {
            if (!Intrinsics.areEqual(scheme, MiPushMessage.KEY_CONTENT)) {
                return false;
            }
            return LJFF(context, uri);
        }
        String path = uri.getPath();
        if (path == null || path.length() == 0) {
            return false;
        }
        return new File(path).exists();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d2 A[Catch: IOException -> 0x00e5, TRY_ENTER, TryCatch #3 {IOException -> 0x00e5, blocks: (B:60:0x00d2, B:62:0x00d7, B:64:0x00dc, B:66:0x00e1, B:38:0x00a6, B:39:0x00a9, B:41:0x00ae, B:43:0x00b3), top: B:92:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d7 A[Catch: IOException -> 0x00e5, TryCatch #3 {IOException -> 0x00e5, blocks: (B:60:0x00d2, B:62:0x00d7, B:64:0x00dc, B:66:0x00e1, B:38:0x00a6, B:39:0x00a9, B:41:0x00ae, B:43:0x00b3), top: B:92:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00dc A[Catch: IOException -> 0x00e5, TryCatch #3 {IOException -> 0x00e5, blocks: (B:60:0x00d2, B:62:0x00d7, B:64:0x00dc, B:66:0x00e1, B:38:0x00a6, B:39:0x00a9, B:41:0x00ae, B:43:0x00b3), top: B:92:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e1 A[Catch: IOException -> 0x00e5, TRY_LEAVE, TryCatch #3 {IOException -> 0x00e5, blocks: (B:60:0x00d2, B:62:0x00d7, B:64:0x00dc, B:66:0x00e1, B:38:0x00a6, B:39:0x00a9, B:41:0x00ae, B:43:0x00b3), top: B:92:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f8 A[Catch: IOException -> 0x0106, TryCatch #4 {IOException -> 0x0106, blocks: (B:78:0x00f3, B:80:0x00f8, B:82:0x00fd, B:84:0x0102), top: B:93:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fd A[Catch: IOException -> 0x0106, TryCatch #4 {IOException -> 0x0106, blocks: (B:78:0x00f3, B:80:0x00f8, B:82:0x00fd, B:84:0x0102), top: B:93:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0102 A[Catch: IOException -> 0x0106, TRY_LEAVE, TryCatch #4 {IOException -> 0x0106, blocks: (B:78:0x00f3, B:80:0x00f8, B:82:0x00fd, B:84:0x0102), top: B:93:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.nio.channels.spi.AbstractInterruptibleChannel] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.nio.channels.FileChannel, java.nio.channels.spi.AbstractInterruptibleChannel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(android.content.Context r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0KWB.LIZIZ(android.content.Context, java.lang.String):java.lang.String");
    }
}
