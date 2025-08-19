package X;

import Y.ACListenerS58S0100000_21;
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
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0XoU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864190XoU extends InteractionBasePresenter {
    public View j;
    public ImageView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public C0Y0K f2460m;

    @Override // com.ss.android.ugc.aweme.base.module.interaction.InteractionBasePresenter
    public final void k0(int i) {
        m0(Integer.valueOf(i));
    }

    public final void initView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ohf);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x37);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_6_res_0x7f0abde6);
        View view2 = this.j;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS58S0100000_21(this, 4));
        }
        this.f2460m = new C0Y0K(R.string.__res_0x7f11b76a, this.l, null);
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
        TextView textView;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C389501Wo.LIZ) {
            initView(getView());
        }
        Aweme aweme = model.f8617m;
        if (aweme != null && (imageView = this.k) != null) {
            if (aweme.getAuthor() != null) {
                if (C877450YNo.LJI(aweme)) {
                    imageView.setImageResource(R.drawable.__res_0x7f081f74);
                } else {
                    imageView.setImageResource(R.drawable.__res_0x7f081f78);
                }
                C864720XpL c864720XpL = model.f8615J;
                if (c864720XpL != null) {
                    c864720XpL.LJFF(imageView);
                }
            }
            if (C877450YNo.LJII(aweme)) {
                imageView.setAlpha(0.5f);
                imageView.setEnabled(false);
            } else {
                imageView.setAlpha(1.0f);
                imageView.setEnabled(true);
            }
        }
        Aweme aweme2 = model.f8617m;
        if (aweme2 != null && (textView = this.l) != null) {
            int iLIZLLL = C877450YNo.LIZLLL(aweme2);
            if (iLIZLLL != 2) {
                if (iLIZLLL != 3) {
                    textView.setVisibility(8);
                } else {
                    String strLJ = C877450YNo.LJ(aweme2);
                    textView.setVisibility(0);
                    textView.setText(strLJ);
                }
            } else {
                textView.setVisibility(0);
                textView.setText(R.string.__res_0x7f11b76a);
            }
        }
        C864720XpL c864720XpL2 = model.f8615J;
        if (c864720XpL2 != null) {
            c864720XpL2.LJFF(this.k);
        }
        View view = this.j;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0XoT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C864190XoU c864190XoU = this.a;
                    Pair pairE0 = InteractionBasePresenter.e0(c864190XoU, c864190XoU.j, Integer.valueOf((int) C938603ev.LIZ(48)));
                    SearchTouchDelegate.LIZJ(new SearchTouchDelegate(), this.a.j, ((Number) pairE0.getFirst()).intValue(), ((Number) pairE0.getSecond()).intValue(), null, "share", 8);
                }
            });
        }
        View view2 = this.j;
        if (view2 != null) {
            ViewCompat.setAccessibilityDelegate(view2, this.f2460m);
        }
        if (SearchMixLightModeUiUpdateExperiment.LIZ()) {
            InteractionBasePresenter.d0(this.l);
        }
        m0(null);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
    public final void LLLFZ(View view, SearchCardParams searchCardParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        initView(view);
    }
}
