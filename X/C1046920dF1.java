package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0dF1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046920dF1 extends RecyclerView.ViewHolder {
    public final View a;
    public final CmtModel b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1046920dF1(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        Activity activity = ViewUtils.getActivity(view);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.b = C0BMF.LIZ((FragmentActivity) activity);
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0dF2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MutableLiveData<Integer> mutableLiveData;
                C1046920dF1 c1046920dF1 = this.a;
                C1046170dDo c1046170dDo = c1046920dF1.b.a;
                if (c1046170dDo != null && (mutableLiveData = c1046170dDo.LJII) != null) {
                    mutableLiveData.setValue(Integer.valueOf(c1046920dF1.a.getMeasuredHeight()));
                }
            }
        });
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_o_res_0x7f0a45e1);
        recyclerView.setAdapter(new C1046900dEz());
        recyclerView.setLayoutManager(new LinearLayoutManager(ViewUtils.getActivity(view), 1, false));
    }
}
