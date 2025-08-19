package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collection;
import org.apache.commons.io.DirectoryWalker;
import org.apache.commons.io.FileUtils;

/* renamed from: X.1Hkf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2370861Hkf extends DirectoryWalker<C2370821Hkb> {
    @Override // org.apache.commons.io.DirectoryWalker
    public void handleFile(File file, int i, Collection<C2370821Hkb> collection) throws NumberFormatException, IOException {
        super.handleFile(file, i, collection);
        try {
            long j = Long.parseLong(file.getName());
            String fileToString = FileUtils.readFileToString(file, Charset.forName("UTF-8"));
            C2370821Hkb c2370821Hkb = new C2370821Hkb();
            c2370821Hkb.LIZIZ = fileToString;
            c2370821Hkb.LIZ = j;
            collection.add(c2370821Hkb);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.sm.rec1.set18", "hfi", "java/lang/NumberFormatException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
