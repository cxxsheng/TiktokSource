package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.horizon.photo.repository.SlidesPhotosMultiBitrateRepository;
import com.bytedance.ies.ugc.aweme.slides.model.SlidesClipsType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tCb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660460tCb extends BaseCommonHorizonPresenter implements InterfaceC1660450tCa {
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final SlidesPhotosMultiBitrateRepository f3585m;

    @Override // X.InterfaceC1660450tCa
    public final void onFailed() {
        this.l = false;
    }

    @Override // X.InterfaceC1660450tCa
    public final void onSucceed() {
        this.l = true;
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter
    public final void onUnbind() {
        this.f3585m.LIZIZ = false;
    }

    @Override // X.InterfaceC1660450tCa
    public final void onResult(List<? extends InterfaceC20076613aD> playList) {
        Intrinsics.checkNotNullParameter(playList, "playList");
    }

    @Override // com.ss.android.ugc.aweme.horizon.presenter.BaseCommonHorizonPresenter
    public final void onBind(CommonHorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.f3585m.bind(model.getAweme());
        this.l = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1660460tCb(CommonHorizonParams params) {
        Context context;
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        C1660370tCS c1660370tCS = new C1660370tCS(SlidesClipsType.MULTI_BITRATE_REPO);
        c1660370tCS.LIZIZ = params.getAweme();
        Fragment fragment = params.getFragment();
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        c1660370tCS.LJ = context;
        params.LIZIZ();
        params.getEventType();
        this.f3585m = new SlidesPhotosMultiBitrateRepository(c1660370tCS);
    }

    @Override // com.bytedance.android.horizon.presenter.BaseHorizonViewPresenter, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        String aid;
        if (!this.l && i == 0 && C1664950tJq.LJIIJ(getAweme())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("presenter onPageSelected loadMore ");
            Aweme aweme = getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            StringBuilderCache.release(sb);
            this.f3585m.LIZ(this);
        }
    }
}
