package com.byted.cast.linkcommon.cybergarage.util;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes41.dex */
public final class FileUtil {
    public static final boolean isXMLFileName(String str) {
        if (!StringUtil.hasData(str)) {
            return false;
        }
        return str.toLowerCase().endsWith("xml");
    }

    public static final byte[] load(FileInputStream fileInputStream) throws IOException {
        byte[] bArr = new byte[524288];
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i = fileInputStream.read(bArr);
            while (i > 0) {
                byteArrayOutputStream.write(bArr, 0, i);
                i = fileInputStream.read(bArr);
            }
            fileInputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            Debug.warning(e);
            return new byte[0];
        }
    }

    public static final byte[] load(String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            byte[] bArrLoad = load(fileInputStream);
            try {
                fileInputStream.close();
            } catch (IOException unused) {
            }
            return bArrLoad;
        } catch (Exception e2) {
            e = e2;
            fileInputStream2 = fileInputStream;
            Debug.warning(e);
            byte[] bArr = new byte[0];
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused2) {
                }
            }
            return bArr;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }

    public static final byte[] load(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            byte[] bArrLoad = load(fileInputStream);
            try {
                fileInputStream.close();
            } catch (IOException unused) {
            }
            return bArrLoad;
        } catch (Exception e2) {
            e = e2;
            fileInputStream2 = fileInputStream;
            Debug.warning(e);
            byte[] bArr = new byte[0];
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused2) {
                }
            }
            return bArr;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }
}
