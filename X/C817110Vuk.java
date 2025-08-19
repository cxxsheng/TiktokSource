package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendEntrySinglePanelEditExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryActiveStatePresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryDragPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedC2RecommendEntryPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vuk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817110Vuk {
    public static QGroupPresenter2 LIZJ() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new FeedC2RecommendEntryPresenter());
        if (C2RecommendNewEntryLongPressDragExp.LIZJ()) {
            qGroupPresenter2.add(new FeedC2RecommendEntryDragPresenter());
        }
        if (C2RecommendEntrySinglePanelEditExp.LIZ()) {
            qGroupPresenter2.add(new FeedC2RecommendEntryActiveStatePresenter());
        }
        return qGroupPresenter2;
    }

    public static View LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getComponent(new X2CItemFeed())).getView(context, R.layout.__res_0x7f0d0880);
        C807040VeV c807040VeV = C807040VeV.LIZ;
        Intrinsics.checkNotNull(view);
        FeedRightMenu feedRightMenu = FeedRightMenu.C2_RECOMMEND;
        c807040VeV.getClass();
        C807040VeV.LIZ(feedRightMenu, view, null, null);
        return view;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(com.ss.android.ugc.aweme.kiwi.model.QModel r5) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C817110Vuk.LIZ(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }
}
