package X;

import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.ImageViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.LeftBottomBarHelper;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0kMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320710kMc extends CommonYellowBarPresenter {
    public final float w = LargeFontModeService.LIZ().getCurrentFontScale();

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter
    public final int LJJIJLIJ() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter
    public final String LJJIJL() {
        String strLJJIJL = super.LJJIJL();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strLJJIJL.length(); i++) {
            char cCharAt = strLJJIJL.charAt(i);
            if (StringsKt__StringsKt.indexOf$default((CharSequence) "人在看", cCharAt, 0, false, 6, (Object) null) <= -1) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter
    public final void LJJJI(ImageView imageView) {
        final RemoteImageView remoteImageView;
        if ((imageView instanceof RemoteImageView) && (remoteImageView = (RemoteImageView) imageView) != null) {
            TimonTransmit.android_view_View_post(remoteImageView, new Runnable() { // from class: X.08VN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FrameLayout.LayoutParams layoutParams;
                    FrescoHelper.bindDrawableResource(remoteImageView, R.drawable.__res_0x7f08141b);
                    RemoteImageView remoteImageView2 = remoteImageView;
                    ViewGroup.LayoutParams layoutParams2 = remoteImageView2.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams3 = null;
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        C1320710kMc c1320710kMc = this;
                        layoutParams.width = (int) (DuxUnitExtensionKt.dp2px(16) * c1320710kMc.w);
                        layoutParams.height = (int) (DuxUnitExtensionKt.dp2px(16) * c1320710kMc.w);
                        layoutParams.setMarginEnd(DuxUnitExtensionKt.dp2px(2));
                        layoutParams3 = layoutParams;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView2, layoutParams3);
                    remoteImageView.setVisibility(0);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter
    public final void LJJJJ(ImageView imageView) {
        LinearLayout.LayoutParams layoutParams;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f0815f4);
            ImageViewCompat.setImageTintList(imageView, ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823")));
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            LinearLayout.LayoutParams layoutParams3 = null;
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.setMarginEnd(DuxUnitExtensionKt.dp2px(8));
                float f = layoutParams.width;
                float f2 = this.w;
                layoutParams.width = (int) (f * f2);
                layoutParams.height = (int) (layoutParams.height * f2);
                layoutParams3 = layoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams3);
        }
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIIZ(QModel qModel) {
        String aid;
        Long l;
        super.LJJIIZ(qModel);
        getQuery().LJIIJ(R.id.dl_).LJJIJLIJ(8);
        String strLIZLLL = LeftBottomBarHelper.LIZLLL((TextView) getQuery().LJIIJ(R.id.v02).LJJIJIL());
        String strLJJIIZ = C16EO.LJJIIZ(0, this.i);
        if (strLJJIIZ == null) {
            strLJJIIZ = "";
        }
        String str = this.g;
        if (str == null) {
            str = "homepage_hot";
        }
        String nameValue = BottomBarName.TRENDING_PAGE.getNameValue();
        Aweme aweme = this.i;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        Aweme aweme2 = this.i;
        if (aweme2 != null) {
            l = aweme2.authorUserId;
        } else {
            l = null;
        }
        C1320800kMl.LJ(str, nameValue, aid, String.valueOf(l), strLIZLLL, strLJJIIZ, null, AFLambdaS386S0000000_28.get$arr$(69));
    }

    @Override // com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter
    public final void LJJJJI(DmtTextView dmtTextView, View view) {
        super.LJJJJI(dmtTextView, view);
        if (view != null) {
            view.setVisibility(8);
        }
        if (dmtTextView != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
        }
    }
}
