package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityCoinTaskBannerResponse;
import java.util.Map;

/* renamed from: X.0gef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178140gef extends ViewModel implements InterfaceC1175980gbB {
    public final NextLiveData<Integer> a = new NextLiveData<>();
    public final NextLiveData<Integer> b = new NextLiveData<>();
    public final NextLiveData<Boolean> c = new NextLiveData<>();
    public Boolean d = Boolean.TRUE;
    public SearchCommodityCoinTaskBannerResponse e;
    public SearchCommodityCoinTaskBannerResponse f;
    public Map<String, ? extends Object> g;

    @Override // X.InterfaceC1175980gbB
    public final SearchCommodityCoinTaskBannerResponse HB() {
        return this.e;
    }

    @Override // X.InterfaceC1175980gbB
    public final MutableLiveData LJII() {
        return this.b;
    }

    @Override // X.InterfaceC1175980gbB
    public final SearchCommodityCoinTaskBannerResponse U51() {
        return this.f;
    }

    @Override // X.InterfaceC1175980gbB
    public final Boolean getCanScroll() {
        return this.d;
    }

    @Override // X.InterfaceC1175980gbB
    public final NextLiveData getShowHead() {
        return this.c;
    }

    @Override // X.InterfaceC1175980gbB
    public final NextLiveData rC() {
        return this.a;
    }
}
