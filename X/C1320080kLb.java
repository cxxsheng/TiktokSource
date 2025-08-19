package X;

import Y.AObjectS131S0300000_28;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.detail.operators.IDetailPageOperatorViewHolder;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.hotspot.HotSpotDetailPageFragment;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kLb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320080kLb implements InterfaceC1351250l9s, InterfaceC1351320l9z {
    public C1319610kKq a;
    public C1320070kLa b;
    public HotSpotMainViewModel c;
    public InterfaceC1320150kLi d;
    public boolean e = true;

    @Override // X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean deleteItem(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean deleteItemByUid(String str) {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 13;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isDataEmpty() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean isHasMore() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean isLoadMoreWhileDelete() {
        return false;
    }

    @Override // X.InterfaceC1351320l9z
    public final /* synthetic */ boolean shouldSetRefreshListener() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean cannotLoadMore() {
        return !this.e;
    }

    @Override // X.InterfaceC1351250l9s
    public final Object getViewModel() {
        HotSpotMainViewModel hotSpotMainViewModel = this.c;
        if (hotSpotMainViewModel == null) {
            return new Object();
        }
        return hotSpotMainViewModel;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean inOriginState() {
        C1320070kLa c1320070kLa = this.b;
        if (c1320070kLa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fopViewModel");
            c1320070kLa = null;
        }
        return c1320070kLa.b;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isLoading() {
        C1320070kLa c1320070kLa = this.b;
        if (c1320070kLa != null && Intrinsics.areEqual(c1320070kLa.f.getValue(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(InterfaceC2264641Ddj panel) {
        InterfaceC1320150kLi interfaceC1320150kLi;
        Intrinsics.checkNotNullParameter(panel, "panel");
        C1320070kLa c1320070kLa = null;
        if (panel instanceof InterfaceC1320150kLi) {
            this.d = (InterfaceC1320150kLi) panel;
        } else if (panel instanceof IDetailPageOperatorViewHolder) {
            InterfaceC2264641Ddj view = ((IDetailPageOperatorViewHolder) panel).getView();
            if (view instanceof InterfaceC1320150kLi) {
                interfaceC1320150kLi = (InterfaceC1320150kLi) view;
            } else {
                interfaceC1320150kLi = null;
            }
            this.d = interfaceC1320150kLi;
        }
        C1320070kLa c1320070kLa2 = this.b;
        if (c1320070kLa2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fopViewModel");
        } else {
            c1320070kLa = c1320070kLa2;
        }
        c1320070kLa.e.observe(panel.getFragment().getViewLifecycleOwner(), new AObjectS131S0300000_28(this, panel, panel, 3));
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean init(Fragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (owner instanceof HotSpotDetailPageFragment) {
            this.c = ((HotSpotDetailPageFragment) owner).getMainViewModel();
        }
        if (this.c != null && owner.getActivity() != null) {
            FragmentActivity activity = owner.getActivity();
            Intrinsics.checkNotNull(activity);
            this.a = (C1319610kKq) ViewModelProviders.of(activity).get(C1319610kKq.class);
            FragmentActivity activity2 = owner.getActivity();
            Intrinsics.checkNotNull(activity2);
            this.b = (C1320070kLa) ViewModelProviders.of(activity2).get(C1320070kLa.class);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        AbstractC1320090kLc value;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        C1320070kLa c1320070kLa = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    C1320070kLa c1320070kLa2 = this.b;
                    if (c1320070kLa2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("fopViewModel");
                    } else {
                        c1320070kLa = c1320070kLa2;
                    }
                    c1320070kLa.il1(false);
                    return;
                }
                return;
            }
            C1320070kLa c1320070kLa3 = this.b;
            if (c1320070kLa3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fopViewModel");
            } else {
                c1320070kLa = c1320070kLa3;
            }
            Boolean value2 = c1320070kLa.f.getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value2, bool) || (value = c1320070kLa.d.getValue()) == null) {
                return;
            }
            if (value.LIZ.LIZ && c1320070kLa.j.contains(value)) {
                if (!value.LIZ.LIZ) {
                    return;
                }
                C0QWN.LIZIZ(c1320070kLa.f, bool);
                c1320070kLa.g = true;
                c1320070kLa.n = value;
                c1320070kLa.h = c1320070kLa.ol1(value, 2);
                return;
            }
            AbstractC1320090kLc abstractC1320090kLcHl1 = c1320070kLa.hl1(value);
            if (abstractC1320090kLcHl1 == null) {
                return;
            }
            C0QWN.LIZIZ(c1320070kLa.f, bool);
            c1320070kLa.g = true;
            C0QWN.LIZIZ(c1320070kLa.d, abstractC1320090kLcHl1);
            c1320070kLa.n = abstractC1320090kLcHl1;
            c1320070kLa.h = c1320070kLa.ol1(abstractC1320090kLcHl1, 2);
            return;
        }
        C1320070kLa c1320070kLa4 = this.b;
        if (c1320070kLa4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fopViewModel");
        } else {
            c1320070kLa = c1320070kLa4;
        }
        c1320070kLa.refresh();
    }
}
