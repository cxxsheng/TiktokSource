package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.0HId, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC442880HId {
    public final File LIZ;
    public final Pattern LIZIZ = LIZ();

    public abstract Pattern LIZ();

    public abstract boolean LIZIZ(String str);

    public AbstractC442880HId(File file) {
        this.LIZ = file;
    }

    public final void LIZJ(List<String> list) {
        BufferedReader bufferedReader;
        if (!this.LIZ.exists()) {
            return;
        }
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(this.LIZ)));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (LIZIZ(line)) {
                        Matcher matcher = this.LIZIZ.matcher(line);
                        if (matcher.find() && matcher.groupCount() == 1) {
                            String strGroup = matcher.group(1);
                            ArrayList arrayList = (ArrayList) list;
                            if (!arrayList.contains(strGroup)) {
                                arrayList.add(strGroup);
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.b.cr.dumper.BuildId$SoListContainer", "loadSoList", "java/lang/Throwable", ProfileManager.VERSION);
                    C1265480ivX.LIZ(bufferedReader);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
        C1265480ivX.LIZ(bufferedReader);
    }
}
