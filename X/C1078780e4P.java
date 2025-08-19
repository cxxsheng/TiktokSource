package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e4P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078780e4P implements InterfaceC1093480eS7 {
    public final Aweme LIZ;
    public final FragmentActivity LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final SharePackage LJ;

    @Override // X.InterfaceC1093480eS7
    public final Aweme LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1093480eS7
    public final FragmentActivity LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1093480eS7
    public final String LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1093480eS7
    public final String LIZLLL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1093480eS7
    public final SharePackage LJ() {
        return this.LJ;
    }

    public C1078780e4P(FragmentActivity fragmentActivity, VideoItemParams videoItemParams) {
        this.LIZ = videoItemParams.getAweme();
        this.LIZIZ = fragmentActivity;
        String eventType = videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        this.LIZJ = eventType;
        this.LIZLLL = "long_press_middle_status";
        ShareService shareService = ShareProxyService.shareService();
        Aweme aweme = videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        this.LJ = shareService.parseAweme(fragmentActivity, aweme, 0, videoItemParams.getEventType(), "long_press_middle_status");
    }
}
