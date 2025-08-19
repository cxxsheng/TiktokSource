package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.chapter.detailbutton.SearchVideoChapterBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e01, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076060e01 implements IFeedBottomBtnBizModule {
    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
    public final List<String> LIZ(QModel qModel) {
        return C819840Vz9.LIZ(qModel);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
    public final IFeedBottomBtnPresenter createPresenter(IFeedBottomBtnAbility ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        return new SearchVideoChapterBottomBtnPresenter(ability);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
    public final boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[shouldActivate] ");
        sb.append(C870700Xyz.LJIJ(videoItemParams.getAweme()));
        C808802z5.LIZ(StringBuilderCache.release(sb), C870700Xyz.LJFF(videoItemParams.getAweme()));
        return C870700Xyz.LJIJ(videoItemParams.getAweme());
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
    public final View createView(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CItemFeed.class)).getView(context, R.layout.__res_0x7f0d2fd8);
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        return view;
    }
}
