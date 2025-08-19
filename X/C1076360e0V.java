package X;

import android.view.View;
import com.ss.android.ugc.aweme.commercialize.anchors.feed.base.AdFeedAnchorDelegate;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e0V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076360e0V implements InterfaceC21639419fh {
    public final /* synthetic */ AdFeedAnchorDelegate a;

    @Override // X.InterfaceC21639419fh
    public final void LIZLLL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
    }

    public C1076360e0V(AdFeedAnchorDelegate adFeedAnchorDelegate) {
        this.a = adFeedAnchorDelegate;
    }

    @Override // X.InterfaceC21639419fh
    public final void LIZJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        AdFeedAnchorDelegate adFeedAnchorDelegate = this.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        AdFeedAnchorDelegate adFeedAnchorDelegate2 = this.a;
        adFeedAnchorDelegate.c = jCurrentTimeMillis - adFeedAnchorDelegate2.b;
        C1075290dym.LJI(adFeedAnchorDelegate2.a, adFeedAnchorDelegate2.c, videoItemParams, anchorInfo);
    }
}
