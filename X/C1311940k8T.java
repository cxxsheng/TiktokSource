package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0k8T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311940k8T {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Aweme aweme) {
        if (aweme.getAwemeType() == 13) {
            return "forward";
        }
        if (aweme.getAwemeType() == 2) {
            return "image";
        }
        if (aweme.getAwemeType() == 68) {
            return "images";
        }
        if (aweme.isAd()) {
            return "ad";
        }
        if (aweme.isAwemeFromXiGua()) {
            return "xigua";
        }
        return UGCMonitor.TYPE_VIDEO;
    }
}
