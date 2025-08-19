package X;

import Y.AObjectS144S0100000_4;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.bytedance.dux.banner.BannerData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.video.BannerTrailerPresenterV2;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.09Ju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2394709Ju extends C09J2<C09KB> {
    public final Fragment n;
    public final C1689230tx0 o;
    public final LVTPlayerViewModel p;
    public final C1683170tnE<C2394709Ju, BannerTrailerPresenterV2> q;
    public C09HC r;
    public final AObjectS144S0100000_4 s;

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onUnSelect() {
        super.onUnSelect();
        BannerTrailerPresenterV2 bannerTrailerPresenterV2 = (BannerTrailerPresenterV2) this.q.LIZ;
        if (bannerTrailerPresenterV2.hasBind()) {
            bannerTrailerPresenterV2.stopPlay();
            bannerTrailerPresenterV2.q0();
        }
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onViewRecycled() throws JSONException {
        super.onViewRecycled();
        this.q.LIZJ();
        this.p.f.removeObserver(this.s);
        C09HC c09hc = this.r;
        if (c09hc != null) {
            c09hc.LIZ();
        }
        this.r = null;
    }

    @Override // com.bytedance.dux.banner.BannerViewHolder
    public final void onDetach() {
        C09DR player;
        BannerTrailerPresenterV2 bannerTrailerPresenterV2 = (BannerTrailerPresenterV2) this.q.LIZ;
        bannerTrailerPresenterV2.h.getLifecycle().removeObserver(bannerTrailerPresenterV2.u);
        InterfaceC1684230tow interfaceC1684230tow = bannerTrailerPresenterV2.a;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.stop();
        }
        super.onDetach();
    }

    @Override // X.C09J2, com.bytedance.dux.banner.BannerViewHolder
    public final void onSelect() {
        int i;
        String str;
        int i2;
        super.onSelect();
        C1689230tx0 c1689230tx0 = this.o;
        int currentPosition = getCurrentPosition();
        C09KB c09kb = (C09KB) this.l;
        if (c09kb != null && (i2 = c09kb.b) != 0) {
            i = (currentPosition + i2) % i2;
        } else {
            i = 0;
        }
        c1689230tx0.j = i;
        BannerTrailerPresenterV2 bannerTrailerPresenterV2 = (BannerTrailerPresenterV2) this.q.LIZ;
        bannerTrailerPresenterV2.getClass();
        bannerTrailerPresenterV2.e0(new ALambdaS835S0100000_4(bannerTrailerPresenterV2, 538));
        Pair[] pairArr = new Pair[1];
        if (this.p.a.getValue().booleanValue()) {
            str = "mute";
        } else {
            str = "un_mute";
        }
        pairArr[0] = TuplesKt.to("volumne_type", str);
        j2("video_volume_show", MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // X.C09J2, com.bytedance.dux.banner.BannerViewHolder
    public final void onBind(BannerData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.onBind(data);
        if (!(data instanceof C09KB)) {
            return;
        }
        this.p.f.observe(this.n, this.s);
        C09HC c09hc = this.r;
        if (c09hc != null) {
            c09hc.LIZ();
        }
        C09HC c09hc2 = new C09HC(this.n);
        this.r = c09hc2;
        C09HD c09hd = c09hc2.b;
        c09hd.getClass();
        c09hd.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        c09hd.handleLifecycleEvent(Lifecycle.Event.ON_START);
        this.q.LIZ((QModel) data);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2394709Ju(Fragment fragment, C09HI trackVM, C1689230tx0 bannerVM, LVTPlayerViewModel playVM, C1683170tnE<C2394709Ju, BannerTrailerPresenterV2> playerContext) {
        super(fragment, trackVM, bannerVM, playerContext.LIZIZ.rootView());
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(trackVM, "trackVM");
        Intrinsics.checkNotNullParameter(bannerVM, "bannerVM");
        Intrinsics.checkNotNullParameter(playVM, "playVM");
        Intrinsics.checkNotNullParameter(playerContext, "playerContext");
        this.n = fragment;
        this.o = bannerVM;
        this.p = playVM;
        this.q = playerContext;
        playerContext.LIZJ = this;
        this.s = new AObjectS144S0100000_4(this, 212);
    }
}
