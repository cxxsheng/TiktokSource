package X;

import Y.AObjectS152S0100000_14;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;

/* renamed from: X.0NZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractViewOnClickListenerC600230NZi extends ECShopBasePresenter implements View.OnClickListener {
    public ViewOnClickListenerC600370NZw r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1860t;
    public boolean u;

    public boolean M0() {
        return true;
    }

    public abstract int[] Q0();

    public C599000NUp S0() {
        return null;
    }

    public abstract void U0(boolean z);

    public final String R0() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ec_store_flag_fans_bubble_displayed_");
        sb.append((String) this.c.getValue());
        return StringBuilderCache.release(sb);
    }

    public AbstractViewOnClickListenerC600230NZi(Fragment fragment) {
        super(fragment);
        this.s = true;
        this.f1860t = true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getQuery().find(R.id.g9s).view(), this);
        d0().f7284J.LIZIZ(i0(), new AObjectS152S0100000_14(this, 162), false);
        d0().K.LIZIZ(i0(), new AObjectS152S0100000_14(this, 163), false);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (view != null && !C362780E4b.LIZ(view.getId()) && !d0().f.isPreview() && view.getId() == R.id.g9s) {
            String string = ((TextView) getQuery().find(R.id.g9r).view()).getText().toString();
            C0NZY c0nzy = d0().I;
            if (c0nzy != null) {
                c0nzy.LIZ(string, LiveAudienceAvatarConfig.DEFAULT);
            }
        }
    }
}
