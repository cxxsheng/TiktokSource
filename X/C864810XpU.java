package X;

import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectHelper;
import com.ss.android.ugc.aweme.flowfeed.collect.OpenCollectExp;
import com.ss.android.ugc.aweme.helper.uiupgrade.UiQualityCollectView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XpU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864810XpU extends AbstractC870630Xys<SearchCardParams, C864340Xoj> {
    public View d;
    public UiQualityCollectView e;
    public C864820XpV f;
    public boolean g;
    public final AObjectS159S0100000_21 h;

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<C777030UTi> qLiveData;
        super.onUnBind();
        C864820XpV c864820XpV = this.f;
        if (c864820XpV != null && (qLiveData = c864820XpV.b) != null) {
            qLiveData.removeObserver(this.h);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C864810XpU(InterfaceC864550Xp4<SearchCardParams, C864340Xoj> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.h = new AObjectS159S0100000_21(this, 157);
    }

    @Override // X.AbstractC870630Xys
    public final void T(C864340Xoj c864340Xoj) {
        long jLongValue;
        String str;
        QLiveData<C777030UTi> qLiveData;
        C864340Xoj moduleModel = c864340Xoj;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        C864820XpV c864820XpV = (C864820XpV) getQContext().vmOfManager(C864820XpV.class);
        this.f = c864820XpV;
        if (c864820XpV != null && (qLiveData = c864820XpV.b) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.h);
        }
        View view = getView();
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oab);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d5n);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1yo_res_0x7f0ab5a3);
        View view2 = this.d;
        if (view2 != null) {
            if (!OpenCollectExp.INSTANCE.isEnable()) {
                view2.setVisibility(8);
            }
            Context context = view2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CollectHelper collectHelper = new CollectHelper(context, moduleModel.c);
            if (C0Z8X.LIZ(view2.getContext())) {
                str = "star_dark_highlight.json";
            } else {
                str = "star_light_highlight.json";
            }
            this.e = new UiQualityCollectView(view2, collectHelper, str);
        }
        this.g = moduleModel.a;
        UiQualityCollectView uiQualityCollectView = this.e;
        if (uiQualityCollectView != null) {
            boolean z = moduleModel.a;
            Long l = moduleModel.b;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            uiQualityCollectView.LIZ(jLongValue, z, false);
            uiQualityCollectView.LIZIZ(new ALambdaS494S0200000_21(this, uiQualityCollectView, 20));
        }
    }
}
