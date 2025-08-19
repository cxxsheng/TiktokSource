package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hsP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1225100hsP extends C1225190hsY {
    public final void LJJJLL() {
        String str;
        getQuery().LJIIJ(R.id._a_res_0x7f0a067b).LJJIII(DppAIPanelExp.LJFF);
        final SmartImageView smartImageView = (SmartImageView) getQuery().LJIIJ(R.id.___res_0x7f0a0679).LJJIJL();
        if (smartImageView != null) {
            if (TiktokSkinHelper.isNightMode()) {
                str = DppAIPanelExp.LJII;
            } else {
                str = DppAIPanelExp.LJI;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.parse(str));
            lightenImageRequestBuilderLIZJ.with(smartImageView.getContext());
            lightenImageRequestBuilderLIZJ.into(smartImageView);
            lightenImageRequestBuilderLIZJ.display(new ImageDisplayListener() { // from class: X.05cY
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onRelease(Uri uri) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onStart(Uri uri, View view) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    if (TiktokSkinHelper.isNightMode()) {
                        smartImageView.setImageResource(R.drawable.__res_0x7f081294);
                    } else {
                        smartImageView.setImageResource(R.drawable.__res_0x7f081293);
                    }
                }
            });
        }
    }

    @Override // X.C1225190hsY, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJJIL(view, qModel);
        getQuery().LJJ(new ALambdaS857S0100000_26(this, 274));
    }
}
