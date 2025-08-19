package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RFL, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RFL extends Scene {
    public final InterfaceC1391250mCO a;
    public final MutableLiveData<Boolean> b;
    public final C1391070mC6 c;
    public final C1391150mCE d;
    public C0RFM e;

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        C0RFM c0rfm = this.e;
        if (c0rfm != null) {
            c0rfm.hide();
        }
        this.b.setValue(Boolean.FALSE);
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C0RFM c1391090mC8;
        super.onActivityCreated(bundle);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.root);
        C0RFM c0rfm = this.e;
        if (c0rfm == null) {
            if (this.d.LJII) {
                Intrinsics.checkNotNull(viewGroup);
                c1391090mC8 = new C1391080mC7(viewGroup, this.a, this.d, this.c);
            } else {
                Intrinsics.checkNotNull(viewGroup);
                c1391090mC8 = new C1391090mC8(viewGroup, this.a, this.d, this.c);
            }
            this.e = c1391090mC8;
        } else {
            Intrinsics.checkNotNull(viewGroup);
            c0rfm.setContainer(viewGroup);
        }
        C0RFM c0rfm2 = this.e;
        if (c0rfm2 != null) {
            c0rfm2.LIZ();
        }
        C0RFM c0rfm3 = this.e;
        if (c0rfm3 != null) {
            c0rfm3.show();
        }
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0273, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public C0RFL(InterfaceC1391250mCO dataManager, MutableLiveData<Boolean> panelShowState, C1391070mC6 viewAction, C1391150mCE viewConfig) {
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(panelShowState, "panelShowState");
        Intrinsics.checkNotNullParameter(viewAction, "viewAction");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        this.a = dataManager;
        this.b = panelShowState;
        this.c = viewAction;
        this.d = viewConfig;
    }
}
