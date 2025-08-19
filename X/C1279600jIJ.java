package X;

import bytedance.io.BdFile;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jIJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279600jIJ {
    public final BdFile LIZ;
    public final BdFile LIZIZ;

    public C1279600jIJ(String uid, int i) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        BdFile bdFile = new BdFile("y+2X0bfqfIqkZDbYHfFiN/8XI5L6pbEB5c+baWVP2GFA7LLg5kfm", String.valueOf(i));
        this.LIZ = bdFile;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(bdFile.getCanonicalPath());
        sb.append(File.separator);
        sb.append(uid);
        this.LIZIZ = new BdFile(StringBuilderCache.release(sb));
        if (!bdFile.exists()) {
            try {
                bdFile.mkdirs();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.sum.ca.sum1", "<i", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(e.getMessage());
            }
        }
    }
}
