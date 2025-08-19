package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.hotfix.runtime.Options;
import com.bytedance.hotfix.runtime.exception.PatchParseException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* renamed from: X.1FEN, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FEN {
    public final Options LIZ;
    public final File LIZIZ;
    public final C0IH6 LIZJ;
    public final File LIZLLL;
    public final File LJ;
    public final File LJFF;
    public final Map<String, C1FC4> LJI = new HashMap();

    public final void LIZ() throws Throwable {
        C1FC7 c1fc7LIZ;
        List<C1757780vjZ> listLIZ = C1757770vjY.LIZ(this.LJ);
        if (listLIZ != null && listLIZ.size() != 0) {
            for (final C1757780vjZ c1757780vjZ : listLIZ) {
                Iterator it = ((HashMap) this.LJI).keySet().iterator();
                while (it.hasNext()) {
                    C1FC4 c1fc4 = (C1FC4) ((HashMap) this.LJI).get(it.next());
                    if (c1fc4 != null && (c1fc7LIZ = c1fc4.LIZ(new C1FC3<C1FC7>() { // from class: X.1FC5
                        @Override // X.C1FC3
                        public final boolean apply(C1FC7 c1fc7) {
                            return TextUtils.equals(c1fc7.LIZIZ, c1757780vjZ.LIZ);
                        }
                    })) != null) {
                        c1fc7LIZ.LJ = c1757780vjZ.LIZIZ;
                    }
                }
            }
        }
    }

    public final void LIZIZ() throws Throwable {
        try {
            ZipFile zipFile = new ZipFile(this.LIZIZ);
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (!zipEntryNextElement.getName().contains("..")) {
                    LIZJ(zipFile, zipEntryNextElement);
                }
            }
            zipFile.close();
            LIZ();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.hot3.ru.par3.PatchFileParser", "pa", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            throw new PatchParseException(e.getMessage());
        }
    }

    public final void LIZJ(ZipFile zipFile, ZipEntry zipEntry) throws Throwable {
        if (this.LIZ.enableSoFix) {
            if (zipEntry.getName().endsWith(".so")) {
                String strLIZIZ = this.LIZJ.LIZIZ();
                String name = zipEntry.getName();
                String strSubstring = name.substring(name.lastIndexOf("/") + 1);
                C1FC7 c1fc7 = new C1FC7();
                c1fc7.LIZIZ = strSubstring;
                c1fc7.LIZJ = name;
                c1fc7.LIZ = name.split("/")[1];
                zipEntry.getCrc();
                try {
                    if (TextUtils.equals(strLIZIZ, c1fc7.LIZ)) {
                        InputStream inputStream = zipFile.getInputStream(zipEntry);
                        File file = new File(this.LIZLLL, zipEntry.getName());
                        C444720HPf.LJFF(file, inputStream);
                        c1fc7.LIZLLL = file;
                    }
                    C1FC4 c1fc4 = (C1FC4) ((HashMap) this.LJI).get(c1fc7.LIZ);
                    if (c1fc4 == null) {
                        c1fc4 = new C1FC4(c1fc7.LIZ);
                        ((HashMap) this.LJI).put(c1fc7.LIZ, c1fc4);
                    }
                    if (!((ArrayList) c1fc4.LIZ).contains(c1fc7)) {
                        ((ArrayList) c1fc4.LIZ).add(c1fc7);
                        return;
                    }
                    return;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.hot3.ru.par3.PatchFileParser", "parseSoEntry", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    throw new PatchParseException("parse patch so entry failed. ", e);
                }
            }
            if (TextUtils.equals(zipEntry.getName(), "so-info.txt")) {
                try {
                    C444720HPf.LJFF(this.LJ, zipFile.getInputStream(zipEntry));
                    return;
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.hot3.ru.par3.PatchFileParser", "parseSoInfoFile", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    throw new PatchParseException("parse so-info.txt failed. ", e2);
                }
            }
        }
        if (TextUtils.equals(zipEntry.getName(), "patch.jar")) {
            try {
                C444720HPf.LJFF(this.LJFF, zipFile.getInputStream(zipEntry));
            } catch (IOException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.hot3.ru.par3.PatchFileParser", "parseJavaPatchFile", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                throw new PatchParseException("parse patch.jar failed.", e3);
            }
        }
    }

    public C1FEN(File file, C0IH6 c0ih6, File file2, Options options) {
        this.LIZIZ = file;
        this.LIZJ = c0ih6;
        this.LIZLLL = file2;
        this.LIZ = options;
        this.LJ = new File(file2, "so-info.txt");
        this.LJFF = new File(file2, "patch.jar");
    }
}
