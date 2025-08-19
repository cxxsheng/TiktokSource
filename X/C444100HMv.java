package X;

import android.os.Build;
import com.bytedance.apm6.util.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* renamed from: X.0HMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444100HMv {
    public static String[] LIZ() throws Throwable {
        FileReader fileReader;
        String[] strArr = {"", ""};
        BufferedReader bufferedReader = null;
        try {
            fileReader = new FileReader("/proc/cpuinfo");
            try {
                BufferedReader bufferedReader2 = new BufferedReader(fileReader, 8192);
                try {
                    String[] strArrSplit = bufferedReader2.readLine().split("\\s+");
                    for (int i = 2; i < strArrSplit.length; i++) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strArr[0]);
                        sb.append(strArrSplit[i]);
                        sb.append(" ");
                        strArr[0] = StringBuilderCache.release(sb);
                    }
                    String[] strArrSplit2 = bufferedReader2.readLine().split("\\s+");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strArr[1]);
                    sb2.append(strArrSplit2[2]);
                    strArr[1] = StringBuilderCache.release(sb2);
                    IOUtils.closeQuietly(bufferedReader2);
                } catch (IOException unused) {
                    bufferedReader = bufferedReader2;
                    IOUtils.closeQuietly(bufferedReader);
                    IOUtils.closeQuietly(fileReader);
                    return strArr;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    IOUtils.closeQuietly(bufferedReader);
                    IOUtils.closeQuietly(fileReader);
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused3) {
            fileReader = null;
        } catch (Throwable th3) {
            th = th3;
            fileReader = null;
        }
        IOUtils.closeQuietly(fileReader);
        return strArr;
    }

    public static String[] LIZJ() throws Throwable {
        FileReader fileReader;
        BufferedReader bufferedReader;
        String[] strArr = {"null", "null", "null", "null"};
        BufferedReader bufferedReader2 = null;
        try {
            fileReader = new FileReader("/proc/version");
            try {
                bufferedReader = new BufferedReader(fileReader, 8192);
            } catch (IOException unused) {
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException unused2) {
            fileReader = null;
        } catch (Throwable th2) {
            th = th2;
            fileReader = null;
        }
        try {
            strArr[0] = bufferedReader.readLine().split("\\s+")[2];
            IOUtils.closeQuietly(bufferedReader);
        } catch (IOException unused3) {
            bufferedReader2 = bufferedReader;
            IOUtils.closeQuietly(bufferedReader2);
            IOUtils.closeQuietly(fileReader);
            strArr[1] = Build.VERSION.RELEASE;
            strArr[2] = Build.MODEL;
            strArr[3] = Build.DISPLAY;
            return strArr;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader2 = bufferedReader;
            IOUtils.closeQuietly(bufferedReader2);
            IOUtils.closeQuietly(fileReader);
            throw th;
        }
        IOUtils.closeQuietly(fileReader);
        strArr[1] = Build.VERSION.RELEASE;
        strArr[2] = Build.MODEL;
        strArr[3] = Build.DISPLAY;
        return strArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x011b  */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long[] LIZIZ() {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C444100HMv.LIZIZ():long[]");
    }
}
