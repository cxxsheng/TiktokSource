package X;

import com.ss.android.ugc.aweme.feed.service.CommonFeedService;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC722220SEn implements Runnable {
    public CallbackRunnable _d_p;
    public final CreationData a;
    public final String b;

    @Override // java.lang.Runnable
    public final void run() {
        ICommonFeedService.ItemTypeForAnchor itemTypeForAnchor;
        ToolsLogUtil.d(C761940Tnx.LIZIZ, "LoadRecommendAnchorsTask", "run");
        ICommonFeedService iCommonFeedServiceLIZ = CommonFeedService.LIZ();
        String creationId = this.a.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        if (C0T54.LIZ(this.a) instanceof C0T4G) {
            itemTypeForAnchor = ICommonFeedService.ItemTypeForAnchor.VIDEO;
        } else {
            itemTypeForAnchor = ICommonFeedService.ItemTypeForAnchor.IMAGE;
        }
        iCommonFeedServiceLIZ.LJFF(new ICommonFeedService.ItemSignature(creationId, itemTypeForAnchor), this.b, C0TM1.LIZ(this.a));
    }

    public RunnableC722220SEn(CreationData creationData, String serverAlgorithmUri) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(serverAlgorithmUri, "serverAlgorithmUri");
        this.a = creationData;
        this.b = serverAlgorithmUri;
    }
}
