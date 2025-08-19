package X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance;
import com.ss.android.ugc.aweme.search.mob.SearchTextTimeMobEvent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C864940Xph extends SearchMixVideoViewHolder implements InterfaceC887450Yku, InterfaceC887490Yky {
    public long g7;

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public final boolean B5() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public final boolean C5() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.C868340XvB
    public final void LJJLJLI(int i) {
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.C868340XvB
    public final void LLJJIJIIJIL(C871930Y2i c871930Y2i) {
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void R3(long j) {
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void T3() {
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.C868340XvB
    public final void T4() {
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.C868340XvB
    public final void U4() {
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public final int V5() {
        return 0;
    }

    @Override // X.C868340XvB
    public final void b5() {
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.C868340XvB
    public final void c5() {
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance g() {
        return null;
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance LJLJI() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public final ImageView U5() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void D2() {
        this.f2482O.setVisibility(8);
    }

    @Override // X.InterfaceC887450Yku
    public final InterfaceC887030YkE LJJJJZI() {
        LJLJI();
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB
    public final void I4() {
        super.I4();
        this.U4.LJII();
    }

    @Override // X.InterfaceC887490Yky
    public final void LLLLZIL() {
        C869900Xxh.LIZ(this.P);
    }

    @Override // X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPause(String str) {
        OnUIPlayListener.CC.$default$onPlayPause(this, str);
        F6(System.currentTimeMillis() - this.g7);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        super.onPlayPrepare(str);
        this.g7 = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        super.onResumePlay(str);
        this.g7 = System.currentTimeMillis();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public final void o6(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        F6(System.currentTimeMillis() - this.g7);
        C1066960dlL.LIZ = true;
        super.T4();
        bundle.putInt("photos_position", 0);
    }

    public final void F6(long j) {
        SearchTextTimeMobEvent searchTextTimeMobEvent = new SearchTextTimeMobEvent();
        searchTextTimeMobEvent.LJJJJZ = this.p1;
        searchTextTimeMobEvent.LJJJLIIL = "aweme_image";
        searchTextTimeMobEvent.LJJJJZI = Long.valueOf(j);
        searchTextTimeMobEvent.LJJJLL = LJJJIL().LJFF;
        searchTextTimeMobEvent.LJJIL = LJJJIL().LJIIL;
        searchTextTimeMobEvent.LJJIIZI = LJJJIL().LJIL.invoke(this.b);
        searchTextTimeMobEvent.post();
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public void i3(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        C1167820gO1 c1167820gO1 = new C1167820gO1(root.getContext());
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_k_res_0x7f0aa506);
        viewStub.setLayoutInflater(c1167820gO1);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d30fd);
        o2(4.0f, 0.0f, viewStub.inflate());
        ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_5_res_0x7f0aa4f3);
        viewStub2.setLayoutInflater(c1167820gO1);
        viewStub2.setLayoutResource(R.layout.__res_0x7f0d118c);
        o2(12.0f, 0.0f, viewStub2.inflate());
        ViewStub viewStub3 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_e_res_0x7f0aa500);
        viewStub3.setLayoutInflater(c1167820gO1);
        viewStub3.setLayoutResource(R.layout.__res_0x7f0d117d);
        o2(12.0f, 0.0f, viewStub3.inflate());
        ViewStub viewStub4 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.zaj);
        viewStub4.setLayoutInflater(c1167820gO1);
        viewStub4.setLayoutResource(R.layout.__res_0x7f0d1186);
        viewStub4.inflate();
        ViewStub viewStub5 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_d_res_0x7f0aa4ff);
        viewStub5.setLayoutInflater(c1167820gO1);
        viewStub5.setLayoutResource(R.layout.__res_0x7f0d117e);
        viewStub5.inflate();
        ViewStub viewStub6 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_z_res_0x7f0aa4ec);
        viewStub6.setLayoutInflater(c1167820gO1);
        viewStub6.setLayoutResource(R.layout.__res_0x7f0d1180);
        p2(viewStub6.inflate(), 4.0f);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void t2(Aweme aweme, List<Comment> list, List<User> list2, InterfaceC868510XvS interfaceC868510XvS) {
        super.t2(aweme, list, list2, interfaceC868510XvS);
        ViewGroup viewGroup = this.v4;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup.LayoutParams layoutParams = this.f2481J.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(0);
        marginLayoutParams.setMarginEnd(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f2481J, marginLayoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4cs_res_0x7f0ac519).setVisibility(8);
        throw null;
    }
}
