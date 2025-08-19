package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19ML, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19ML extends AbstractC1321290kNY {
    @Override // X.AbstractC1321290kNY
    public final String LJJJJLL() {
        return "去今日头条";
    }

    @Override // X.AbstractC1321290kNY
    public final int LJJJJZ() {
        return R.drawable.__res_0x7f08145c;
    }

    @Override // X.AbstractC1321290kNY
    public final String LJJJJLI() {
        return BottomBarName.RELATED_TOUTIAO.getNameValue();
    }

    @Override // X.AbstractC1321290kNY
    public final Integer LJJJLL() {
        return 2;
    }

    @Override // X.AbstractC1321290kNY
    public final Integer LJJLI() {
        return 14;
    }

    @Override // X.AbstractC1321290kNY
    public final boolean LJJLIIIJ() {
        FeedBottomArticleAnchorPresenter.F.getClass();
        return C21566919Ls.LIZJ();
    }

    @Override // X.AbstractC1321290kNY
    public final void LJJLIIIJILLIZJL(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        eventMapBuilder.appendParam("show_from", "title_toast");
    }
}
