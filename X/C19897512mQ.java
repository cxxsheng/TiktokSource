package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.playerkit.session.Session;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;

/* renamed from: X.12mQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19897512mQ {
    public static String LIZ(Aweme aweme) {
        SimVideoUrlModel simVideoUrlModel;
        if (aweme == null || TextUtils.isEmpty(aweme.getAid()) || aweme.getVideo() == null) {
            return "0";
        }
        SessionManager sessionManager = SessionManager.LJJIIZ;
        C13NO c13noLJIILLIIL = sessionManager.LJIILLIIL(aweme.getAid());
        if (c13noLJIILLIIL != null && (c13noLJIILLIIL.getHdrType() == 1 || c13noLJIILLIIL.getHdrType() == 2)) {
            return ProfileManager.VERSION;
        }
        Session sessionLJFF = sessionManager.LJFF(aweme.getAid());
        if (sessionLJFF == null || (simVideoUrlModel = sessionLJFF.urlModel) == null || !simVideoUrlModel.isHaveHdr() || c13noLJIILLIIL == null || c13noLJIILLIIL.getHdrType() != 0) {
            return "0";
        }
        return GeckoXAdapter.INVALID_BUCKET_ID;
    }
}
