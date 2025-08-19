package X;

import Y.ACListenerS58S0100000_21;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.interaction.InteractionBasePresenter;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixLightModeUiUpdateExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.ui.CommentLikeListView;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0XoN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864120XoN extends InteractionBasePresenter {
    public C872770Y5o j;
    public View k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f2459m;
    public final AObjectS159S0100000_21 n = new AObjectS159S0100000_21(this, 18);
    public final AObjectS159S0100000_21 o = new AObjectS159S0100000_21(this, 17);

    @Override // com.ss.android.ugc.aweme.base.module.interaction.InteractionBasePresenter
    public final void k0(int i) {
        m0(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C389501Wo.LIZ) {
            initView(getView());
            o0(model);
        }
        n0(model);
        if (SearchMixLightModeUiUpdateExperiment.LIZ()) {
            InteractionBasePresenter.d0(this.f2459m);
        }
        m0(null);
    }

    public final void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oa8);
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f55);
        this.f2459m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._15j_res_0x7f0ab6b6);
        View view2 = this.k;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS58S0100000_21(this, 3));
        }
    }

    public final void m0(Integer num) {
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && searchCardParams.F) {
            View view = this.k;
            int iF0 = f0(num);
            ImageView imageView = this.l;
            float f = C864440Xot.LIZ;
            c0(view, iF0, imageView, C864440Xot.LJIIJJI, this.f2459m, 6.0f);
            return;
        }
        View view2 = this.k;
        int iF02 = f0(num);
        ImageView imageView2 = this.l;
        float f2 = C864440Xot.LIZ;
        c0(view2, iF02, imageView2, C864440Xot.LJIILIIL, this.f2459m, 5.0f);
    }

    public final void n0(SearchCardParams searchCardParams) {
        C872770Y5o c872770Y5o = this.j;
        if (c872770Y5o != null) {
            if (c872770Y5o.LJFF()) {
                View view = this.k;
                if (view != null) {
                    view.setContentDescription(getView().getContext().getString(R.string.__res_0x7f1130e2));
                }
            } else {
                View view2 = this.k;
                if (view2 != null) {
                    view2.setContentDescription(getView().getContext().getString(R.string.__res_0x7f1130e3));
                }
            }
        }
        C861140XjZ c861140XjZ = (C861140XjZ) getQContext().vmOfManager(C861140XjZ.class);
        if (c861140XjZ != null) {
            c861140XjZ.c.observe(getQContext().lifecycleOwner(), this.n);
            c861140XjZ.d.observe(getQContext().lifecycleOwner(), this.o);
        }
        if (searchCardParams != null) {
            C872770Y5o c872770Y5o2 = this.j;
            if (c872770Y5o2 != null) {
                c872770Y5o2.LIZIZ(searchCardParams.f8617m);
            }
            View view3 = this.k;
            if (view3 != null) {
                TimonTransmit.android_view_View_post(view3, new RunnableC864140XoP(this));
            }
        }
    }

    public final void o0(SearchCardParams model) {
        C872770Y5o c2296741EoP;
        Intrinsics.checkNotNullParameter(model, "model");
        ImageView imageView = this.l;
        if (imageView != null) {
            TextView textView = this.f2459m;
            if (C433901fi.LIZIZ(model.getEventType())) {
                textView = new TextView(imageView.getContext());
            }
            Context context = null;
            if (model.f8615J == null) {
                InterfaceC872300Y3t interfaceC872300Y3tLJIJI = model.a.LJIJI();
                if (interfaceC872300Y3tLJIJI != null) {
                    context = interfaceC872300Y3tLJIJI.getContext();
                }
                c2296741EoP = new C872770Y5o(context, imageView, textView, model.a.LJIJ(), false);
            } else {
                InterfaceC872300Y3t interfaceC872300Y3tLJIJI2 = model.a.LJIJI();
                if (interfaceC872300Y3tLJIJI2 != null) {
                    context = interfaceC872300Y3tLJIJI2.getContext();
                }
                c2296741EoP = new C2296741EoP(context, imageView, textView, model.a.LJIJ(), false);
            }
            this.j = c2296741EoP;
        }
        C0Y0K c0y0k = new C0Y0K(R.string.__res_0x7f11788a, this.f2459m, new C0Y0J() { // from class: X.0XoQ
            @Override // X.C0Y0J
            public final int get() {
                C872770Y5o c872770Y5o = this.LIZ.j;
                if (c872770Y5o != null && c872770Y5o.LJFF()) {
                    return R.string.__res_0x7f11788a;
                }
                return R.string.__res_0x7f11788b;
            }
        });
        model.s = new InterfaceC864890Xpc() { // from class: X.0XoR
            @Override // X.InterfaceC864890Xpc
            public final void LIZ(CommentLikeListView commentLikeListView) {
                C872770Y5o c872770Y5o = this.LIZ.j;
                if (c872770Y5o != null) {
                    c872770Y5o.LJIIIZ(commentLikeListView);
                }
            }
        };
        View view = this.k;
        if (view != null) {
            ViewCompat.setAccessibilityDelegate(view, c0y0k);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
    public final void LLLFZ(View view, SearchCardParams searchCardParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        initView(view);
        if (searchCardParams != null) {
            o0(searchCardParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void b0(Aweme data, Map dirtyFields) {
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        Intrinsics.checkNotNullParameter(data, "data");
        Set set = (Set) dirtyFields.get(data);
        if (set != null && set.contains("user_digged")) {
            n0(this.h);
        }
    }
}
