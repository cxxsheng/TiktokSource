package X;

import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.payment.util.TagType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.EntertainmentItemLabel;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0u2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692750u2g extends LandscapeFragmentBasePresenter {
    public LandscapeFeedItem u;
    public DuxTextView v;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJL() {
        super.LLJL();
        DuxTextView duxTextView = this.v;
        if (duxTextView != null) {
            ViewExtensionsKt.makeGone(duxTextView);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJJL() {
        Aweme aweme;
        int i;
        TextView textViewLIZLLL;
        EntertainmentUIConfig entertainmentUIConfig;
        EntertainmentItemLabel entertainmentItemLabel;
        EntertainmentUIConfig entertainmentUIConfig2;
        EntertainmentItemLabel entertainmentItemLabel2;
        EntertainmentUIConfig entertainmentUIConfig3;
        EntertainmentItemLabel entertainmentItemLabel3;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        LVideoBriefStruct lVideoBriefStruct2;
        EpisodeInfoStructNew episodeInfoStructNew2;
        User author;
        super.LLJJL();
        LandscapeFeedItem landscapeFeedItem = this.u;
        String uid = null;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.get().userService();
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        }
        if (iAccountUserServiceUserService.isMe(uid) && !C1693080u3D.LJIILIIL(aweme)) {
            getQuery().gone();
        }
        DuxTextView duxTextView = this.v;
        if (duxTextView != null) {
            Ref.IntRef intRef = new Ref.IntRef();
            TagType tagType = TagType.NONE;
            intRef.element = tagType.getValue();
            int i2 = 0;
            if (aweme != null && (lVideoBriefStruct2 = aweme.lvideoBrief) != null && (episodeInfoStructNew2 = lVideoBriefStruct2.episodeInfo) != null) {
                i = episodeInfoStructNew2.cornerMarkV2;
            } else {
                i = 0;
            }
            if ((i <= 0 || !C1693080u3D.LJIIJ(aweme)) && (textViewLIZLLL = C1693110u3G.LIZIZ.LIZLLL(duxTextView, aweme, false, new ALambdaS506S0200000_33(this, intRef, 34))) != null) {
                ViewExtensionsKt.clipCorner(textViewLIZLLL, TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            C1693110u3G c1693110u3G = C1693110u3G.LIZIZ;
            int iLJ = c1693110u3G.LJ(aweme);
            intRef.element = iLJ;
            if (iLJ == TagType.UNPAID.getValue() && aweme != null && aweme.isSeriesAweme()) {
                c1693110u3G.LIZ(duxTextView);
            }
            if (intRef.element == tagType.getValue() && C1695730u7U.LJJIIZ(aweme)) {
                if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                    i2 = episodeInfoStructNew.cornerMarkV2;
                }
                C23613096y.LIZJ(i2, duxTextView, true);
            }
            if (C1691500u0f.LIZIZ.LJIILIIL(aweme) && aweme != null && (entertainmentUIConfig3 = aweme.entertainmentUiConfig) != null && (entertainmentItemLabel3 = entertainmentUIConfig3.itemLabelInfo) != null) {
                c1693110u3G.LIZIZ(duxTextView, entertainmentItemLabel3, true);
                duxTextView.setText(entertainmentItemLabel3.text);
            }
            C1692490u2G c1692490u2G = C1692490u2G.LIZIZ;
            if (c1692490u2G.LJIIIZ(aweme) && c1692490u2G.LJIIIIZZ(aweme) && aweme != null && (entertainmentUIConfig2 = aweme.entertainmentUiConfig) != null && (entertainmentItemLabel2 = entertainmentUIConfig2.itemLabelInfo) != null) {
                c1693110u3G.LIZLLL(duxTextView, aweme, false, null);
                duxTextView.setText(entertainmentItemLabel2.text);
            }
            if (C1693080u3D.LJIILIIL(aweme) && aweme != null && (entertainmentUIConfig = aweme.entertainmentUiConfig) != null && (entertainmentItemLabel = entertainmentUIConfig.itemLabelInfo) != null) {
                c1693110u3G.LIZIZ(duxTextView, entertainmentItemLabel, true);
                duxTextView.setText(entertainmentItemLabel.text);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1692750u2g(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.u = landscapeFeedItem;
            this.v = (DuxTextView) getQuery().find(R.id.s8_).view();
        }
    }
}
