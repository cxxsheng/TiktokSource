package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ViewStubCompat;
import com.GlobalProxyLancet;
import com.bytedance.creativex.filter.view.widget.CompositeFilterIndicator;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.FilterBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C689170Qts extends Scene {
    public CompositeFilterIndicator a;

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(requireActivity().getLayoutInflater(), R.layout.__res_0x7f0d4449, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LLJJIJIIJIL(FilterBean filterBean, String str, FilterBean filterBean2, String str2, boolean z) {
        String name;
        String name2;
        if (this.a == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(requireView(), R.id.ioo);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            View viewLIZ = ((ViewStubCompat) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).LIZ();
            Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type com.bytedance.creativex.filter.view.widget.CompositeFilterIndicator");
            this.a = (CompositeFilterIndicator) viewLIZ;
        }
        CompositeFilterIndicator compositeFilterIndicator = this.a;
        if (compositeFilterIndicator != null) {
            String str3 = "";
            if (filterBean == null || (name = filterBean.getName()) == null) {
                name = "";
            }
            C1367860laf c1367860laf = new C1367860laf(name, str);
            if (filterBean2 != null && (name2 = filterBean2.getName()) != null) {
                str3 = name2;
            }
            compositeFilterIndicator.LIZ(c1367860laf, new C1367860laf(str3, str2), z);
        }
    }
}
