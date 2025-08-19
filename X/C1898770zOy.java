package X;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.RandomAccessFile;
import java.net.URI;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898770zOy {
    public static final /* synthetic */ int LIZ = 0;

    public static FileOutputStream LJFF(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        FileOutputStream fileOutputStream = new FileOutputStream(path);
        C2268221DjV.LIZ().LIZ().getFileProvider().LIZIZ(path);
        return fileOutputStream;
    }

    public static FileWriter LJII(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        FileWriter fileWriter = new FileWriter(path, false);
        C2268221DjV.LIZ().LIZ().getFileProvider().LIZIZ(path);
        return fileWriter;
    }

    @JvmStatic
    public static final File LIZIZ(URI uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        File file = new File(uri);
        InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        fileProvider.LIZIZ(absolutePath);
        return file;
    }

    public static FileOutputStream LJ(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        fileProvider.LIZIZ(path);
        return fileOutputStream;
    }

    public static File LJIIJ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        if (!file.exists()) {
            file.mkdirs();
        }
        C2268221DjV.LIZ().LIZ().getFileProvider().LIZIZ(path);
        return file;
    }

    @JvmStatic
    public static final File LIZ(String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        C2268221DjV.LIZ().LIZ().getFileProvider().LIZIZ(path);
        return file;
    }

    public static File LIZJ(File parent, String child) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        File file = new File(parent, child);
        InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        fileProvider.LIZIZ(path);
        return file;
    }

    @JvmStatic
    public static final RandomAccessFile LJIIIIZZ(File file, String mode) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(mode, "mode");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, mode);
        InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        fileProvider.LIZIZ(path);
        return randomAccessFile;
    }

    @JvmStatic
    public static final RandomAccessFile LJIIIZ(String path, String mode, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(mode, "mode");
        RandomAccessFile randomAccessFile = new RandomAccessFile(path, mode);
        C2268221DjV.LIZ().LIZ().getFileProvider().LIZIZ(path);
        return randomAccessFile;
    }

    public static FileWriter LJI(File file, boolean z, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(file, "file");
        FileWriter fileWriter = new FileWriter(file, z);
        InterfaceC1900670zS2 fileProvider = C2268221DjV.LIZ().LIZ().getFileProvider();
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        fileProvider.LIZIZ(path);
        return fileWriter;
    }
}
