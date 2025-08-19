package com.alibaba.wireless.security.framework.utils;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/* loaded from: classes3.dex */
public class b {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static String a(File file) throws Throwable {
        BufferedReader bufferedReader;
        ?? string = 0;
        string = 0;
        string = 0;
        string = 0;
        string = 0;
        if (file != null && file.exists()) {
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            string = sb.toString();
                            return string;
                        }
                        sb.append(line);
                    }
                } catch (Exception unused) {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception unused2) {
                        }
                    }
                    return string;
                } catch (Throwable th) {
                    th = th;
                    string = bufferedReader;
                    if (string != 0) {
                        try {
                            string.close();
                        } catch (Exception unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused4) {
                bufferedReader = string;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return string;
    }

    public static boolean a(File file, String str) throws IOException {
        boolean zRenameTo = false;
        if (file != null && str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(file.getAbsolutePath());
            sb.append(".tmp");
            File file2 = new File(StringBuilderCache.release(sb));
            BufferedWriter bufferedWriter = null;
            try {
                if (!file2.exists()) {
                    file2.createNewFile();
                }
                BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file2, false));
                try {
                    bufferedWriter2.write(str);
                    bufferedWriter2.flush();
                    bufferedWriter2.close();
                    zRenameTo = file2.renameTo(file);
                    return zRenameTo;
                } catch (Exception unused) {
                    bufferedWriter = bufferedWriter2;
                    try {
                        bufferedWriter.close();
                    } catch (Exception unused2) {
                    }
                    return zRenameTo;
                } catch (Throwable th) {
                    try {
                        bufferedWriter2.close();
                        throw th;
                    } catch (Exception unused3) {
                        throw th;
                    }
                }
            } catch (Exception unused4) {
                if (0 != 0) {
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zRenameTo;
    }

    public static boolean a(String str) {
        return (str.contains("..") || str.contains("\\") || str.contains("%")) ? false : true;
    }
}
