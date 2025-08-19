package X;

import com.facebook.binaryresource.FileBinaryResource;
import com.facebook.cache.disk.DefaultDiskStorage;
import com.facebook.common.file.FileUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.0zHT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1894120zHT implements InterfaceC1894100zHR {
    public final String LIZ;
    public final File LIZIZ;
    public final /* synthetic */ DefaultDiskStorage LIZJ;

    public final FileBinaryResource LIZ() throws FileUtils.RenameException {
        File fileLJIILJJIL = this.LIZJ.LJIILJJIL(this.LIZ);
        try {
            FileUtils.LIZIZ(this.LIZIZ, fileLJIILJJIL);
            if (fileLJIILJJIL.exists()) {
                this.LIZJ.LJII.getClass();
                fileLJIILJJIL.setLastModified(System.currentTimeMillis());
            }
            return FileBinaryResource.createOrNull(fileLJIILJJIL);
        } catch (FileUtils.RenameException e) {
            Throwable cause = e.getCause();
            if (cause != null && !(cause instanceof FileUtils.ParentDirNotFoundException)) {
                boolean z = cause instanceof FileNotFoundException;
            }
            this.LIZJ.LJI.getClass();
            throw e;
        }
    }

    public final void LIZIZ(InterfaceC1891090zCa interfaceC1891090zCa) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(this.LIZIZ);
            try {
                C1894130zHU c1894130zHU = new C1894130zHU(fileOutputStream);
                interfaceC1891090zCa.write(c1894130zHU);
                c1894130zHU.flush();
                long j = c1894130zHU.a;
                fileOutputStream.close();
                if (this.LIZIZ.length() == j) {
                } else {
                    throw new DefaultDiskStorage.IncompleteFileException(j, this.LIZIZ.length());
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (FileNotFoundException e) {
            this.LIZJ.LJI.getClass();
            throw e;
        }
    }

    public C1894120zHT(DefaultDiskStorage defaultDiskStorage, String str, File file) {
        this.LIZJ = defaultDiskStorage;
        this.LIZ = str;
        this.LIZIZ = file;
    }
}
