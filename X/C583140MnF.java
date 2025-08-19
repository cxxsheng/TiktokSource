package X;

import X.C582920Mmt;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MnF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C583140MnF<MW extends C582920Mmt> implements InterfaceC583130MnE {
    public AbstractC583120MnD<? extends C582920Mmt> a;

    @Override // X.InterfaceC583130MnE
    public void C3(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC583130MnE
    public void LIZ() {
    }

    @Override // X.InterfaceC583130MnE
    public void LIZIZ(int i, List apiKeyList) {
        Intrinsics.checkNotNullParameter(apiKeyList, "apiKeyList");
    }

    @Override // X.InterfaceC583130MnE
    public final void LIZJ(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }

    @Override // X.InterfaceC583130MnE
    public void LIZLLL(HomePageDTO homePageDTO) {
    }

    @Override // X.InterfaceC583130MnE
    public void LJ(HomePageDTO homePageDTO) {
    }

    @Override // X.InterfaceC583130MnE
    public void LJFF(String apiKey, ECHybridNetworkVO eCHybridNetworkVO, String result, boolean z, HomePageDTO homePageDTO) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // X.InterfaceC583130MnE
    public void LJI(boolean z, boolean z2, boolean z3) {
    }

    @Override // X.InterfaceC583130MnE
    public void LJII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC583130MnE
    public void LJIIIIZZ(HomePageDTO homePage, ECHybridListVO eCHybridListVO) {
        Intrinsics.checkNotNullParameter(homePage, "homePage");
    }

    @Override // X.InterfaceC583130MnE
    public void LJIIIZ(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // X.InterfaceC583130MnE
    public void LJIIJ(Configuration newConfig, int i, int i2) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC583130MnE
    public final void LJIIJJI(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle, View view) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }

    @Override // X.InterfaceC583130MnE
    public void Y3(boolean z) {
    }

    @Override // X.InterfaceC583130MnE
    public void bottomTabChange(boolean z) {
    }

    @Override // X.InterfaceC583130MnE
    public void onCreate(Bundle bundle) {
    }

    @Override // X.InterfaceC583130MnE
    public void onDestroy() {
    }

    @Override // X.InterfaceC583130MnE
    public void onDestroyView() {
    }

    @Override // X.InterfaceC583130MnE
    public void onFirstScreen() {
    }

    @Override // X.InterfaceC583130MnE
    public void onStop() {
    }

    @Override // X.InterfaceC583130MnE
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC583130MnE
    public void topTabChange(boolean z) {
    }

    public final Fragment LJIIL() {
        AbstractC583120MnD<? extends C582920Mmt> abstractC583120MnD = this.a;
        if (abstractC583120MnD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("group");
            abstractC583120MnD = null;
        }
        return abstractC583120MnD.a;
    }

    public final MW LJIILIIL() {
        AbstractC583120MnD<? extends C582920Mmt> abstractC583120MnD = this.a;
        if (abstractC583120MnD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("group");
            abstractC583120MnD = null;
        }
        MW mw = abstractC583120MnD.b;
        Intrinsics.checkNotNull(mw, "null cannot be cast to non-null type MW of com.bytedance.android.shopping.api.mall.component.abs.BaseComponent");
        return mw;
    }
}
