package X;

import Y.ACListenerS41S0100000_3;
import android.view.View;
import android.widget.TextSwitcher;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ZC, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07ZC implements C07ZB<C07Z8> {
    public final View LIZ;
    public final C07ZE<C07ZL> LIZIZ;
    public TextSwitcher LIZJ;

    @Override // X.C07ZB
    public final void destroy() {
        C07ZU.LIZJ("FluctuatedInfoVH destroy");
    }

    @Override // X.C07ZB
    public final void init() {
        C07ZU.LIZJ("FluctuatedInfoVH inited!");
        TextSwitcher textSwitcher = (TextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.jah);
        this.LIZJ = textSwitcher;
        if (textSwitcher != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textSwitcher, new ACListenerS41S0100000_3(this, 450));
        }
    }

    public C07ZC(View rootView, C07ZE<C07ZL> actionController) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(actionController, "actionController");
        this.LIZ = rootView;
        this.LIZIZ = actionController;
    }
}
