package X;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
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
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS130S1100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0kMf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320740kMf extends AbstractC1320670kMY {
    public final float n = LargeFontModeService.LIZ().getCurrentFontScale();
    public final String o = BottomBarName.TRENDING_PAGE.getNameValue();

    @Override // X.AbstractC1320670kMY
    public final void LJJIJIL(QModel qModel) {
        String header;
        String aid;
        HotListStruct hotListStruct;
        HotListStruct hotListStruct2;
        HotListStruct hotListStruct3;
        String footer;
        HotListStruct hotListStruct4;
        getQuery().LJIIJ(R.id.dl_).LJJIJLIJ(8);
        final RemoteImageView remoteImageView = (RemoteImageView) getQuery().LJIIJ(R.id.kj8).LJJIJL();
        if (remoteImageView != null) {
            TimonTransmit.android_view_View_post(remoteImageView, new Runnable() { // from class: X.08VM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FrameLayout.LayoutParams layoutParams;
                    FrescoHelper.bindDrawableResource(remoteImageView, R.drawable.__res_0x7f08141b);
                    RemoteImageView remoteImageView2 = remoteImageView;
                    ViewGroup.LayoutParams layoutParams2 = remoteImageView2.getLayoutParams();
                    FrameLayout.LayoutParams layoutParams3 = null;
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        C1320740kMf c1320740kMf = this;
                        layoutParams.width = (int) (DuxUnitExtensionKt.dp2px(16) * c1320740kMf.n);
                        layoutParams.height = (int) (DuxUnitExtensionKt.dp2px(16) * c1320740kMf.n);
                        layoutParams.setMarginEnd(DuxUnitExtensionKt.dp2px(2));
                        layoutParams3 = layoutParams;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView2, layoutParams3);
                    remoteImageView.setVisibility(0);
                }
            });
        }
        getQuery().LJIL(R.id.z0k, new ALambdaS888S0100000_4(this, 260));
        Aweme aweme = this.g;
        boolean z = true;
        int rank = -1;
        String str = "";
        if (aweme != null && aweme.getHotListStruct() != null) {
            Aweme aweme2 = this.g;
            if (aweme2 == null || (hotListStruct4 = aweme2.getHotListStruct()) == null || (footer = hotListStruct4.getFooter()) == null) {
                footer = "";
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < footer.length(); i++) {
                char cCharAt = footer.charAt(i);
                if (StringsKt__StringsKt.indexOf$default((CharSequence) "|人在看", cCharAt, 0, false, 6, (Object) null) <= -1) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (!TextUtils.isEmpty(string)) {
                getQuery().LJIL(R.id.z0q, new ALambdaS130S1100000_4(string, this, 8));
            }
        }
        Aweme aweme3 = this.g;
        if (aweme3 != null && (hotListStruct3 = aweme3.getHotListStruct()) != null) {
            rank = hotListStruct3.getRank();
        }
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.kk0);
        Aweme aweme4 = this.g;
        Long l = null;
        if (aweme4 != null && (hotListStruct2 = aweme4.getHotListStruct()) != null) {
            header = hotListStruct2.getHeader();
        } else {
            header = null;
        }
        Aweme aweme5 = this.g;
        if (aweme5 != null && (hotListStruct = aweme5.getHotListStruct()) != null && hotListStruct.getType() == 3) {
            asyncQueryLJIIJ.LJJIJLIJ(8);
        } else {
            if (1 > rank || rank >= 21) {
                z = false;
            }
            if (z) {
                if (header != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(header);
                    sb2.append("TOP");
                    sb2.append(rank);
                    sb2.append((char) 65306);
                    asyncQueryLJIIJ.LJJIII(StringBuilderCache.release(sb2));
                }
            } else if (header != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(header);
                sb3.append((char) 65306);
                asyncQueryLJIIJ.LJJIII(StringBuilderCache.release(sb3));
            }
            asyncQueryLJIIJ.LJJIIJZLJL(R.color.Secondary);
        }
        getQuery().LJIL(R.id.v02, AFLambdaS365S0000000_12.get$arr$(302));
        if (!TextUtils.isEmpty(this.o)) {
            String strLIZLLL = LeftBottomBarHelper.LIZLLL((TextView) getQuery().LJIIJ(R.id.v02).LJJIJIL());
            String strLJJIIZ = C16EO.LJJIIZ(0, this.g);
            if (strLJJIIZ != null) {
                str = strLJJIIZ;
            }
            String str2 = this.h;
            if (str2 == null) {
                str2 = "homepage_hot";
            }
            String str3 = this.o;
            Aweme aweme6 = this.g;
            if (aweme6 == null || (aid = aweme6.getAid()) == null) {
                aid = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            Aweme aweme7 = this.g;
            if (aweme7 != null) {
                l = aweme7.authorUserId;
            }
            C1320800kMl.LJ(str2, str3, aid, String.valueOf(l), strLIZLLL, str, null, AFLambdaS386S0000000_28.get$arr$(71));
        }
    }
}
