package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13JS, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JS {
    public static String LIZ;
    public static String LIZIZ = "/client_ai/lang/";

    public static boolean LIZ() {
        if (LIZ != null && new File(LIZ).exists()) {
            return true;
        }
        return false;
    }

    public static void LIZJ(String scene, String baseDir) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(baseDir, "baseDir");
        LIZ = baseDir;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ);
        sb.append(LIZIZ);
        sb.append(scene);
        File file = new File(StringBuilderCache.release(sb));
        try {
            if (!file.exists()) {
                file.mkdirs();
            }
        } catch (SecurityException unused) {
        }
    }

    public static boolean LIZLLL(String scene, String name) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(name, "name");
        if (!LIZ()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ);
        sb.append(LIZIZ);
        sb.append(scene);
        sb.append(File.separator);
        sb.append(name);
        return new File(StringBuilderCache.release(sb)).exists();
    }

    public static File LIZIZ(String scene, String name) {
        File parentFile;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(name, "name");
        if (!LIZ()) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ);
        String str = File.separator;
        sb.append(str);
        sb.append(LIZIZ);
        sb.append(str);
        sb.append(scene);
        sb.append(str);
        sb.append(name);
        File file = new File(StringBuilderCache.release(sb));
        File parentFile2 = file.getParentFile();
        if ((parentFile2 != null && parentFile2.exists()) || (parentFile = file.getParentFile()) == null) {
            return file;
        }
        parentFile.mkdirs();
        return file;
    }
}
