package X;

import androidx.fragment.app.Fragment;
import com.bytedance.dux.banner.BannerData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lvideo.theater.banner.video.BannerVideoPresenter;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.09Jv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2394809Jv extends AbstractC2393609Jj<C09K6> {

    /* renamed from: m, reason: collision with root package name */
    public final C2394009Jn f1323m;
    public final C1683170tnE<C2394809Jv, BannerVideoPresenter> n;

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onViewRecycled() throws JSONException {
        super.onViewRecycled();
        this.n.LIZJ();
    }

    @Override // X.AbstractC2393609Jj, com.bytedance.dux.banner.BannerViewHolder
    public final void onSelect() {
        super.onSelect();
        BannerVideoPresenter bannerVideoPresenter = (BannerVideoPresenter) this.n.LIZ;
        bannerVideoPresenter.getClass();
        bannerVideoPresenter.e0(new ALambdaS835S0100000_4(bannerVideoPresenter, 508));
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onUnSelect() {
        InterfaceC1684230tow interfaceC1684230tow;
        C09DR player;
        super.onUnSelect();
        P p = this.n.LIZ;
        if (p.hasBind() && (interfaceC1684230tow = p.a) != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.stop();
        }
    }

    @Override // X.AbstractC2393609Jj, com.bytedance.dux.banner.BannerViewHolder
    public final void onBind(BannerData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.onBind(data);
        if (!(data instanceof C09K6)) {
            return;
        }
        this.n.LIZ((QModel) data);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2394809Jv(Fragment fragment, C09HI trackVM, C2394009Jn bannerVM, C1683170tnE<C2394809Jv, BannerVideoPresenter> playerContext) {
        super(fragment, trackVM, bannerVM, playerContext.LIZIZ.rootView());
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(trackVM, "trackVM");
        Intrinsics.checkNotNullParameter(bannerVM, "bannerVM");
        Intrinsics.checkNotNullParameter(playerContext, "playerContext");
        this.f1323m = bannerVM;
        this.n = playerContext;
        playerContext.LIZJ = this;
    }
}
