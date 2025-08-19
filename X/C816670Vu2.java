package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.OfflineABConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Vu2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C816670Vu2 extends FeedKtAsyncPresenter {
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
    }

    public String LJJJJLI(Aweme aweme) {
        return C207520162h.LIZLLL(aweme.getCreateTime() * 1000, this.a.context());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter, X.InterfaceC791860Uv7, X.InterfaceC791880Uv9
    public void onLifecycleEvent(FluxComponentLifecycle.Event event) {
        InterfaceC818090VwK interfaceC818090VwK;
        super.onLifecycleEvent(event);
        if (event == FluxComponentLifecycle.Event.ON_CREATE && (interfaceC818090VwK = this.f) != null && interfaceC818090VwK.getView() != null) {
            C816570Vts.LIZ(this.f.getView());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getParent() instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.leftMargin = UnitUtils.dp2px(4.0d);
            layoutParams.setMarginStart(UnitUtils.dp2px(4.0d));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        boolean z;
        boolean z2;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        if (qModel == null) {
            return;
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        if ((!TextUtils.equals(this.h, "homepage_hot") && !TextUtils.equals(this.h, "friends_watching") && !TextUtils.equals(this.h, "playlet_center_page_stream") && !TextUtils.equals(this.h, "homepage_playlet_stream")) || C1994307ko.Yk1(this.a.context()).isHotSpot() || (TextUtils.equals(this.h, "homepage_hot") && LJJIJLIJ().isHotSearchAweme())) {
            z = true;
        } else {
            z = false;
        }
        if (z && !TextUtils.equals(this.h, "homepage_video_hotsoon")) {
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null) {
                if (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isHideTimeStamp()) {
                    z2 = false;
                } else {
                    z2 = true;
                    if (aweme != null) {
                    }
                }
                if (aweme.getCreateTime() > 0 && z2 && (!TextUtils.equals(this.h, "offline_mode") || (OfflineABConfig.LIZ() != 1 && OfflineABConfig.LIZ() != 2))) {
                    final String strLJJJJLI = LJJJJLI(aweme);
                    if (!TextUtils.isEmpty(strLJJJJLI)) {
                        if (!(this instanceof C816610Vtw)) {
                            AsyncQuery asyncQueryLJIIJ = this.b.LJIIJ(R.id._2zg_res_0x7f0abc0f);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(" · ");
                            sb.append(strLJJJJLI);
                            asyncQueryLJIIJ.LJJIII(StringBuilderCache.release(sb));
                        } else {
                            this.b.LJIIJ(R.id._2zg_res_0x7f0abc0f).LJJIII(strLJJJJLI);
                        }
                        this.b.LJIIJ(R.id._2zg_res_0x7f0abc0f).LJJIJLIJ(0);
                        final View viewLJJIJIL = this.b.LJIIJ(R.id._2zg_res_0x7f0abc0f).LJJIJIL();
                        TimonTransmit.android_view_View_post(viewLJJIJIL, new Runnable() { // from class: X.03kW
                            @Override // java.lang.Runnable
                            public final void run() {
                                View view2 = viewLJJIJIL;
                                String str = strLJJJJLI;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("发布时间：");
                                sb2.append(str);
                                view2.setContentDescription(StringBuilderCache.release(sb2));
                                view2.setFocusableInTouchMode(true);
                            }
                        });
                        return;
                    }
                    this.b.LJIIJ(R.id._2zg_res_0x7f0abc0f).LJJIJLIJ(8);
                    return;
                }
            }
            this.b.LJIIJ(R.id._2zg_res_0x7f0abc0f).LJJIJLIJ(8);
            return;
        }
        this.b.LJIIJ(R.id._2zg_res_0x7f0abc0f).LJJIJLIJ(8);
    }
}
