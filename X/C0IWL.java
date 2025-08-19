package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FilenameFilter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0IWL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IWL {
    public final File LIZ;
    public final String LIZIZ;
    public final Regex LIZJ;

    public C0IWL(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        this.LIZ = dir;
        this.LIZIZ = "latest_version_code";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(.*)\\.");
        sb.append("latest_version_code");
        this.LIZJ = new Regex(StringBuilderCache.release(sb));
    }

    public final File LIZ(boolean z) {
        if (!this.LIZ.exists()) {
            this.LIZ.mkdirs();
        }
        File[] fileArrListFiles = this.LIZ.listFiles(new FilenameFilter() { // from class: X.0IWM
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String name) {
                Regex regex = this.LIZ.LIZJ;
                Intrinsics.checkNotNullExpressionValue(name, "name");
                return regex.matches(name);
            }
        });
        if (fileArrListFiles != null) {
            if (fileArrListFiles.length == 1) {
                return fileArrListFiles[0];
            }
            for (File file : fileArrListFiles) {
                IOUtils.delete(file);
            }
        }
        File file2 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("0.");
        sb.append(this.LIZIZ);
        File file3 = new File(file2, StringBuilderCache.release(sb));
        if (z && file3.createNewFile()) {
            return file3;
        }
        return null;
    }

    public final void LIZIZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int i = 0;
        do {
            try {
                File fileLIZ = LIZ(true);
                if (fileLIZ != null) {
                    String counterName = fileLIZ.getName();
                    Regex regex = this.LIZJ;
                    Intrinsics.checkNotNullExpressionValue(counterName, "counterName");
                    MatchResult matchResultMatchEntire = regex.matchEntire(counterName);
                    if (matchResultMatchEntire != null && fileLIZ.renameTo(new File(this.LIZ, StringsKt__StringsJVMKt.replaceFirst$default(counterName, matchResultMatchEntire.getGroupValues().get(1), value, false, 4, (Object) null)))) {
                        return;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.com.pat2.ato1", "se", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("AtomicFileCounter", e);
            }
            i++;
        } while (i < 5);
    }
}
