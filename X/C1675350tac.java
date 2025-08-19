package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.alien_card.template.test.InHouseTestSubscribeModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.TuplesKt;
import kotlin.random.Random;
import kotlin.random.RandomKt;

/* renamed from: X.0tac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675350tac extends QPresenter {
    public final Random a = RandomKt.Random(System.currentTimeMillis());
    public final /* synthetic */ InHouseTestSubscribeModule b;

    public final void T() {
        boolean z = true;
        if (this.a.nextInt(2) >= 1) {
            z = false;
        }
        int iNextInt = this.a.nextInt();
        float fNextFloat = this.a.nextFloat();
        C1675280taV c1675280taV = this.b.a;
        if (c1675280taV != null) {
            C1675280taV.LIZJ(c1675280taV, iNextInt, TuplesKt.to(Float.valueOf(0.5f), Float.valueOf(fNextFloat)), z, 2);
        }
    }

    public C1675350tac(InHouseTestSubscribeModule inHouseTestSubscribeModule) {
        this.b = inHouseTestSubscribeModule;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        T();
        View view = getView();
        if ((view instanceof LinearLayout) && (viewGroup = (ViewGroup) view) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, new ACListenerS40S0100000_2(this, 2034));
        }
    }
}
