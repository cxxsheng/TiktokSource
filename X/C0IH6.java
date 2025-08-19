package X;

import android.app.Application;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: X.0IH6, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IH6 {
    public final Application LIZ;
    public String LIZIZ;
    public int LIZJ = -1;

    public final String LIZIZ() throws IOException {
        String strLIZLLL;
        String str;
        String[] strArr;
        HashSet hashSet;
        int i;
        System.currentTimeMillis();
        if (!C459780Htl.LIZ) {
            if (this.LIZIZ == null) {
                try {
                    ZipFile zipFile = new ZipFile(new File(this.LIZ.getApplicationInfo().sourceDir));
                    Set<String> setLIZ = LIZ(zipFile);
                    zipFile.close();
                    strArr = Build.SUPPORTED_ABIS;
                    hashSet = (HashSet) setLIZ;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.hot3.ru.par3.abi1", "parseHostAbi", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C2331081G6l.LIZJ("AbiHelper", "parse host abi failed. ", e);
                }
                if (hashSet.isEmpty()) {
                    str = strArr[0];
                } else {
                    int length = strArr.length;
                    for (i = 0; i < length; i++) {
                        str = strArr[i];
                        if (hashSet.contains(str)) {
                            break;
                        }
                    }
                    str = "unknown_host_abi";
                }
                this.LIZIZ = str;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parse host abi : ");
                sb.append(this.LIZIZ);
                C2331081G6l.LIZLLL("AbiHelper", StringBuilderCache.release(sb));
            }
            strLIZLLL = this.LIZIZ;
        } else {
            strLIZLLL = C459400Ht9.LIZLLL();
        }
        System.currentTimeMillis();
        return strLIZLLL;
    }

    public C0IH6(Application application) {
        this.LIZ = application;
    }

    public static Set<String> LIZ(ZipFile zipFile) {
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        HashSet hashSet = new HashSet();
        while (enumerationEntries.hasMoreElements()) {
            String name = enumerationEntries.nextElement().getName();
            if (name.endsWith(".so")) {
                hashSet.add(name.split("/")[1]);
            }
        }
        return hashSet;
    }
}
