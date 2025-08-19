package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.reparo.core.WandTrick;
import com.bytedance.reparo.core.exception.PatchParseException;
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

/* renamed from: X.1FFI, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FFI {
    public final C1G8D LIZ;
    public final File LIZIZ;
    public final InterfaceC459770Htk LIZJ;
    public final File LIZLLL;
    public final File LJ;
    public final File LJFF;
    public final Map<String, C1FFK> LJI = new HashMap();

    public final void LIZ() throws Throwable {
        Object next;
        List<C1757800vjb> listLIZ = C1757790vja.LIZ(this.LJ);
        if (listLIZ != null && listLIZ.size() != 0) {
            for (C1757800vjb c1757800vjb : listLIZ) {
                Iterator it = ((HashMap) this.LJI).keySet().iterator();
                while (it.hasNext()) {
                    C1FFK c1ffk = (C1FFK) ((HashMap) this.LJI).get(it.next());
                    if (c1ffk != null) {
                        C1FFL c1ffl = new C1FFL(c1757800vjb);
                        Iterator it2 = ((ArrayList) c1ffk.LIZ).iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (TextUtils.equals(((C1FFJ) next).LIZIZ, c1ffl.LIZ.LIZ)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C1FFJ c1ffj = (C1FFJ) next;
                        if (c1ffj != null) {
                            c1ffj.LJ = c1757800vjb.LIZIZ;
                        }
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
            CatcherTrace.reportThrowable(e, "c.b.reparo.co.par3.PatchFileParser", "pa", "java/io/IOException", ProfileManager.VERSION);
            throw new PatchParseException(e.getMessage(), e, 400);
        }
    }

    public final void LIZJ(ZipFile zipFile, ZipEntry zipEntry) throws Throwable {
        getClass();
        if (zipEntry.getName().endsWith(".so")) {
            String hostAbi = this.LIZJ.getHostAbi();
            String name = zipEntry.getName();
            String strSubstring = name.substring(name.lastIndexOf("/") + 1);
            C1FFJ c1ffj = new C1FFJ();
            c1ffj.LIZIZ = strSubstring;
            c1ffj.LIZJ = name;
            c1ffj.LIZ = name.split("/")[1];
            zipEntry.getCrc();
            try {
                if (TextUtils.equals(hostAbi, c1ffj.LIZ)) {
                    InputStream inputStream = zipFile.getInputStream(zipEntry);
                    File file = new File(this.LIZLLL, zipEntry.getName());
                    C0HT2.LJIIIZ(file, inputStream);
                    c1ffj.LIZLLL = file;
                }
                C1FFK c1ffk = (C1FFK) ((HashMap) this.LJI).get(c1ffj.LIZ);
                if (c1ffk == null) {
                    c1ffk = new C1FFK(c1ffj.LIZ);
                    ((HashMap) this.LJI).put(c1ffj.LIZ, c1ffk);
                }
                if (!((ArrayList) c1ffk.LIZ).contains(c1ffj)) {
                    ((ArrayList) c1ffk.LIZ).add(c1ffj);
                    if (!WandTrick.LJII(c1ffj.LIZIZ)) {
                        c1ffk.LIZIZ = true;
                        return;
                    }
                    return;
                }
                return;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.reparo.co.par3.PatchFileParser", "parseSoEntry", "java/io/IOException", ProfileManager.VERSION);
                throw new PatchParseException("parse patch so entry failed. ", e, 403);
            }
        }
        if (TextUtils.equals(zipEntry.getName(), "so-info.txt")) {
            try {
                C0HT2.LJIIIZ(this.LJ, zipFile.getInputStream(zipEntry));
                return;
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.reparo.co.par3.PatchFileParser", "parseSoInfoFile", "java/io/IOException", ProfileManager.VERSION);
                throw new PatchParseException("parse so-info.txt failed. ", e2, 401);
            }
        }
        if ((TextUtils.equals(zipEntry.getName(), "patch_classes_methods.txt") || TextUtils.equals(zipEntry.getName(), "added_classes.txt") || zipEntry.getName().startsWith("deoptimize_methods") || zipEntry.getName().endsWith(".dex")) && zipEntry.getSize() > 0) {
            try {
                C0HT2.LJIIIZ(new File(this.LJFF, zipEntry.getName()), zipFile.getInputStream(zipEntry));
            } catch (IOException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.reparo.co.par3.PatchFileParser", "parseJavaPatchFile", "java/io/IOException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parse ");
                sb.append(zipEntry.getName());
                sb.append(" failed.");
                throw new PatchParseException(StringBuilderCache.release(sb), e3, 402);
            }
        }
    }

    public C1FFI(File file, InterfaceC459770Htk interfaceC459770Htk, File file2, C1G8D c1g8d) {
        this.LIZIZ = file;
        this.LIZJ = interfaceC459770Htk;
        this.LIZLLL = file2;
        this.LIZ = c1g8d;
        this.LJ = new File(file2, "so-info.txt");
        this.LJFF = new File(file2, "java");
    }
}
