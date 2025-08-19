package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.double_column.fragment.DoubleColumnFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0uEb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700140uEb implements C1B8C {
    public boolean a = true;
    public final /* synthetic */ DoubleColumnFragment b;
    public final /* synthetic */ Ref.ObjectRef<RecyclerView> c;
    public final /* synthetic */ SmartRefreshLayout d;
    public final /* synthetic */ RecyclerView e;

    @Override // X.C1B8C
    public final int E10() {
        return -1;
    }

    @Override // X.C1B8C
    public final void HG() {
    }

    @Override // X.C1B8C
    public final int HP0() {
        return 6;
    }

    @Override // X.C1B8C
    public final void Uk1() {
    }

    @Override // X.C1B8C
    public final boolean Z60() {
        return false;
    }

    @Override // X.C1B8C
    public final boolean z01() {
        return false;
    }

    @Override // X.C1B8C
    public final boolean Sp() {
        return this.a;
    }

    @Override // X.C1B8C
    public final boolean Jh1() {
        return this.b.o;
    }

    @Override // X.C1B8C
    public final void Wq0() {
        Lifecycle lifecycle;
        DoubleColumnFragment doubleColumnFragment = this.b;
        if (doubleColumnFragment.o) {
            return;
        }
        doubleColumnFragment.o = true;
        String str = doubleColumnFragment.f9873m;
        String str2 = "homepage_hot";
        if (str == null) {
            str = "homepage_hot";
        }
        AbstractC1672280tVf abstractC1672280tVfLIZ = C1672260tVd.LIZ(str);
        if (abstractC1672280tVfLIZ != null) {
            abstractC1672280tVfLIZ.LIZJ();
        }
        String str3 = this.b.f9873m;
        if (str3 != null) {
            str2 = str3;
        }
        AbstractC1672280tVf abstractC1672280tVfLIZ2 = C1672260tVd.LIZ(str2);
        if (abstractC1672280tVfLIZ2 != null) {
            final DoubleColumnFragment doubleColumnFragment2 = this.b;
            final Ref.ObjectRef<RecyclerView> objectRef = this.c;
            final SmartRefreshLayout smartRefreshLayout = this.d;
            final RecyclerView recyclerView = this.e;
            InterfaceC1672270tVe interfaceC1672270tVe = new InterfaceC1672270tVe() { // from class: X.0uEa
                @Override // X.InterfaceC1672270tVe
                public final void LIZ(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    DmtToast.makeNeutralToast(recyclerView.getContext(), R.string.__res_0x7f116154).show();
                    SmartRefreshLayout smartRefreshLayout2 = smartRefreshLayout;
                    if (smartRefreshLayout2 != null) {
                        smartRefreshLayout2.finishLoadMore();
                    }
                }

                @Override // X.InterfaceC1672270tVe
                public final void onLoadMoreResult(List<? extends Aweme> list, boolean z) {
                    C14CP c14cp;
                    Intrinsics.checkNotNullParameter(list, "list");
                    if (!doubleColumnFragment2.o) {
                        return;
                    }
                    this.a = z;
                    RecyclerView recyclerView2 = objectRef.element;
                    RecyclerView.Adapter adapter = null;
                    if (recyclerView2 != null) {
                        adapter = recyclerView2.getAdapter();
                    }
                    if ((adapter instanceof C1679820thp) && (c14cp = (C14CP) adapter) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            if (C1679860tht.LIZ((Aweme) obj)) {
                                arrayList.add(obj);
                            }
                        }
                        c14cp.LLLLLJIL(arrayList);
                    }
                    SmartRefreshLayout smartRefreshLayout2 = smartRefreshLayout;
                    if (smartRefreshLayout2 != null) {
                        smartRefreshLayout2.finishLoadMore();
                    }
                    doubleColumnFragment2.o = false;
                }
            };
            FragmentActivity activity = doubleColumnFragment2.getActivity();
            abstractC1672280tVfLIZ2.LIZ = interfaceC1672270tVe;
            if (activity != null && (lifecycle = activity.getLifecycle()) != null) {
                lifecycle.addObserver(new C1672290tVg(activity, abstractC1672280tVfLIZ2));
            }
        }
    }

    public C1700140uEb(DoubleColumnFragment doubleColumnFragment, Ref.ObjectRef<RecyclerView> objectRef, SmartRefreshLayout smartRefreshLayout, RecyclerView recyclerView) {
        this.b = doubleColumnFragment;
        this.c = objectRef;
        this.d = smartRefreshLayout;
        this.e = recyclerView;
    }
}
