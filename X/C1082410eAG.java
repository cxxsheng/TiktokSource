package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.im.service.share.model.IncentiveFeedShareTask;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;

/* renamed from: X.0eAG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082410eAG {
    public static IncentiveFeedShareTask LIZ(SharePackage sharePackage) {
        Serializable serializable;
        Bundle extras;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            serializable = extras.getSerializable("extra_feed_share_task");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof IncentiveFeedShareTask)) {
            return null;
        }
        return (IncentiveFeedShareTask) serializable;
    }
}
