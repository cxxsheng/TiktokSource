package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Jb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2392809Jb extends C09L0 {
    public final Fragment e;
    public final LifecycleOwner f;
    public final C09JZ g;
    public final RecyclerView h;
    public OScrollStateHelper i;

    @Override // X.C09L0
    public final void onDetached() {
        OScrollStateHelper oScrollStateHelper = this.i;
        if (oScrollStateHelper != null) {
            oScrollStateHelper.LJIILIIL();
        }
        this.i = null;
    }

    @Override // X.C09L0
    public final void LLJILJIL() {
        OScrollStateHelper oScrollStateHelper = new OScrollStateHelper(0, null, this.f, 2);
        this.i = oScrollStateHelper;
        RecyclerView mRecyclerView = this.h;
        Intrinsics.checkNotNullExpressionValue(mRecyclerView, "mRecyclerView");
        oScrollStateHelper.LIZJ(mRecyclerView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2392809Jb(Fragment fragment, ViewGroup parent, LifecycleOwner rvLifecycleOwner) {
        super(C19405010pB.LIZJ(R.layout.__res_0x7f0d2385, parent));
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(rvLifecycleOwner, "rvLifecycleOwner");
        this.e = fragment;
        this.f = rvLifecycleOwner;
        C09JZ c09jz = new C09JZ(fragment);
        this.g = c09jz;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nxh);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(c09jz);
        this.h = recyclerView;
    }
}
