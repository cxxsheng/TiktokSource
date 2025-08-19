package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.videoabstract.detailbutton.SearchVideoAbstractBottomBtnPresenter;
import com.ss.android.ugc.aweme.search.videoabstract.detailbutton.SearchVideoAbstractProtocol;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VzB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C819860VzB implements IFeedBottomBtnBizModule {
    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
    public final List<String> LIZ(QModel qModel) {
        return C819840Vz9.LIZ(qModel);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
    public IFeedBottomBtnPresenter createPresenter(IFeedBottomBtnAbility ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        return new SearchVideoAbstractBottomBtnPresenter(ability, new SearchVideoAbstractProtocol());
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
    public boolean LIZIZ(VideoItemParams videoItemParams, String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        VideoAbstract videoAbstract = videoItemParams.getAweme().videoAbstract;
        if (videoAbstract != null && videoAbstract.getSections() != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule
    public final View createView(Context context, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3202, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
