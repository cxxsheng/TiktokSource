package X;

import Y.ACListenerS18S0200000_4;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2156808Qh extends OBasePlayerPresenter {
    public final C2292608rp b;

    public C2156808Qh(C2292608rp config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.b = config;
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.modules.OBasePlayerPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        View viewViewNullable = getQuery().viewNullable();
        if (viewViewNullable != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS18S0200000_4(viewViewNullable, this, 287));
        }
    }
}
