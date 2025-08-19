package X;

import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0jMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282270jMc {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        String aid;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            Boolean bool = (Boolean) ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).execCommand(new C20072213Yv(aid));
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }
        return false;
    }
}
