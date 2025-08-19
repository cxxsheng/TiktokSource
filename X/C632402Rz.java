package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.wrap.model.IRecordSegmentData;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;

/* renamed from: X.02Rz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C632402Rz {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Pair<Integer, String> LIZ(List<? extends IRecordSegmentData> list) {
        boolean z;
        if (list != null) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.tmp", "obtstav2", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (!list.isEmpty()) {
                Iterator<T> it = list.iterator();
                if (it.hasNext()) {
                    String videoPath = ((IRecordSegmentData) it.next()).getVideoPath();
                    if (videoPath != null && videoPath.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        return new Pair<>(2, "path is null");
                    }
                    File file = new File(videoPath);
                    if (!file.exists()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("file not exist: ");
                        sb.append(videoPath);
                        return new Pair<>(2, StringBuilderCache.release(sb));
                    }
                    if (file.length() == 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("file length 0: ");
                        sb2.append(videoPath);
                        return new Pair<>(1, StringBuilderCache.release(sb2));
                    }
                    if (file.length() < 500) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("file length short: ");
                        sb3.append(videoPath);
                        return new Pair<>(3, StringBuilderCache.release(sb3));
                    }
                    return new Pair<>(0, "");
                }
                return new Pair<>(0, "");
            }
        }
        return new Pair<>(4, "fileList is null");
    }
}
