package X;

import Y.AObjectS141S0100000_1;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03do, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C931703do extends AbstractC1078480e3v {
    public View n;
    public final AObjectS141S0100000_1 o = new AObjectS141S0100000_1(this, 22);

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        super.T(c1078470e3u);
        X(c1078470e3u);
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        InterfaceC986203mb interfaceC986203mbLIZIZ;
        LiveData<Integer> liveDataZb;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        InterfaceC972203kL interfaceC972203kL = this.g.i;
        if (interfaceC972203kL != null && (interfaceC986203mbLIZIZ = interfaceC972203kL.LIZIZ()) != null && (liveDataZb = interfaceC986203mbLIZIZ.zb()) != null) {
            liveDataZb.observe(fragment, this.o);
        }
    }

    public final void X(C1078470e3u c1078470e3u) {
        int itemCount;
        InterfaceC986203mb interfaceC986203mbLIZIZ;
        if (c1078470e3u != null) {
            int iLIZ = c1078470e3u.LIZ();
            InterfaceC972203kL interfaceC972203kL = c1078470e3u.i;
            if (interfaceC972203kL != null && (interfaceC986203mbLIZIZ = interfaceC972203kL.LIZIZ()) != null) {
                itemCount = interfaceC986203mbLIZIZ.getItemCount();
            } else {
                itemCount = 0;
            }
            if (iLIZ < itemCount - 1) {
                View view = this.n;
                if (view != null) {
                    view.setVisibility(0);
                    return;
                }
                return;
            }
        }
        View view2 = this.n;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(4);
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewViewNullable = getQuery().find(R.id.y82).viewNullable();
        this.n = viewViewNullable;
        Context context = this.d;
        if (context != null && viewViewNullable != null) {
            viewViewNullable.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061ad3));
        }
    }
}
