package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jtX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1302680jtX extends C1302670jtW {
    public InterfaceC1302690jtY f;
    public boolean g;

    @Override // X.C1302670jtW, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/multitab/fragment/DefaultHybridFragment";
    }

    @Override // X.C1302670jtW, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DefaultHybridFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        InterfaceC1302690jtY interfaceC1302690jtY = this.f;
        if (interfaceC1302690jtY != null) {
            interfaceC1302690jtY.destroy();
        }
        super.onDestroy();
    }

    @Override // X.C1302670jtW
    public final void uV(boolean z) {
        InterfaceC1302690jtY interfaceC1302690jtY = this.f;
        if (interfaceC1302690jtY != null) {
            interfaceC1302690jtY.LLILZIL(z);
        }
        if (z && !this.g) {
            InterfaceC1302690jtY interfaceC1302690jtY2 = this.f;
            if (interfaceC1302690jtY2 != null) {
                interfaceC1302690jtY2.LJI();
            }
            this.g = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        View view;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1292, viewGroup, false);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ViewParent parent = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ivh);
        } else {
            viewGroup2 = null;
        }
        InterfaceC1302690jtY interfaceC1302690jtY = this.f;
        if (interfaceC1302690jtY != null) {
            view = interfaceC1302690jtY.getView();
            if (view != null) {
                parent = view.getParent();
            }
        } else {
            view = null;
        }
        if (parent instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
        }
        if (view != null && viewGroup2 != null) {
            viewGroup2.addView(view);
        }
        return this.e;
    }
}
