package X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.getkeepsafe.relinker.MissingLibraryException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: X.19re, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21713519re {
    public final Set<String> LIZ;
    public final InterfaceC21714219rl LIZIZ;
    public final InterfaceC21714119rk LIZJ;
    public boolean LIZLLL;

    public C21713519re() {
        C21713619rf c21713619rf = new C21713619rf();
        C21713819rh c21713819rh = new C21713819rh();
        this.LIZ = new HashSet();
        this.LIZIZ = c21713619rf;
        this.LIZJ = c21713819rh;
    }

    public static void LIZLLL(String str, Object... objArr) {
        String.format(Locale.US, str, objArr);
    }

    public final void LIZIZ(Context context, String str) throws IOException {
        if (context != null) {
            if (str != null && str.length() != 0) {
                LIZLLL("Beginning load of %s...", str);
                LIZJ(context, str, null);
                return;
            }
            throw new IllegalArgumentException("Given library is either null or empty");
        }
        throw new IllegalArgumentException("Given context is null");
    }

    public final File LIZ(Context context, String str, String str2) {
        boolean z;
        String strLIZ = ((C21713619rf) this.LIZIZ).LIZ(str);
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new File(context.getDir("lib", 0), strLIZ);
        }
        File dir = context.getDir("lib", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(".");
        sb.append(str2);
        return new File(dir, StringBuilderCache.release(sb));
    }

    public final void LIZJ(Context context, String str, String str2) throws IOException {
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        char c = 0;
        int i = 1;
        if (((HashSet) this.LIZ).contains(str)) {
            LIZLLL("%s already loaded previously!", str);
            return;
        }
        try {
            this.LIZIZ.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
            ((HashSet) this.LIZ).add(str);
            LIZLLL("%s (%s) was loaded normally!", str, str2);
        } catch (UnsatisfiedLinkError e) {
            LIZLLL("Loading the library normally failed: %s", Log.getStackTraceString(e));
            LIZLLL("%s (%s) was not loaded normally, re-linking...", str, str2);
            File fileLIZ = LIZ(context, str, str2);
            if (!fileLIZ.exists()) {
                File dir = context.getDir("lib", 0);
                File fileLIZ2 = LIZ(context, str, str2);
                final String strLIZ = ((C21713619rf) this.LIZIZ).LIZ(str);
                File[] fileArrListFiles = dir.listFiles(new FilenameFilter() { // from class: X.19ri
                    @Override // java.io.FilenameFilter
                    public final boolean accept(File file, String str3) {
                        return str3.startsWith(strLIZ);
                    }
                });
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (!file.getAbsolutePath().equals(fileLIZ2.getAbsolutePath())) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        }
                    }
                }
                InterfaceC21714119rk interfaceC21714119rk = this.LIZJ;
                this.LIZIZ.getClass();
                String[] strArr = Build.SUPPORTED_ABIS;
                if (strArr.length <= 0) {
                    String str3 = Build.CPU_ABI2;
                    if (str3 != null && str3.length() != 0) {
                        strArr = new String[]{Build.CPU_ABI, str3};
                    } else {
                        strArr = new String[]{Build.CPU_ABI};
                    }
                }
                String strLIZ2 = ((C21713619rf) this.LIZIZ).LIZ(str);
                interfaceC21714119rk.getClass();
                try {
                    ApplicationInfo applicationInfo = context.getApplicationInfo();
                    int i2 = 0;
                    while (true) {
                        int i3 = i2 + 1;
                        int i4 = 5;
                        if (i2 < 5) {
                            try {
                                ZipFile zipFile = new ZipFile(new File(applicationInfo.sourceDir), 1);
                                int i5 = 0;
                                while (true) {
                                    int i6 = i5 + 1;
                                    if (i5 < i4) {
                                        try {
                                            ZipEntry entry = null;
                                            String strRelease = null;
                                            for (String str4 : strArr) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("lib");
                                                sb.append(File.separatorChar);
                                                sb.append(str4);
                                                sb.append(File.separatorChar);
                                                sb.append(strLIZ2);
                                                strRelease = StringBuilderCache.release(sb);
                                                entry = zipFile.getEntry(strRelease);
                                                if (entry != null) {
                                                    break;
                                                }
                                            }
                                            if (strRelease != null) {
                                                Object[] objArr = new Object[i];
                                                objArr[c] = strRelease;
                                                LIZLLL("Looking for %s in APK...", objArr);
                                            }
                                            if (entry == null) {
                                                if (strRelease != null) {
                                                    throw new MissingLibraryException(strRelease);
                                                }
                                                throw new MissingLibraryException(strLIZ2);
                                            }
                                            Object[] objArr2 = new Object[i];
                                            objArr2[c] = strRelease;
                                            LIZLLL("Found %s! Extracting...", objArr2);
                                            try {
                                                if (fileLIZ.exists() || fileLIZ.createNewFile()) {
                                                    try {
                                                        inputStream = zipFile.getInputStream(entry);
                                                    } catch (FileNotFoundException | IOException unused) {
                                                        inputStream = null;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        inputStream = null;
                                                    }
                                                    try {
                                                        fileOutputStream = new FileOutputStream(fileLIZ);
                                                        try {
                                                            byte[] bArr = new byte[4096];
                                                            long j = 0;
                                                            while (true) {
                                                                int i7 = inputStream.read(bArr);
                                                                if (i7 == -1) {
                                                                    break;
                                                                }
                                                                fileOutputStream.write(bArr, 0, i7);
                                                                j += i7;
                                                            }
                                                            fileOutputStream.flush();
                                                            fileOutputStream.getFD().sync();
                                                            if (j == fileLIZ.length()) {
                                                                C21713819rh.LIZ(inputStream);
                                                                C21713819rh.LIZ(fileOutputStream);
                                                                fileLIZ.setReadable(true, false);
                                                                fileLIZ.setExecutable(true, false);
                                                                fileLIZ.setWritable(true);
                                                                break;
                                                            }
                                                        } catch (FileNotFoundException | IOException unused2) {
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            C21713819rh.LIZ(inputStream);
                                                            C21713819rh.LIZ(fileOutputStream);
                                                            throw th;
                                                        }
                                                    } catch (FileNotFoundException | IOException unused3) {
                                                        fileOutputStream = null;
                                                        C21713819rh.LIZ(inputStream);
                                                        C21713819rh.LIZ(fileOutputStream);
                                                        i5 = i6;
                                                        c = 0;
                                                        i = 1;
                                                        i4 = 5;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        fileOutputStream = null;
                                                        C21713819rh.LIZ(inputStream);
                                                        C21713819rh.LIZ(fileOutputStream);
                                                        throw th;
                                                    }
                                                    C21713819rh.LIZ(inputStream);
                                                    C21713819rh.LIZ(fileOutputStream);
                                                }
                                            } catch (IOException unused4) {
                                            }
                                            i5 = i6;
                                            c = 0;
                                            i = 1;
                                            i4 = 5;
                                        } catch (Throwable th4) {
                                            try {
                                                zipFile.close();
                                                throw th4;
                                            } catch (IOException unused5) {
                                                throw th4;
                                            }
                                        }
                                    }
                                }
                                try {
                                    zipFile.close();
                                    break;
                                } catch (IOException unused6) {
                                }
                            } catch (IOException unused7) {
                                i2 = i3;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
            try {
                if (this.LIZLLL) {
                    for (String str5 : new C2382261I7h(fileLIZ).LIZ()) {
                        this.LIZIZ.getClass();
                        LIZIZ(context, str5.substring(3, str5.length() - 3));
                    }
                }
            } catch (IOException unused8) {
            }
            InterfaceC21714219rl interfaceC21714219rl = this.LIZIZ;
            String absolutePath = fileLIZ.getAbsolutePath();
            interfaceC21714219rl.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(absolutePath);
            ((HashSet) this.LIZ).add(str);
            LIZLLL("%s (%s) was re-linked!", str, str2);
        }
    }
}
