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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MnD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC583120MnD<MW extends C582920Mmt> implements InterfaceC583130MnE {
    public final Fragment a;
    public final MW b;
    public final List<InterfaceC583130MnE> c;

    @Override // X.InterfaceC583130MnE
    public final void LIZ() {
        Iterator<InterfaceC583130MnE> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void onDestroy() {
        Iterator<InterfaceC583130MnE> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void onDestroyView() {
        Iterator<InterfaceC583130MnE> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onDestroyView();
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void onFirstScreen() {
        Iterator<InterfaceC583130MnE> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onFirstScreen();
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void onStop() {
        Iterator<InterfaceC583130MnE> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onStop();
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void C3(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC583130MnE) it.next()).C3(data);
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void LIZLLL(HomePageDTO homePageDTO) {
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC583130MnE) it.next()).LIZLLL(homePageDTO);
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void LJ(HomePageDTO homePageDTO) {
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC583130MnE) it.next()).LJ(homePageDTO);
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void LJIIIZ(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Iterator<InterfaceC583130MnE> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LJIIIZ(result);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIL(C583180MnJ component) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(this, "group");
        component.a = this;
        ((ArrayList) this.c).add(component);
    }

    @Override // X.InterfaceC583130MnE
    public final void Y3(boolean z) {
        Iterator<InterfaceC583130MnE> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().Y3(z);
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void bottomTabChange(boolean z) {
        Iterator<InterfaceC583130MnE> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().bottomTabChange(z);
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void onCreate(Bundle bundle) {
        Iterator<InterfaceC583130MnE> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onCreate(bundle);
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void topTabChange(boolean z) {
        Iterator<InterfaceC583130MnE> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().topTabChange(z);
        }
    }

    public AbstractC583120MnD(Fragment fragment, MW middleware) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(middleware, "middleware");
        this.a = fragment;
        this.b = middleware;
        this.c = new ArrayList();
    }

    @Override // X.InterfaceC583130MnE
    public final void LIZIZ(int i, List apiKeyList) {
        Intrinsics.checkNotNullParameter(apiKeyList, "apiKeyList");
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC583130MnE) it.next()).LIZIZ(i, apiKeyList);
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void LJII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<InterfaceC583130MnE> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LJII(view, bundle);
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void LJIIIIZZ(HomePageDTO homePage, ECHybridListVO eCHybridListVO) {
        Intrinsics.checkNotNullParameter(homePage, "homePage");
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC583130MnE) it.next()).LJIIIIZZ(homePage, eCHybridListVO);
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<InterfaceC583130MnE> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onViewCreated(view, bundle);
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void LIZJ(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Iterator<InterfaceC583130MnE> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(inflater, viewGroup, bundle);
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void LJI(boolean z, boolean z2, boolean z3) {
        Iterator<InterfaceC583130MnE> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LJI(z, z2, z3);
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void LJIIJ(Configuration newConfig, int i, int i2) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Iterator<InterfaceC583130MnE> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LJIIJ(newConfig, i, i2);
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void LJIIJJI(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle, View view) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Iterator<InterfaceC583130MnE> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LJIIJJI(inflater, viewGroup, bundle, view);
        }
    }

    @Override // X.InterfaceC583130MnE
    public final void LJFF(String apiKey, ECHybridNetworkVO eCHybridNetworkVO, String result, boolean z, HomePageDTO homePageDTO) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC583130MnE) it.next()).LJFF(apiKey, eCHybridNetworkVO, result, z, homePageDTO);
        }
    }
}
