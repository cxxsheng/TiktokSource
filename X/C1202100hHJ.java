package X;

import Y.ACListenerS63S0100000_26;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.presenter.BaseAiPauseMiddlePresenter;
import com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonShowEvent;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.ui.SearchEditText;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;

/* renamed from: X.0hHJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202100hHJ extends BaseAiPauseMiddlePresenter {
    public DuxImageView b;
    public View c;
    public SearchEditText d;
    public View e;
    public View f;
    public View g;

    public final void U(boolean z) {
        C1201420hGD c1201420hGD;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        DuxImageView duxImageView = this.b;
        if (duxImageView != null) {
            duxImageView.setImageResource(R.drawable.__res_0x7f082fff);
        }
        DuxImageView duxImageView2 = this.b;
        String str = null;
        if (duxImageView2 != null) {
            ViewGroup.LayoutParams layoutParams = duxImageView2.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView2, marginLayoutParams);
            }
        }
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
        SearchEditText searchEditText = this.d;
        if (searchEditText != null) {
            searchEditText.setVisibility(0);
        }
        View view2 = this.f;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.e;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        if (!z) {
            SearchEditText searchEditText2 = this.d;
            if (searchEditText2 != null) {
                searchEditText2.requestFocus();
            }
            SearchEditText searchEditText3 = this.d;
            if (searchEditText3 != null) {
                C1205360hMZ.LJ(searchEditText3);
            }
        }
        View view4 = this.g;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        AiInputButtonShowEvent aiInputButtonShowEvent = new AiInputButtonShowEvent();
        C1201600hGV c1201600hGVT = T();
        if (c1201600hGVT != null && (c1201420hGD = c1201600hGVT.a) != null) {
            str = c1201420hGD.LIZIZ;
        }
        aiInputButtonShowEvent.LJJIJIIJI(str);
        aiInputButtonShowEvent.LJLJLLL("feed_pause_middle_page");
        aiInputButtonShowEvent.LJLL("microphone");
        aiInputButtonShowEvent.LJJIIZ(C897670Z3i.LIZ(getQContext().getUiManager().getFragment(), "a1128.b076101.c507440"));
        aiInputButtonShowEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        NextLiveData<String> nextLiveData;
        NextLiveData<InputMode> nextLiveData2;
        this.b = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._0nw_res_0x7f0aad94);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.xrz);
        this.d = (SearchEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.lwm);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4z9_res_0x7f0ac8c8);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ph4);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ftd);
        U(true);
        getQuery().find(R.id._0nw_res_0x7f0aad94).clickListener(new ACListenerS63S0100000_26(this, 48));
        C1201600hGV c1201600hGVT = T();
        if (c1201600hGVT != null && (nextLiveData2 = c1201600hGVT.i) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C957603hz(new ALambdaS910S0100000_26(this, 327)));
        }
        C1201600hGV c1201600hGVT2 = T();
        if (c1201600hGVT2 != null && (nextLiveData = c1201600hGVT2.f) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C957603hz(new ALambdaS885S0100000_1(this, 263)));
        }
    }
}
