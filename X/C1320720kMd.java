package X;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.LeftBottomBarHelper;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320720kMd extends CommonYellowBarPresenter {
    public final float w = LargeFontModeService.LIZ().getCurrentFontScale();
    public final String x = BottomBarName.TRENDING_PAGE.getNameValue();
    public final Rect y = new Rect(-1, -1, -1, -1);
    public C1320730kMe z;

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIII() {
        QLiveData<Object> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) C09CR.LIZ(getQContext().getUiManager(), FeedItemFragmentVM.class);
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.X5) != null) {
            qLiveData.postValue(-1);
        }
        Rect rect = this.y;
        if (rect != null) {
            rect.set(-1, -1, -1, -1);
        }
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIIZ(QModel qModel) {
        int rank;
        String header;
        String aid;
        HotListStruct hotListStruct;
        HotListStruct hotListStruct2;
        HotListStruct hotListStruct3;
        super.LJJIIZ(qModel);
        getQuery().LJIIJ(R.id.dl_).LJJIJLIJ(8);
        final RemoteImageView remoteImageView = (RemoteImageView) getQuery().LJIIJ(R.id.kj8).LJJIJL();
        if (remoteImageView != null) {
            TimonTransmit.android_view_View_post(remoteImageView, new Runnable() { // from class: X.08VO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FrameLayout.LayoutParams layoutParams;
                    FrescoHelper.bindDrawableResource(remoteImageView, R.drawable.__res_0x7f08141b);
                    RemoteImageView remoteImageView2 = remoteImageView;
                    ViewGroup.LayoutParams layoutParams2 = remoteImageView2.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams3 = null;
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        C1320720kMd c1320720kMd = this;
                        layoutParams.width = (int) (DuxUnitExtensionKt.dp2px(16) * c1320720kMd.w);
                        layoutParams.height = (int) (DuxUnitExtensionKt.dp2px(16) * c1320720kMd.w);
                        layoutParams.setMarginEnd(DuxUnitExtensionKt.dp2px(2));
                        layoutParams3 = layoutParams;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView2, layoutParams3);
                    remoteImageView.setVisibility(0);
                }
            });
        }
        getQuery().LJIL(R.id.z0k, AFLambdaS353S0000000_1.get$arr$(305));
        Aweme aweme = this.i;
        if (aweme != null && (hotListStruct3 = aweme.getHotListStruct()) != null) {
            rank = hotListStruct3.getRank();
        } else {
            rank = -1;
        }
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.kk0);
        Aweme aweme2 = this.i;
        Long l = null;
        if (aweme2 != null && (hotListStruct2 = aweme2.getHotListStruct()) != null) {
            header = hotListStruct2.getHeader();
        } else {
            header = null;
        }
        Aweme aweme3 = this.i;
        boolean z = true;
        if (aweme3 != null && (hotListStruct = aweme3.getHotListStruct()) != null && hotListStruct.getType() == 3) {
            asyncQueryLJIIJ.LJJIJLIJ(8);
        } else {
            if (1 > rank || rank >= 21) {
                z = false;
            }
            if (z) {
                if (header != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(header);
                    sb.append("TOP");
                    sb.append(rank);
                    sb.append((char) 65306);
                    asyncQueryLJIIJ.LJJIII(StringBuilderCache.release(sb));
                }
            } else if (header != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(header);
                sb2.append((char) 65306);
                asyncQueryLJIIJ.LJJIII(StringBuilderCache.release(sb2));
            }
            asyncQueryLJIIJ.LJJIIJZLJL(R.color.Secondary);
        }
        getQuery().LJIL(R.id.kk0, AFLambdaS371S0000000_16.get$arr$(101));
        getQuery().LJIL(R.id.v02, AFLambdaS371S0000000_16.get$arr$(102));
        if (!TextUtils.isEmpty(this.x)) {
            String strLIZLLL = LeftBottomBarHelper.LIZLLL((TextView) getQuery().LJIIJ(R.id.v02).LJJIJIL());
            String strLJJIIZ = C16EO.LJJIIZ(0, this.i);
            if (strLJJIIZ == null) {
                strLJJIIZ = "";
            }
            String str = this.g;
            if (str == null) {
                str = "homepage_hot";
            }
            String str2 = this.x;
            Aweme aweme4 = this.i;
            if (aweme4 == null || (aid = aweme4.getAid()) == null) {
                aid = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            Aweme aweme5 = this.i;
            if (aweme5 != null) {
                l = aweme5.authorUserId;
            }
            C1320800kMl.LJ(str, str2, aid, String.valueOf(l), strLIZLLL, strLJJIIZ, null, AFLambdaS380S0000000_22.get$arr$(208));
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0kMe] */
    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJII(View view, QModel qModel) {
        QLiveData<Object> qLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJII(view, qModel);
        this.z = new Object() { // from class: X.0kMe
        };
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) C09CR.LIZ(getQContext().getUiManager(), FeedItemFragmentVM.class);
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.X5) != null) {
            qLiveData.postValue(this.z);
        }
    }
}
