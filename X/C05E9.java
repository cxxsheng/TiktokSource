package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05E9, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05E9 {
    public final ViewGroup LIZ;
    public final C05EA LIZIZ;
    public View LIZJ;

    public final void LIZ() {
        View view = this.LIZJ;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    public final void LIZIZ() {
        if (this.LIZJ != null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.whw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 4337));
    }

    public C05E9(ViewGroup parentView, C05EA panelViewAction) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(panelViewAction, "panelViewAction");
        this.LIZ = parentView;
        this.LIZIZ = panelViewAction;
    }
}
