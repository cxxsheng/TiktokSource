package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelatedRecLabel;

/* renamed from: X.0i12, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230450i12 {
    public static String LIZ(Aweme aweme) {
        Integer numValueOf;
        RelatedRecLabel relatedRecLabel;
        if (aweme != null && (relatedRecLabel = aweme.relatedRecLabel) != null) {
            numValueOf = Integer.valueOf(relatedRecLabel.relationType);
        } else {
            numValueOf = null;
        }
        int iLJI = C0G0D.LJI(numValueOf);
        if (iLJI != 1) {
            if (iLJI != 2) {
                if (iLJI != 3) {
                    if (iLJI != 4) {
                        return "";
                    }
                    return UGCMonitor.EVENT_COMMENT;
                }
                return "favourite";
            }
            return "friend";
        }
        return "follow";
    }
}
