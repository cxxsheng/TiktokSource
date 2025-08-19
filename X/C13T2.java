package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.share.MiscDownloadAddrs;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13T2, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13T2 {
    @JvmStatic
    public static final VideoUrlModel LIZ(Aweme aweme) {
        String miscDownloadAddrs;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Video video = aweme.getVideo();
        if (video != null) {
            miscDownloadAddrs = video.getMiscDownloadAddrs();
        } else {
            miscDownloadAddrs = null;
        }
        MiscDownloadAddrs miscDownloadAddrs2 = (MiscDownloadAddrs) GsonProtectorUtils.fromJson(new Gson(), miscDownloadAddrs, MiscDownloadAddrs.class);
        if (miscDownloadAddrs2 == null) {
            return null;
        }
        return miscDownloadAddrs2.getSuffixSceneDownloadAddr();
    }
}
