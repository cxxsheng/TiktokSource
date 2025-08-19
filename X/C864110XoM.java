package X;

import Y.ACListenerS58S0100000_21;
import Y.AObjectS159S0100000_21;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.interaction.InteractionBasePresenter;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixLightModeUiUpdateExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0XoM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864110XoM extends InteractionBasePresenter {
    public View j;
    public ImageView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public C0Y0K f2458m;
    public final AObjectS159S0100000_21 n = new AObjectS159S0100000_21(this, 16);

    @Override // com.ss.android.ugc.aweme.base.module.interaction.InteractionBasePresenter
    public final void k0(int i) {
        m0(Integer.valueOf(i));
    }

    public final void initView(View view) {
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oac);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mr4);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1y6_res_0x7f0ab5b5);
        View view2 = this.j;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS58S0100000_21(this, 2));
        }
        this.f2458m = new C0Y0K(R.string.__res_0x7f117884, this.l, null);
    }

    public final void m0(Integer num) {
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && searchCardParams.F) {
            View view = this.j;
            int iF0 = f0(num);
            ImageView imageView = this.k;
            float f = C864440Xot.LIZ;
            c0(view, iF0, imageView, C864440Xot.LJIIJJI, this.l, 6.0f);
            return;
        }
        View view2 = this.j;
        int iF02 = f0(num);
        ImageView imageView2 = this.k;
        float f2 = C864440Xot.LIZ;
        c0(view2, iF02, imageView2, C864440Xot.LJIILIIL, this.l, 5.0f);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C389501Wo.LIZ) {
            initView(getView());
            View view = this.j;
            if (view != null) {
                ViewCompat.setAccessibilityDelegate(view, this.f2458m);
            }
        }
        C861140XjZ c861140XjZ = (C861140XjZ) getQContext().vmOfManager(C861140XjZ.class);
        if (c861140XjZ != null) {
            c861140XjZ.j.observe(getQContext().lifecycleOwner(), this.n);
        }
        n0(model);
        if (SearchMixLightModeUiUpdateExperiment.LIZ()) {
            InteractionBasePresenter.d0(this.l);
        }
        m0(null);
    }

    public final void n0(SearchCardParams searchCardParams) {
        String aid;
        TextView textView;
        if (searchCardParams != null) {
            if (C433901fi.LIZIZ(searchCardParams.getEventType())) {
                return;
            }
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            Aweme aweme = searchCardParams.f8617m;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(aid);
            if (awemeById != null || (awemeById = searchCardParams.f8617m) != null) {
                String strLIZ = C877450YNo.LIZ(awemeById);
                if (!TextUtils.isEmpty(strLIZ) && (textView = this.l) != null) {
                    textView.setText(strLIZ);
                }
            }
        }
        View view = this.j;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0XoO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C864110XoM c864110XoM = this.a;
                    Pair pairE0 = InteractionBasePresenter.e0(c864110XoM, c864110XoM.j, Integer.valueOf((int) C938603ev.LIZ(48)));
                    C864110XoM c864110XoM2 = this.a;
                    SearchTouchDelegate searchTouchDelegateI0 = c864110XoM2.i0(c864110XoM2.j);
                    if (searchTouchDelegateI0 != null) {
                        SearchTouchDelegate.LIZJ(searchTouchDelegateI0, this.a.j, ((Number) pairE0.getFirst()).intValue(), ((Number) pairE0.getSecond()).intValue(), null, UGCMonitor.EVENT_COMMENT, 8);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
    public final void LLLFZ(View view, SearchCardParams searchCardParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        initView(view);
        View view2 = this.j;
        if (view2 != null) {
            ViewCompat.setAccessibilityDelegate(view2, this.f2458m);
        }
    }
}
