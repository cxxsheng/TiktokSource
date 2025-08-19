package X;

import android.content.Context;
import android.content.res.Resources;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodEntranceViewCompanion;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0h6z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195700h6z implements ISearchFeelGoodEntranceViewCompanion {
    @Override // com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodEntranceViewCompanion
    public final void hideEntrance(FrameLayout frameLayout, Integer num) {
        ISearchFeelGoodEntranceViewCompanion.DefaultImpls.hideEntrance(this, frameLayout, num);
    }

    @Override // com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodEntranceViewCompanion
    public final void showEntrance(FrameLayout frameLayout, Integer num) {
        ISearchFeelGoodEntranceViewCompanion.DefaultImpls.showEntrance(this, frameLayout, num);
    }

    @Override // com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodEntranceViewCompanion
    public final void showFeelGood(LifecycleOwner lifecycleOwner, FrameLayout frameLayout, FeelGoodEntranceParams params, Integer num) throws JSONException, Resources.NotFoundException {
        int iIntValue;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        Intrinsics.checkNotNullParameter(params, "params");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.id.rd4;
        }
        C1196020h7V c1196180h7l = (C1196020h7V) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, iIntValue);
        if (c1196180h7l == null) {
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c1196180h7l = new C1196180h7l(params, context);
            lifecycleOwner.getLifecycle().addObserver(c1196180h7l);
            c1196180h7l.setId(iIntValue);
            SceneContextHookUtil.setViewInvokePoint(c1196180h7l, "com.ss.android.ugc.aweme.discover.widget.SearchCommodityFeelGoodEntranceView$Companion.showFeelGood()");
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388693);
            int iDip2Px = (int) UIUtils.dip2Px(frameLayout.getContext(), 20.0f);
            layoutParams.bottomMargin = (int) UIUtils.dip2Px(frameLayout.getContext(), 60.0f);
            layoutParams.rightMargin = iDip2Px;
            layoutParams.leftMargin = iDip2Px;
            frameLayout.addView(c1196180h7l, layoutParams);
        } else {
            c1196180h7l.setVisibility(0);
        }
        c1196180h7l.setParams(params);
        C1196550h8M.LJIIZILJ(C1196550h8M.a, params);
        c1196180h7l.LJII();
    }
}
