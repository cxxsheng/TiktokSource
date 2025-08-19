package X;

import Y.ACListenerS62S0100000_25;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fKR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127160fKR implements InterfaceC1126280fJ1 {
    public final String a;
    public final View b;
    public View c;
    public FrameLayout d;
    public FrameLayout e;

    @Override // X.InterfaceC1133400fUV
    public final void hide() {
        View view = this.c;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1126280fJ1
    public final boolean isVisible() {
        View view = this.c;
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1133400fUV
    public final void show() {
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            frameLayout.setScaleX(1.0f);
        }
        FrameLayout frameLayout2 = this.d;
        if (frameLayout2 != null) {
            frameLayout2.setScaleY(1.0f);
        }
        FrameLayout frameLayout3 = this.d;
        if (frameLayout3 != null) {
            frameLayout3.setAlpha(1.0f);
        }
    }

    public final void LIZLLL() {
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.k29);
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.k2_);
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.k2__res_0x7f0a4b02);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.k2__res_0x7f0a4b04);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.k2__res_0x7f0a4b05);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.k25);
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS62S0100000_25(this, 43));
        }
        hide();
    }

    public C1127160fKR(String enterFrom, View rootView) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = enterFrom;
        this.b = rootView;
    }
}
