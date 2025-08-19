package bytedance.io;

import X.C1267290iyS;
import X.C1267320iyV;
import bytedance.io.exception.IllegalPathException;
import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.net.URI;
import java.util.ArrayList;

/* loaded from: classes21.dex */
public class BdFile extends File {
    public static final C1267290iyS fms = C1267320iyV.LIZ;

    @Override // java.io.File
    public BdFile getAbsoluteFile() {
        try {
            return new BdFile(getAbsolutePath());
        } catch (IllegalPathException e) {
            e.toString();
            return null;
        }
    }

    @Override // java.io.File
    public String getParent() {
        String parent = super.getParent();
        if (parent == null) {
            return null;
        }
        try {
            return new BdFile(parent).getPath();
        } catch (IllegalPathException e) {
            e.toString();
            return null;
        }
    }

    @Override // java.io.File
    public BdFile getParentFile() {
        String parent = super.getParent();
        if (parent == null) {
            return null;
        }
        try {
            return new BdFile(parent);
        } catch (IllegalPathException e) {
            e.toString();
            return null;
        }
    }

    @Override // java.io.File
    public BdFile[] listFiles() {
        String[] list = list();
        if (list == null) {
            return null;
        }
        int length = list.length;
        BdFile[] bdFileArr = new BdFile[length];
        for (int i = 0; i < length; i++) {
            try {
                bdFileArr[i] = new BdFile(getPath(), list[i]);
            } catch (IllegalPathException e) {
                e.toString();
            }
        }
        return bdFileArr;
    }

    public BdFile(String str) {
        super(fms.LIZIZ(str));
        setLastModified(System.currentTimeMillis());
    }

    @Override // java.io.File
    public BdFile[] listFiles(FileFilter fileFilter) {
        BdFile bdFile;
        String[] list = list();
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            try {
                bdFile = new BdFile(getPath(), str);
            } catch (IllegalPathException e) {
                e.toString();
                bdFile = null;
            }
            if (fileFilter == null || fileFilter.accept(bdFile)) {
                arrayList.add(bdFile);
            }
        }
        return (BdFile[]) arrayList.toArray(new BdFile[arrayList.size()]);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BdFile(URI uri) {
        C1267290iyS c1267290iyS = fms;
        c1267290iyS.getClass();
        if (uri.isAbsolute()) {
            if (!uri.isOpaque()) {
                String scheme = uri.getScheme();
                if (scheme != null && scheme.equalsIgnoreCase("file")) {
                    if (uri.getAuthority() == null) {
                        if (uri.getFragment() == null) {
                            if (uri.getQuery() == null) {
                                String path = uri.getPath();
                                if (!path.equals("")) {
                                    if (path.endsWith("/") && path.length() > 1) {
                                        path = path.substring(0, path.length() - 1);
                                    }
                                    char c = File.separatorChar;
                                    path = c != '/' ? path.replace('/', c) : path;
                                    int length = path.length();
                                    char[] charArray = path.toCharArray();
                                    int i = 0;
                                    char c2 = 0;
                                    int i2 = 0;
                                    while (i < length) {
                                        char c3 = charArray[i];
                                        if (c3 != '/' || c2 != '/') {
                                            charArray[i2] = c3;
                                            i2++;
                                        }
                                        i++;
                                        c2 = c3;
                                    }
                                    if (c2 == '/' && length > 1) {
                                        i2--;
                                    }
                                    super(c1267290iyS.LIZIZ(i2 != length ? new String(charArray, 0, i2) : path));
                                    setLastModified(System.currentTimeMillis());
                                    return;
                                }
                                throw new IllegalArgumentException("URI path component is empty");
                            }
                            throw new IllegalArgumentException("URI has a query component");
                        }
                        throw new IllegalArgumentException("URI has a fragment component");
                    }
                    throw new IllegalArgumentException("URI has an authority component");
                }
                throw new IllegalArgumentException("URI scheme is not \"file\"");
            }
            throw new IllegalArgumentException("URI is not hierarchical");
        }
        throw new IllegalArgumentException("URI is not absolute");
    }

    @Override // java.io.File
    public BdFile[] listFiles(FilenameFilter filenameFilter) {
        String[] list = list();
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (filenameFilter == null || filenameFilter.accept(this, str)) {
                try {
                    arrayList.add(new BdFile(getPath(), str));
                } catch (IllegalPathException e) {
                    e.toString();
                }
            }
        }
        return (BdFile[]) arrayList.toArray(new BdFile[arrayList.size()]);
    }

    public BdFile(String str, String str2) {
        super(fms.LIZJ(str, str2));
        setLastModified(System.currentTimeMillis());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BdFile(File file, String str) {
        C1267290iyS c1267290iyS = fms;
        c1267290iyS.getClass();
        if (str != null) {
            if (file != null) {
                if (file.getPath().equals("")) {
                    str = c1267290iyS.LIZJ("/", str);
                } else {
                    str = c1267290iyS.LIZJ(file.getPath(), str);
                }
            } else {
                str = c1267290iyS.LIZIZ(str);
            }
        }
        super(str);
        setLastModified(System.currentTimeMillis());
    }
}
