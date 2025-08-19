package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.FeedExposureStatusManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.improve.action.DislikeAction;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.Lazy;

/* renamed from: X.0eDf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084520eDf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ActionsManager actionsManager) {
        Aweme aweme = actionsManager.b;
        if (aweme == null) {
            return;
        }
        String str = actionsManager.c;
        SharePackage sharePackage = actionsManager.n;
        DislikeAction dislikeActionLJIIJ = ShareProxyService.extService().LJIIJ(aweme, str, "long_press");
        if (dislikeActionLJIIJ != null) {
            Context applicationContext = actionsManager.f;
            if (applicationContext == null) {
                applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            }
            dislikeActionLJIIJ.execute(applicationContext, sharePackage);
            Lazy lazy = FeedExposureStatusManager.LIZ;
            FeedExposureStatusManager.LIZ(str, aweme, FeedExposureStatusManager.ExposureStatus.NOT_INTERESTED.getValue());
        }
    }
}
