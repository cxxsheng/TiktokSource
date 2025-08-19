package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.feed.FeedPauseModeModulesManager;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.util.FeedPauseModeMobHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03bd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C918203bd implements C05FW {
    public final /* synthetic */ FeedPauseModeModulesManager LIZ;
    public final /* synthetic */ VideoItemParams LIZIZ;
    public final /* synthetic */ InterfaceC904803Yt LIZJ;

    public final void LIZIZ() {
        FeedPauseModeMobHelper.LJFF(this.LIZIZ.getAweme(), this.LIZ.LIZ.getFeedParamP().getEventType(), this.LIZJ.getName().getValue());
    }

    @Override // X.C05FW
    public final void LIZ(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        FeedPauseModeMobHelper.LJ(this.LIZIZ.getAweme(), this.LIZ.LIZ.getFeedParamP().getEventType(), this.LIZJ.getName().getValue(), method);
    }

    public C918203bd(FeedPauseModeModulesManager feedPauseModeModulesManager, VideoItemParams videoItemParams, InterfaceC904803Yt interfaceC904803Yt) {
        this.LIZ = feedPauseModeModulesManager;
        this.LIZIZ = videoItemParams;
        this.LIZJ = interfaceC904803Yt;
    }
}
