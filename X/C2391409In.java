package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09In, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2391409In extends C09L0 {
    public final Fragment e;
    public final LifecycleOwner f;
    public final C2390509Ie g;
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
        RecyclerView recyclerView = this.h;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        oScrollStateHelper.LIZJ(recyclerView);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2391409In(Fragment fragment, ViewGroup parent, LifecycleOwner rvLifecycleOwner) throws Throwable {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(rvLifecycleOwner, "rvLifecycleOwner");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2386, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.e = fragment;
        this.f = rvLifecycleOwner;
        C2390509Ie c2390509Ie = new C2390509Ie(fragment);
        this.g = c2390509Ie;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nxh);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(c2390509Ie);
        this.h = recyclerView;
    }
}
