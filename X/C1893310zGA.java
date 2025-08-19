package X;

import android.os.Build;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zGA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893310zGA {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZLLL(String str) {
        File fileLIZLLL = C2268221DjV.LIZ().LJLL().LJ(str).LIZLLL(DraftResourceType.TAROT_DISK_CACHE);
        if (!fileLIZLLL.exists()) {
            fileLIZLLL.mkdirs();
        }
        String absolutePath = fileLIZLLL.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public static HashMap LIZJ(String file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (Build.VERSION.SDK_INT >= 26) {
            HashMap map = new HashMap();
            try {
                Path path = Paths.get(file, new String[0]);
                Intrinsics.checkNotNullExpressionValue(path, "get(...)");
                BasicFileAttributes attributes = Files.readAttributes(path, (Class<BasicFileAttributes>) BasicFileAttributes.class, new LinkOption[0]);
                Intrinsics.checkNotNullExpressionValue(attributes, "readAttributes(...)");
                long millis = attributes.creationTime().toMillis();
                if (millis > 0) {
                    map.put("creationTime", String.valueOf(millis));
                    long millis2 = attributes.lastModifiedTime().toMillis();
                    if (millis2 > 0) {
                        map.put("lastModifiedTime", String.valueOf(millis2));
                        long size = attributes.size();
                        if (size > 0) {
                            map.put("size", String.valueOf(size));
                            map.put("isDirectory", String.valueOf(attributes.isDirectory()));
                            map.put("isRegularFile", String.valueOf(attributes.isRegularFile()));
                            map.put("isSymbolicLink", String.valueOf(attributes.isSymbolicLink()));
                            map.put("isOther", String.valueOf(attributes.isOther()));
                            return map;
                        }
                        throw new Throwable("size ≤ 0");
                    }
                    throw new Throwable("lastModifiedTime ≤ 0");
                }
                throw new Throwable("creationTime ≤ 0");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.fil30", "gmet1io", "java/lang/Throwable", ProfileManager.VERSION);
                DraftMonitorLog.LIZIZ("fileUniqueTag-O file exists  " + new File(file).exists());
                DraftMonitorLog.LIZIZ("fileUniqueTag-O error  " + Log.getStackTraceString(th));
                return null;
            }
        }
        return null;
    }

    public static String LIZ(String creationId, String absolutePath, String targetDirPath) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        Intrinsics.checkNotNullParameter(targetDirPath, "targetDirPath");
        String strLJIILIIL = FileAdapterUtils.LJIILIIL(absolutePath, true);
        if (strLJIILIIL.length() == 0) {
            C0UAS c0uas = C0UAS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMediaFileSuffix return empty for ");
            sb.append(absolutePath);
            ToolsLogUtil.w(c0uas, StringBuilderCache.release(sb));
        }
        return LIZIZ(creationId, absolutePath, targetDirPath, strLJIILIIL);
    }

    public static String LIZIZ(String creationId, String absolutePath, String targetDirPath, String targetFileExt) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        Intrinsics.checkNotNullParameter(targetDirPath, "targetDirPath");
        Intrinsics.checkNotNullParameter(targetFileExt, "targetFileExt");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZLLL(creationId));
        String str = File.separator;
        sb.append(str);
        sb.append(targetDirPath);
        sb.append(str);
        StringBuilder sb2 = StringBuilderCache.get();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(absolutePath);
        sb3.append(new File(absolutePath).lastModified());
        sb2.append(C0HJ8.LIZIZ(StringBuilderCache.release(sb3)));
        sb2.append('.');
        sb2.append(targetFileExt);
        sb.append(StringBuilderCache.release(sb2));
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(LIZLLL(creationId));
        sb4.append(str);
        sb4.append(targetDirPath);
        File file = new File(StringBuilderCache.release(sb4));
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath2 = new File(strRelease).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        return absolutePath2;
    }
}
