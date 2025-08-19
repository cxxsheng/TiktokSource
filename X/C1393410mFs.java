package X;

import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.beauty.views.BeautySwitchView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mFs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393410mFs implements InterfaceC1394040mGt {
    public final View LIZ;
    public final C1393100mFN LIZIZ;
    public final C1393760mGR LIZJ;
    public final ViewGroup LIZLLL;
    public final BeautySwitchView LJ;

    @Override // X.InterfaceC1394040mGt
    public final boolean LIZLLL() {
        return this.LIZIZ.LIZIZ;
    }

    @Override // X.InterfaceC1394040mGt
    public final boolean LJ() {
        return this.LJ.h;
    }

    @Override // X.InterfaceC1394040mGt
    public final void LIZ() {
        if (this.LIZIZ.LIZIZ) {
            BeautySwitchView beautySwitchView = this.LJ;
            if (!beautySwitchView.h) {
                beautySwitchView.setChecked(true);
            }
        }
    }

    @Override // X.InterfaceC1394040mGt
    public final void LIZJ() {
        if (this.LIZIZ.LIZIZ) {
            BeautySwitchView beautySwitchView = this.LJ;
            if (!beautySwitchView.h) {
                beautySwitchView.setChecked(true);
            }
        }
    }

    @Override // X.InterfaceC1394040mGt
    public final void LIZIZ() {
        C1393100mFN viewConfig = this.LIZIZ;
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        if (viewConfig.LIZIZ) {
            this.LJ.setEnableTouch(false);
            this.LJ.setChecked(this.LIZJ.LIZ.LJJIL());
            C1393760mGR c1393760mGR = this.LIZJ;
            boolean z = this.LJ.h;
            InterfaceC1393770mGS interfaceC1393770mGS = c1393760mGR.LIZIZ;
            if (interfaceC1393770mGS != null) {
                interfaceC1393770mGS.LIZ(z);
            }
            c1393760mGR.LIZLLL.LIZJ(!z);
            c1393760mGR.LIZ.LJJJIL(z);
            this.LJ.setOnCheckedChangeListener(new InterfaceC839220WpJ() { // from class: X.0mGI
                @Override // X.InterfaceC839220WpJ
                public final void onCheckedChanged(boolean z2) {
                    C1393760mGR c1393760mGR2 = this.LIZ.LIZJ;
                    InterfaceC1393770mGS interfaceC1393770mGS2 = c1393760mGR2.LIZIZ;
                    if (interfaceC1393770mGS2 != null) {
                        interfaceC1393770mGS2.LIZ(z2);
                    }
                    c1393760mGR2.LIZLLL.LIZJ(!z2);
                    c1393760mGR2.LIZ.LJJJIL(z2);
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL, new ACListenerS57S0100000_20(this, 189));
            this.LIZJ.LJ.LIZIZ();
            this.LIZLLL.setVisibility(0);
            return;
        }
        this.LJ.setChecked(true);
        this.LIZLLL.setVisibility(8);
    }

    public C1393410mFs(Context context, View parent, C1393100mFN viewConfig, C1393760mGR business) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        Intrinsics.checkNotNullParameter(business, "business");
        this.LIZ = parent;
        this.LIZIZ = viewConfig;
        this.LIZJ = business;
        this.LIZLLL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ixb);
        this.LJ = (BeautySwitchView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.iph);
    }
}
