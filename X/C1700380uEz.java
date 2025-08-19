package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.RelatedVideoInfo;

/* renamed from: X.0uEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700380uEz {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        boolean z;
        RelatedVideoInfo relatedVideoInfo;
        if (aweme != null && C1693080u3D.LJIIZILJ(aweme)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (ABManager.getInstance().getIntValue(true, "enable_playlet_detail_panel_expand", 31744, 0) == 1 || ABManager.getInstance().getIntValue(true, "enable_playlet_detail_panel_expand", 31744, 0) == 2) {
                return true;
            }
            return false;
        }
        if (aweme != null && (relatedVideoInfo = aweme.relatedVideoInfo) != null && relatedVideoInfo.relatedType == 1 && ABManager.getInstance().getIntValue(true, "enable_playlet_detail_panel_expand", 31744, 0) == 2) {
            return true;
        }
        return false;
    }
}
