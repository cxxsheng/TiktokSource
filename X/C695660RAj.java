package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordTemplateVideoAllowedHostSettings;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.ugc.aweme.creative.DemonstrationContent;
import java.net.URL;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RAj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695660RAj {
    public static int LIZ = -1;

    public static boolean LIZIZ(ShortVideoContext shortVideoContext) {
        String coverUrl;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "FollowingVideoSchemeRiskFilter", "riskFilter enterFrom: " + LIZ);
        if (LIZ == 0 || shortVideoContext.u1) {
            return true;
        }
        DemonstrationContent demonstrationContent = shortVideoContext.h7;
        String videoUrl = null;
        if (demonstrationContent != null) {
            coverUrl = demonstrationContent.getCoverUrl();
        } else {
            coverUrl = null;
        }
        DemonstrationContent demonstrationContent2 = shortVideoContext.h7;
        if (demonstrationContent2 != null) {
            videoUrl = demonstrationContent2.getVideoUrl();
        }
        if (coverUrl != null && coverUrl.length() != 0 && videoUrl != null && videoUrl.length() != 0) {
            try {
                if (LIZ(new URL(coverUrl))) {
                    if (LIZ(new URL(videoUrl))) {
                        return true;
                    }
                    return false;
                }
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.fol67.fol68", "noris", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return false;
    }

    public static boolean LIZ(URL url) {
        String host = url.getHost();
        if (host != null && host.length() != 0) {
            Lazy lazy = RecordTemplateVideoAllowedHostSettings.LIZIZ;
            if (((String[]) lazy.getValue()).length != 0) {
                String host2 = url.getHost();
                String path = url.getPath();
                for (String str : (String[]) lazy.getValue()) {
                    URL url2 = new URL(str);
                    String host3 = url2.getHost();
                    String path2 = url2.getPath();
                    if (path2 != null && path2.length() != 0) {
                        if (Intrinsics.areEqual(host2, host3) && Intrinsics.areEqual(path, path2)) {
                            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("riskFilter matched host&path: ");
                            sb.append(host2);
                            sb.append(path);
                            ToolsLogUtil.i(c1339120kqJ, "FollowingVideoSchemeRiskFilter", StringBuilderCache.release(sb));
                            return true;
                        }
                    } else if (Intrinsics.areEqual(host2, host3)) {
                        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("riskFilter matched host: ");
                        sb2.append(host2);
                        ToolsLogUtil.i(c1339120kqJ2, "FollowingVideoSchemeRiskFilter", StringBuilderCache.release(sb2));
                        return true;
                    }
                }
                ToolsLogUtil.i(C1339120kqJ.LIZIZ, "FollowingVideoSchemeRiskFilter", "riskFilter not matched");
            }
        }
        return false;
    }
}
