package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08t4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2300308t4 implements InterfaceC2302008tL {
    public final int LIZ;
    public final String LIZIZ;
    public final C09AO LIZJ;
    public final C09AN LIZLLL;

    @Override // X.InterfaceC2302008tL
    public final C2302208tN getFragment() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2302008tL
    public final InterfaceC2302308tO getProxy() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2302008tL
    public final String getTag() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2302008tL
    public final int getType() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2302008tL
    public final void onHidden() {
        C2302108tM.LIZ(this);
    }

    @Override // X.InterfaceC2302008tL
    public final void onHide() {
        C2302108tM.LIZIZ(this);
    }

    @Override // X.InterfaceC2302008tL
    public final void onShow() {
        C2302108tM.LIZJ(this);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.09AO] */
    public C2300308t4(C09AN proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.LIZ = 10;
        this.LIZIZ = "format_panel";
        this.LIZJ = new C2302208tN<C09AN>() { // from class: X.09AO
            @Override // X.C2302208tN, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/longervideo/landscape/home/newui/uimodule/lvideo/format/LandscapeFormatFragment";
            }

            @Override // X.C2302208tN, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "LandscapeFormatFragment";
            }

            @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onViewCreated(View view, Bundle bundle) {
                C14O7 c14o7LLF;
                HybridFragment hybridFragmentLIZJ;
                HashMap<String, String> map;
                Intrinsics.checkNotNullParameter(view, "view");
                super.onViewCreated(view, bundle);
                C09AN c09an = (C09AN) this.c;
                if (c09an == null) {
                    return;
                }
                Context context = getContext();
                String link = c09an.getLink();
                if (context != null && link != null) {
                    C09AP c09apLIZIZ = C09AQ.LIZIZ(link);
                    c09apLIZIZ.LIZ("hide_navbar_back");
                    c09apLIZIZ.LIZ("hide_nav_bar");
                    if (c09apLIZIZ.LIZJ != null && (map = c09apLIZIZ.LIZLLL) != null) {
                        map.put("mix_hide_title_bar", ProfileManager.VERSION);
                    }
                    c09apLIZIZ.LIZ.remove("trans_status_bar");
                    HashMap<String, String> map2 = c09apLIZIZ.LIZLLL;
                    if (map2 != null) {
                        map2.remove("trans_status_bar");
                    }
                    Uri uriLIZIZ = c09apLIZIZ.LIZIZ();
                    ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                    if (iLiveOuterServiceLLLLLLIL != null && (c14o7LLF = iLiveOuterServiceLLLLLLIL.LLF()) != null && (hybridFragmentLIZJ = c14o7LLF.LIZJ(context, uriLIZIZ, null)) != null) {
                        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                        fragmentTransactionBeginTransaction.replace(R.id.hkp, hybridFragmentLIZJ);
                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s3b);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c09an, 748));
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title)).setText(c09an.getTitle());
                    }
                }
            }

            @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
            public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d230f, viewGroup, false);
            }
        };
        this.LIZLLL = proxy;
    }
}
