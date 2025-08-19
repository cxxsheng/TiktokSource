package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorLogOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0e6o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class CallableC1080270e6o<V> implements Callable {
    public final /* synthetic */ VideoItemParams a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ QUIModuleBusinessScene c;
    public final /* synthetic */ Aweme d;
    public final /* synthetic */ String e;

    public CallableC1080270e6o(Aweme aweme, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, String str, boolean z) {
        this.a = videoItemParams;
        this.b = z;
        this.c = qUIModuleBusinessScene;
        this.d = aweme;
        this.e = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C1007470cDO c1007470cDOLIZ = C1080250e6m.LIZ(this.a, !FeedAnchorLogOpt.LIZ(), this.b, this.c, this.d);
        c1007470cDOLIZ.LIZLLL("duration", this.e);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_staytime", c1007470cDOLIZ.LIZ, "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil", "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil$reportAnchorStayTime$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }
}
