package X;

import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.commonbiz.tts.PlayingStatusStopEvent;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0hQv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208060hQv extends BaseTextCardPresenter {
    public final C1208050hQu i = new C1208050hQu(this);
    public PopupWindow j;

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1184770gpM<C1208570hRk> c1184770gpM;
        C1184770gpM<C1208570hRk> c1184770gpM2;
        super.onUnBind();
        C1208550hRi c1208550hRi = (C1208550hRi) this.h.getValue();
        if (c1208550hRi != null && (c1184770gpM2 = c1208550hRi.a) != null) {
            c1184770gpM2.removeObserver(this.i);
        }
        C1208550hRi c1208550hRi2 = (C1208550hRi) this.h.getValue();
        if (c1208550hRi2 != null && (c1184770gpM = c1208550hRi2.a) != null) {
            c1184770gpM.setValue(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter, X.C882050YcC
    public final /* bridge */ /* synthetic */ void T(C1207240hPb<C1207210hPY> c1207240hPb) {
        T(c1207240hPb);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter
    /* renamed from: W */
    public final void T(C1207240hPb<C1207210hPY> model) {
        C1184770gpM<C1208570hRk> c1184770gpM;
        Intrinsics.checkNotNullParameter(model, "model");
        super.T(model);
        C1208550hRi c1208550hRi = (C1208550hRi) this.h.getValue();
        if (c1208550hRi != null && (c1184770gpM = c1208550hRi.a) != null) {
            c1184770gpM.observe(getQContext().lifecycleOwner(), this.i);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPlayingStatusStopEvent(PlayingStatusStopEvent event) {
        PopupWindow popupWindow;
        PopupWindow popupWindow2;
        View contentView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SimpleDraweeView simpleDraweeView;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == PlayingStatusStopEvent.Status.STOP && (popupWindow = this.j) != null && popupWindow.isShowing() && (popupWindow2 = this.j) != null && (contentView = popupWindow2.getContentView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.acp)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof SmartImageView) && (simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            simpleDraweeView.setActualImageResource(R.drawable.__res_0x7f085393);
        }
    }
}
