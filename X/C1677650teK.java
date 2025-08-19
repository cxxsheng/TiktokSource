package X;

import Y.AObjectS170S0100000_33;
import android.widget.TextSwitcher;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0teK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677650teK extends BaseAdFeedComponent {
    public FeedItemFragmentVM A;
    public final AObjectS170S0100000_33 B;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AD_COMMENT_ENTRANCE;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        LJJLIIIJJIZ(true);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        QLiveData<Long> qLiveData;
        super.LJJJJL();
        FeedItemFragmentVM feedItemFragmentVM = this.A;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.H6) != null) {
            qLiveData.removeObserver(this.B);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        QLiveData<Long> qLiveData;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            FeedItemFragmentVM feedItemFragmentVM = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ.get(FeedItemFragmentVM.class);
            }
            this.A = feedItemFragmentVM;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.H6) != null) {
                qLiveData.observe(fragment, this.B);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1677650teK(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = new AObjectS170S0100000_33(this, 81);
    }

    public final void LJJLIIIJJIZ(boolean z) {
        long commentCount;
        AdConvertCommentModel adConvertCommentModel;
        String string;
        AwemeStatistics statistics;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            commentCount = statistics.getCommentCount();
        } else {
            commentCount = 0;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.a.getAweme());
        if (awemeRawAdLIZIZ != null && (adConvertCommentModel = awemeRawAdLIZIZ.getAdConvertCommentModel()) != null) {
            long convertFeedbackCount = adConvertCommentModel.getConvertFeedbackCount();
            TextSwitcher textSwitcher = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.d_k);
            if (commentCount == 0 && convertFeedbackCount > 0) {
                if (convertFeedbackCount > 99) {
                    if (textSwitcher != null) {
                        textSwitcher.setCurrentText("99+评价");
                    }
                } else if (textSwitcher != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(convertFeedbackCount);
                    sb.append("评价");
                    textSwitcher.setCurrentText(StringBuilderCache.release(sb));
                }
                if (!z) {
                    return;
                }
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
                String logExtra = awemeRawAdLIZIZ.getLogExtra();
                Long groupId = awemeRawAdLIZIZ.getGroupId();
                if (groupId == null || (string = groupId.toString()) == null) {
                    string = "";
                }
                C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", "othershow", creativeIdStr, logExtra, string, null);
                c19818112ZcLIZ.LIZLLL("comment_button", "refer");
                c19818112ZcLIZ.LJIIIZ();
            }
        }
    }
}
