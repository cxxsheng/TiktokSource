package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0e6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class CallableC1080280e6p<V> implements Callable {
    public final /* synthetic */ Aweme a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public CallableC1080280e6p(Aweme aweme, String str, String str2) {
        this.a = aweme;
        this.b = str;
        this.c = str2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C1007470cDO c1007470cDOLIZIZ = C1080250e6m.LIZIZ(this.a, this.b);
        c1007470cDOLIZIZ.LIZLLL("click_area", this.c);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_detail_page_click", c1007470cDOLIZIZ.LIZ, "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil", "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil$reportAnchorDetailPageClick$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }
}
