package X;

import com.bytedance.geckox.utils.CloseableUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.zoin.zstd.ZstdInputStream;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qcg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561310qcg {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(File file, InputStream inputStream) throws Throwable {
        ZstdInputStream zstdInputStream;
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                zstdInputStream = new ZstdInputStream(inputStream);
                try {
                    byte[] bArr = new byte[32768];
                    new Ref.IntRef();
                    while (true) {
                        int i = zstdInputStream.read(bArr);
                        if (i != -1) {
                            fileOutputStream2.write(bArr, 0, i);
                        } else {
                            CloseableUtils.close(inputStream);
                            CloseableUtils.close(fileOutputStream2);
                            CloseableUtils.close(zstdInputStream);
                            return;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    CloseableUtils.close(inputStream);
                    CloseableUtils.close(fileOutputStream);
                    CloseableUtils.close(zstdInputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                zstdInputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            zstdInputStream = null;
        }
    }

    public static void LIZIZ(InterfaceC1560510qbO interfaceC1560510qbO, InterfaceC1560510qbO interfaceC1560510qbO2) throws Throwable {
        ZstdInputStream zstdInputStream;
        if (interfaceC1560510qbO == null) {
            Intrinsics.throwNpe();
        }
        C1560520qbP c1560520qbP = new C1560520qbP(interfaceC1560510qbO);
        try {
            zstdInputStream = new ZstdInputStream(c1560520qbP);
        } catch (Throwable th) {
            th = th;
            zstdInputStream = null;
        }
        try {
            byte[] bArr = new byte[32768];
            new Ref.IntRef();
            while (true) {
                int i = zstdInputStream.read(bArr);
                if (i != -1) {
                    interfaceC1560510qbO2.LIZ(0, i, bArr);
                } else {
                    CloseableUtils.close(c1560520qbP);
                    CloseableUtils.close(zstdInputStream);
                    return;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            CloseableUtils.close(c1560520qbP);
            CloseableUtils.close(zstdInputStream);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.Closeable, java.io.FileOutputStream, java.io.OutputStream] */
    public static void LIZJ(InputStream inputStream, String str, String str2) throws Throwable {
        ?? fileOutputStream;
        ZipInputStream zipInputStream = null;
        try {
            String canonicalPath = new File(str).getCanonicalPath();
            Intrinsics.checkExpressionValueIsNotNull(canonicalPath, "File(dir).canonicalPath");
            ZipInputStream zipInputStream2 = new ZipInputStream(inputStream);
            boolean z = false;
            while (true) {
                try {
                    ZipEntry nextEntry = zipInputStream2.getNextEntry();
                    if (nextEntry != null) {
                        String name = nextEntry.getName();
                        Intrinsics.checkExpressionValueIsNotNull(name, "name");
                        if (!StringsKt__StringsJVMKt.startsWith$default(name, "__MACOSX/", false, 2, zipInputStream) && !StringsKt__StringsJVMKt.endsWith$default(name, ".DS_Store", false, 2, zipInputStream)) {
                            if (!StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "../", false, 2, (Object) zipInputStream)) {
                                if (str2 != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(str2);
                                    sb.append(File.separator);
                                    if (!StringsKt__StringsJVMKt.startsWith$default(name, StringBuilderCache.release(sb), false, 2, zipInputStream)) {
                                        C1557550qWc.LIZJ(new File(canonicalPath));
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("the zip package outermost folder is not named by channel:");
                                        sb2.append(str2);
                                        sb2.append(",name:");
                                        sb2.append(name);
                                        throw new RuntimeException(StringBuilderCache.release(sb2));
                                    }
                                }
                                if (nextEntry.isDirectory()) {
                                    File file = new File(canonicalPath, name);
                                    String canonicalPath2 = file.getCanonicalPath();
                                    Intrinsics.checkExpressionValueIsNotNull(canonicalPath2, "folder.canonicalPath");
                                    if (StringsKt__StringsJVMKt.startsWith$default(canonicalPath2, canonicalPath, false, 2, zipInputStream)) {
                                        file.mkdirs();
                                    } else {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("directory traversal, dir:");
                                        sb3.append(name);
                                        throw new RuntimeException(StringBuilderCache.release(sb3));
                                    }
                                } else {
                                    String canonicalPath3 = new File(canonicalPath, name).getCanonicalPath();
                                    Intrinsics.checkExpressionValueIsNotNull(canonicalPath3, "canonicalPath");
                                    if (StringsKt__StringsJVMKt.startsWith$default(canonicalPath3, canonicalPath, false, 2, zipInputStream)) {
                                        File file2 = new File(canonicalPath3);
                                        file2.getParentFile().mkdirs();
                                        try {
                                            fileOutputStream = new FileOutputStream(file2);
                                        } catch (Throwable th) {
                                            th = th;
                                        }
                                        try {
                                            BufferedInputStream bufferedInputStream = new BufferedInputStream(zipInputStream2);
                                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                                            byte[] bArr = new byte[8192];
                                            while (true) {
                                                int i = bufferedInputStream.read(bArr);
                                                if (i == -1) {
                                                    break;
                                                } else {
                                                    bufferedOutputStream.write(bArr, 0, i);
                                                }
                                            }
                                            bufferedOutputStream.flush();
                                            if (file2.exists()) {
                                                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file2));
                                                byte[] bArr2 = new byte[8192];
                                                CRC32 crc32 = new CRC32();
                                                while (true) {
                                                    int i2 = bufferedInputStream2.read(bArr2);
                                                    if (i2 == -1) {
                                                        break;
                                                    } else {
                                                        crc32.update(bArr2, 0, i2);
                                                    }
                                                }
                                                bufferedInputStream2.close();
                                                long value = crc32.getValue();
                                                long crc = nextEntry.getCrc();
                                                if (crc <= 0 || value == crc) {
                                                    CloseableUtils.close(fileOutputStream);
                                                } else {
                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                    sb4.append("unzip failed, crc check error: ");
                                                    sb4.append(name);
                                                    sb4.append(", crc32: ");
                                                    sb4.append(value);
                                                    sb4.append(",expected crc32: ");
                                                    sb4.append(nextEntry.getCrc());
                                                    throw new RuntimeException(StringBuilderCache.release(sb4));
                                                }
                                            } else {
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append("unzip failed, file not exist: ");
                                                sb5.append(name);
                                                throw new RuntimeException(StringBuilderCache.release(sb5));
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            zipInputStream = fileOutputStream;
                                            CloseableUtils.close(zipInputStream);
                                            throw th;
                                        }
                                    } else {
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("directory traversal, file name:");
                                        sb6.append(name);
                                        throw new RuntimeException(StringBuilderCache.release(sb6));
                                    }
                                }
                            } else {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append("directory traversal, dir:");
                                sb7.append(name);
                                throw new RuntimeException(StringBuilderCache.release(sb7));
                            }
                        }
                        z = true;
                        zipInputStream = null;
                    } else if (z) {
                        CloseableUtils.close(zipInputStream2);
                        return;
                    } else {
                        inputStream.reset();
                        throw new RuntimeException("not zip file");
                    }
                } catch (Throwable th3) {
                    th = th3;
                    zipInputStream = zipInputStream2;
                    CloseableUtils.close(zipInputStream);
                    throw th;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
